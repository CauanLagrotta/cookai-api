package com.cauanlagrotta.api.cookai.service;

import com.cauanlagrotta.api.cookai.entity.Receipt;
import com.cauanlagrotta.api.cookai.repository.ReceiptRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class ReceiptService {
  private final ReceiptRepository receiptRepository;

  public Page<Receipt> findAll(PageRequest pageRequest){
    return receiptRepository.findAll(pageRequest);
  }
}