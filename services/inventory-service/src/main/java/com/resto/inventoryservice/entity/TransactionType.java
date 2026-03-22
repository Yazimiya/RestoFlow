package com.resto.inventoryservice.entity;

public enum TransactionType {
    RECEIPT,      // Приход
    WRITE_OFF,    // Списание (приготовление блюда)
    LOSS,         // Потери (порча)
    ADJUSTMENT    // Корректировка (инвентаризация)
}