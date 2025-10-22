
package com.constructapp.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.constructapp.model.Material;
public interface MaterialRepository extends JpaRepository<Material, Long> {}
