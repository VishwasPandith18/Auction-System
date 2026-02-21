package com.example.auction.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuctionItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private double startingPrice;
    private double currentHighestBid;
    private String highestBidder;

    private LocalDateTime endTime;
    private String status; // ACTIVE / ENDED
}