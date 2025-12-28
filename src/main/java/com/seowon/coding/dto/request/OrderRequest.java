package com.seowon.coding.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class OrderRequest{

    private String customerName;
    private String customerEmail;
    private List<ProductRequest> products;

}
