package com.cauanlagrotta.api.cookai.entity;


import com.cauanlagrotta.api.cookai.entity.enums.Difficulty;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "receipt")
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

  @Column(name = "created_at")
  @CreatedDate
  private LocalDateTime createdAt;

  @Column(name = "updated_at")
  @LastModifiedDate
  private LocalDateTime updatedAt;
}
