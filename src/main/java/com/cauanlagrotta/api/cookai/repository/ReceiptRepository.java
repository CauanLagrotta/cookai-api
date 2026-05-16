package com.cauanlagrotta.api.cookai.repository;

import com.cauanlagrotta.api.cookai.entity.Receipt;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ReceiptRepository extends JpaRepository<Receipt, UUID> {}
