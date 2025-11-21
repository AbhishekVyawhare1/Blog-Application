package com.blog.payloads;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CategoryDto {

    private Integer categoty_id;

    @NotEmpty(message = "categoryTitle should not be null")
    private String categoryTitle;

    @NotEmpty(message = "categoryDescription should not be null")
    private String categoryDescription;
}
