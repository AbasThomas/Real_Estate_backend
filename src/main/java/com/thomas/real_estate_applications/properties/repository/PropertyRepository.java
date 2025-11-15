package com.thomas.real_estate_applications.properties.repository;

import com.thomas.real_estate_applications.properties.model.PropertyModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PropertyRepository extends JpaRepository<PropertyModel, Long> {
//    Optional<Property> findByPropertyTitle(String title);
}
