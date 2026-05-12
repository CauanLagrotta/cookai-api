package com.cauanlagrotta.api.cookai.entity;


import com.cauanlagrotta.api.cookai.entity.enums.Difficulty;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.UUID;

public class Receipt {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  @Column
  private UUID id;

  @Column
  private String name;

  @Column
  private String description;

  @Column(name = "generated_receipt_id")
  private UUID generatedReceiptId;

  @Column(name = "preparation_time")
  private Long preparationTime;

  @Column(name = "is_saved")
  private Boolean isSaved = false;

  @Column
  private String ingredients;

  @Column
  private String portions;

  @Column
  private String instructions;

  @Column
  private Difficulty difficulty = Difficulty.EASY;
}
