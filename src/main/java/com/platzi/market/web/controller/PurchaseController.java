package com.platzi.market.web.controller;

import com.platzi.market.application.port.in.PurchaseUseCase;
import com.platzi.market.domain.Purchase;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/purchases")
public class PurchaseController {
    private final PurchaseUseCase purchaseUseCase;

    public PurchaseController(PurchaseUseCase purchaseUseCase) {
        this.purchaseUseCase = purchaseUseCase;
    }

    @GetMapping("/all")
    public ResponseEntity<List<Purchase>> getAll(){
        return new ResponseEntity<>(purchaseUseCase.getAll(), HttpStatus.OK);
    }

    // Método para guardar una nueva compra
    @PostMapping("/save")
    public ResponseEntity<Purchase> save(@RequestBody Purchase purchase){
        Purchase savedPurchase = purchaseUseCase.save(purchase);
        return new ResponseEntity<>(savedPurchase, HttpStatus.CREATED);
    }
}
