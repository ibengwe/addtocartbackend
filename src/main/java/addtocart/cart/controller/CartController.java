package addtocart.cart.controller;

import addtocart.cart.model.CartItem;
import addtocart.cart.service.CartService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/cart")
@CrossOrigin
public class CartController {

    private final CartService cartService;
    public CartController(CartService cartService) { this.cartService = cartService; }


    @PostMapping("/add")
    public ResponseEntity<CartItem> addToCart(@RequestBody AddToCartRequest req) {
        CartItem item = cartService.addToCart(req.getCustomerId(), req.getProductId(), req.getQuantity());
        return ResponseEntity.ok(item);
    }


    @GetMapping("/{customerId}")
    public List<CartItem> viewCart(@PathVariable Long customerId) {
        return cartService.getCartItems(customerId);
    }


    @DeleteMapping("/item/{itemId}")
    public ResponseEntity<?> remove(@PathVariable Long itemId) {
        cartService.removeItem(itemId);
        return ResponseEntity.ok().build();
    }


    @PutMapping("/item/{itemId}")
    public ResponseEntity<?> updateQty(@PathVariable Long itemId, @RequestParam int qty) {
        cartService.updateQuantity(itemId, qty);
        return ResponseEntity.ok().build();
    }


    public static class AddToCartRequest {
        private Long customerId;
        private Long productId;
        private int quantity;


        public Long getCustomerId() { return customerId; }
        public void setCustomerId(Long customerId) { this.customerId = customerId; }
        public Long getProductId() { return productId; }
        public void setProductId(Long productId) { this.productId = productId; }
        public int getQuantity() { return quantity; }
        public void setQuantity(int quantity) { this.quantity = quantity; }
    }
}
