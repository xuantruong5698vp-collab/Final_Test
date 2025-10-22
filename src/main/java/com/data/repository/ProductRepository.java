package com.data.repository;

import com.data.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {
    @Query(value = "from Product where productName = :keyword or productName like %:keyword%")
    List<Product> getInfoProductByProductName(@Param("keyword") String keyword);

    @Query(value = "from Product where price between :minMoney and :maxMoney")
    List<Product> getInfoProductByPrice(@Param("minMoney") int minMoney,
                                        @Param("maxMoney") int maxMoney);

    List<Product> getProductsByProductType(String productType);

    Optional<Product> findByProductType(String productType);
}
