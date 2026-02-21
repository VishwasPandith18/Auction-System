package com.example.auction.controller;

import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import com.example.auction.service.AuctionService;
import com.example.auction.model.AuctionItem;

import java.util.List;

@RestController
@RequestMapping("/api/auction")
@RequiredArgsConstructor
public class AuctionController {

    private final AuctionService service;

    @PostMapping
    public AuctionItem create(@RequestBody AuctionItem item) {
        return service.create(item);
    }

    @GetMapping
    public List<AuctionItem> getAll() {
        return service.getAll();
    }

    @PostMapping("/{id}/bid")
    public AuctionItem bid(@PathVariable Long id,
                           @RequestParam double amount,
                           @RequestParam String bidder) {
        return service.placeBid(id, amount, bidder);
    }
}