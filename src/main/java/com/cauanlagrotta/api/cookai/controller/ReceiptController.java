package com.cauanlagrotta.api.cookai.controller;

import com.cauanlagrotta.api.cookai.dto.ListResponse;
import com.cauanlagrotta.api.cookai.dto.PaginationResponse;
import com.cauanlagrotta.api.cookai.entity.Receipt;
import com.cauanlagrotta.api.cookai.service.ReceiptService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/receipts")
@AllArgsConstructor
public class ReceiptController {
  private final ReceiptService receiptService;

  @GetMapping
  public ResponseEntity<ListResponse<Receipt>> listReceipts(@RequestParam(name = "page", defaultValue = "0") Integer page,
                                                            @RequestParam(name = "size", defaultValue = "10") Integer size) {

    var pageResponse = receiptService.findAll(PageRequest.of(page, size));

    return ResponseEntity.ok(new ListResponse<>(
        Map.of("totalReceipts", pageResponse.getTotalElements()),
        pageResponse.getContent(),
        PaginationResponse.fromPage(pageResponse)
    ));
  }
}
