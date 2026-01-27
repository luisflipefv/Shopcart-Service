package dev.luisf.shopcartservice.repository;

import dev.luisf.shopcartservice.entity.ShopCart;
import dev.luisf.shopcartservice.entity.Status;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface ShopCartRepository extends MongoRepository<ShopCart, String> {

    Optional<ShopCart> findByClientAndStatus(Long client, Status status);
}
