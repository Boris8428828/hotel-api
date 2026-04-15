package com.hotel.infrastructure.persistence.repository;


import com.hotel.domain.model.Hotel;
import com.hotel.domain.port.outcoming.HotelRepositoryPort;
import com.hotel.infrastructure.persistence.entity.HotelEntity;
import com.hotel.infrastructure.persistence.mapper.HotelPersistenceMapper;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class HotelRepositoryAdapter implements HotelRepositoryPort {
    private final JpaHotelRepository jpaHotelRepository;
    private final HotelPersistenceMapper mapper;
    private final EntityManager entityManager;

    @Override
    public List<Hotel> findAll() {
        return jpaHotelRepository.findAll().stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Hotel> findById(Long id) {
        return jpaHotelRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public Hotel save(Hotel hotel) {
        var entity = mapper.toEntity(hotel);
        if (hotel.id() != null) {
            entity.setId(hotel.id());
        }
        var saved = jpaHotelRepository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public boolean existsById(Long id) {
        return jpaHotelRepository.existsById(id);
    }

    @Override
    public List<Hotel> findByCriteria(Map<String, Object> criteria) {
        var cb = entityManager.getCriteriaBuilder();
        var query = cb.createQuery(HotelEntity.class);
        var root = query.from(HotelEntity.class);

        var predicates = new ArrayList<Predicate>();

        if (criteria.containsKey("name")) {
            predicates.add(cb.like(cb.lower(root.get("name")),
                    "%" + criteria.get("name") + "%"));
        }
        if (criteria.containsKey("brand")) {
            predicates.add(cb.like(cb.lower(root.get("brand")),
                    "%" + criteria.get("brand") + "%"));
        }
        if (criteria.containsKey("city")) {
            predicates.add(cb.like(cb.lower(root.get("address").get("city")),
                    "%" + criteria.get("city") + "%"));
        }
        if (criteria.containsKey("country")) {
            predicates.add(cb.like(cb.lower(root.get("address").get("country")),
                    "%" + criteria.get("country") + "%"));
        }
        if (criteria.containsKey("amenities")) {
            @SuppressWarnings("unchecked")
            var amenities = (Set<String>) criteria.get("amenities");
            amenities.forEach(amenity ->
                    predicates.add(cb.isMember(amenity, root.get("amenities"))));
        }

        query.where(predicates.toArray(new Predicate[0]));

        return entityManager.createQuery(query).getResultList().stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public Map<String, Long> groupByBrand() {
        return jpaHotelRepository.findAll().stream()
                .filter(h -> h.getBrand() != null && !h.getBrand().isBlank())
                .collect(Collectors.groupingBy(
                        HotelEntity::getBrand,
                        Collectors.counting()
                ));
    }

    @Override
    public Map<String, Long> groupByCity() {
        return jpaHotelRepository.findAll().stream()
                .filter(h -> h.getAddress() != null && h.getAddress().getCity() != null)
                .collect(Collectors.groupingBy(
                        h -> h.getAddress().getCity(),
                        Collectors.counting()
                ));
    }

    @Override
    public Map<String, Long> groupByCountry() {
        return jpaHotelRepository.findAll().stream()
                .filter(h -> h.getAddress() != null && h.getAddress().getCountry() != null)
                .collect(Collectors.groupingBy(
                        h -> h.getAddress().getCountry(),
                        Collectors.counting()
                ));
    }

    @Override
    public Map<String, Long> countByAmenities() {
        return jpaHotelRepository.findAll().stream()
                .flatMap(h -> h.getAmenities().stream())
                .collect(Collectors.groupingBy(
                        amenity -> amenity,
                        Collectors.counting()
                ));
    }
}
