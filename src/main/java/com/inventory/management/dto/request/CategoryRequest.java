package com.inventory.management.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CategoryRequest{

    @NotBlank(message = "category code is required")
    @Size(max = 20, message = "category code cannot exceed 20 characters")
    private String categoryCode;

    @NotBlank(message = "category name is required")
    @Size(max = 100, message = "Category name cannot exceed 100 characters")
    private String categoryName;

    @Size(max = 500, message = "Description cannot exceed 500 characters")
    private String description;

}
