package com.Zest_Company_Project.Repository;

import com.Zest_Company_Project.Entity.Items;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ItemsRepository extends JpaRepository<Items,Long> {

    List<Items> findItemsByProductId(Long id);
}
