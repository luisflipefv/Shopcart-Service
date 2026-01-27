package dev.luisf.shopcartservice.controller;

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

    @PostMapping
    public ResponseEntity<ShopCart> createShopCart(@RequestBody ShopCartRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(shopCartService.createShopCart(request));
    }


}
