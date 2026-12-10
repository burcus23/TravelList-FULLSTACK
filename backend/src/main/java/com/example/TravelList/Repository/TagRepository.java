
package com.example.TravelList.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.TravelList.Entity.Tag;

public interface TagRepository extends JpaRepository<Tag, Long> {
}