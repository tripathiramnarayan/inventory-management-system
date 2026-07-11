package com.inventory.management.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class CategoryResponse {

    private Long id;
    private String categoryCode;
    private String categoryName;
    private String description;
    private Boolean status;
}
