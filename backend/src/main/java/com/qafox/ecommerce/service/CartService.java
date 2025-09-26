package com.qafox.ecommerce.service;

import com.qafox.ecommerce.dto.CartItemDto;
import com.qafox.ecommerce.entity.CartItem;
import com.qafox.ecommerce.entity.Product;
import com.qafox.ecommerce.entity.User;
import com.qafox.ecommerce.repository.CartItemRepository;
import com.qafox.ecommerce.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class CartService {
    
    @Autowired
    private CartItemRepository cartItemRepository;
    
    @Autowired
    private ProductRepository productRepository;
    
    public List<CartItemDto> getCartItems(Long userId) {
        return cartItemRepository.findByUserId(userId)
                .stream()
                .map(CartItemDto::new)
                .collect(Collectors.toList());
    }
    
    public CartItemDto addToCart(Long userId, Long productId, Integer quantity) {
        // Get product
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        
        // Check if item already exists in cart
        User user = new User();
        user.setId(userId);
        Optional<CartItem> existingItem = cartItemRepository.findByUserAndProductId(user, productId);
        
        if (existingItem.isPresent()) {
            // Update quantity
            CartItem cartItem = existingItem.get();
            cartItem.setQuantity(cartItem.getQuantity() + quantity);
            cartItemRepository.save(cartItem);
            return new CartItemDto(cartItem);
        } else {
            // Create new cart item
            CartItem cartItem = new CartItem();
            cartItem.setUser(user);
            cartItem.setProduct(product);
            cartItem.setQuantity(quantity);
            cartItemRepository.save(cartItem);
            return new CartItemDto(cartItem);
        }
    }
    
    public CartItemDto updateCartItem(Long userId, Long productId, Integer quantity) {
        User user = new User();
        user.setId(userId);
        CartItem cartItem = cartItemRepository.findByUserAndProductId(user, productId)
                .orElseThrow(() -> new RuntimeException("Cart item not found"));
        
        if (quantity <= 0) {
            cartItemRepository.delete(cartItem);
            return null;
        }
        
        cartItem.setQuantity(quantity);
        cartItemRepository.save(cartItem);
        return new CartItemDto(cartItem);
    }
    
    public void removeFromCart(Long userId, Long productId) {
        User user = new User();
        user.setId(userId);
        CartItem cartItem = cartItemRepository.findByUserAndProductId(user, productId)
                .orElseThrow(() -> new RuntimeException("Cart item not found"));
        
        cartItemRepository.delete(cartItem);
    }
    
    public void clearCart(Long userId) {
        cartItemRepository.deleteByUserId(userId);
    }
    
    public Integer getCartItemCount(Long userId) {
        return cartItemRepository.getTotalItemsCountByUserId(userId);
    }
    
    public Double getCartTotal(Long userId) {
        return cartItemRepository.getTotalPriceByUserId(userId);
    }
}
