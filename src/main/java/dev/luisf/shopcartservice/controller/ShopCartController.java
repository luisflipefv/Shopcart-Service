package dev.luisf.shopcartservice.controller;

import dev.luisf.shopcartservice.controller.request.PaymenyRequest;
import dev.luisf.shopcartservice.controller.request.ShopCartRequest;
import dev.luisf.shopcartservice.entity.ShopCart;
import dev.luisf.shopcartservice.service.ShopCartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cart")
@RequiredArgsConstructor
public class ShopCartController {

    private final ShopCartService shopCartService;

    @PostMapping("/{id}")
    public ResponseEntity<ShopCart> getShopCart(@PathVariable String id){
        return ResponseEntity.ok(shopCartService.getShopCartById(id));
    }

    @PostMapping
    public ResponseEntity<ShopCart> createShopCart(@RequestBody ShopCartRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(shopCartService.createShopCart(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ShopCart> updateShopCart(@PathVariable String id, @RequestBody ShopCartRequest request){
        return ResponseEntity.status(HttpStatus.OK).body(shopCartService.updateShopCart(id, request));
    }

    @PutMapping("/{id}/payment")
    public ResponseEntity<ShopCart> payShopCart(@PathVariable String id, @RequestBody PaymenyRequest request){
        return ResponseEntity.status(HttpStatus.OK).body(shopCartService.payShopCart(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteShopCart (@PathVariable String id){
        shopCartService.delete(id);
        return ResponseEntity.noContent().build();
    }


}
