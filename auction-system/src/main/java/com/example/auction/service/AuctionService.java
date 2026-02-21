package com.example.auction.service;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import com.example.auction.repository.AuctionItemRepository;
import com.example.auction.model.AuctionItem;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuctionService {

    private final AuctionItemRepository repository;

    public AuctionItem create(AuctionItem item) {
        item.setStatus("ACTIVE");
        item.setCurrentHighestBid(item.getStartingPrice());
        return repository.save(item);
    }

    public List<AuctionItem> getAll() {
        return repository.findAll();
    }

    public AuctionItem placeBid(Long id, double bidAmount, String bidder) {
        AuctionItem item = repository.findById(id).orElseThrow();
        if (!item.getStatus().equals("ACTIVE"))
            throw new RuntimeException("Auction ended");

        if (bidAmount <= item.getCurrentHighestBid())
            throw new RuntimeException("Bid too low");

        item.setCurrentHighestBid(bidAmount);
        item.setHighestBidder(bidder);
        return repository.save(item);
    }
}