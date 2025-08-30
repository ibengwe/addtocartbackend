package addtocart.cart.service;


import addtocart.cart.model.CartItem;
import addtocart.cart.model.Customer;
import addtocart.cart.model.Product;
import addtocart.cart.repository.CartItemRepository;
import addtocart.cart.repository.CustomerRepository;
import addtocart.cart.repository.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class CartService {

    private final CartItemRepository cartItemRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;


    public CartService(CartItemRepository cartItemRepository, CustomerRepository customerRepository, ProductRepository productRepository) {
        this.cartItemRepository = cartItemRepository;
        this.customerRepository = customerRepository;
        this.productRepository = productRepository;
    }


    @Transactional
    public CartItem addToCart(Long customerId, Long productId, int qty) {
        Customer customer = customerRepository.findById(customerId).orElseThrow(() -> new RuntimeException("Customer not found"));
        Product product = productRepository.findById(productId).orElseThrow(() -> new RuntimeException("Product not found"));


        CartItem item = cartItemRepository.findByCustomerIdAndProductId(customerId, productId).orElse(null);
        if (item == null) {
            item = new CartItem();
            item.setCustomer(customer);
            item.setProduct(product);
            item.setQuantity(qty);
        } else {
            item.setQuantity(item.getQuantity() + qty);
        }
        return cartItemRepository.save(item);
    }


    public List<CartItem> getCartItems(Long customerId) {
        return cartItemRepository.findByCustomerId(customerId);
    }


    public void removeItem(Long itemId) { cartItemRepository.deleteById(itemId); }


    public void updateQuantity(Long itemId, int qty) {
        CartItem item = cartItemRepository.findById(itemId).orElseThrow(() -> new RuntimeException("Cart item not found"));
        item.setQuantity(qty);
        cartItemRepository.save(item);
    }

}
