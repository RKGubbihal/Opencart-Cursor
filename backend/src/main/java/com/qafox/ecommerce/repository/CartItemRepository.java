package com.qafox.ecommerce.repository;

import com.qafox.ecommerce.entity.CartItem;
import com.qafox.ecommerce.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    
    List<CartItem> findByUser(User user);
    
    List<CartItem> findByUserId(Long userId);
    
    Optional<CartItem> findByUserAndProductId(User user, Long productId);
    
    
    @Query("SELECT SUM(ci.quantity) FROM CartItem ci WHERE ci.user.id = :userId")
    Integer getTotalItemsCountByUserId(@Param("userId") Long userId);
    
    @Query("SELECT SUM(ci.product.price * ci.quantity) FROM CartItem ci WHERE ci.user.id = :userId")
    Double getTotalPriceByUserId(@Param("userId") Long userId);
    
    void deleteByUser(User user);
    
    void deleteByUserId(Long userId);
}
