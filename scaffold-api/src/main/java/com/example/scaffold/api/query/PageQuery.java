package com.example.scaffold.api.query;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;

import lombok.Data;

@Data
public class PageQuery {

    @Min(value = 1, message = "pageNum must be greater than or equal to 1")
    private Integer pageNum = 1;

    @Min(value = 1, message = "pageSize must be greater than or equal to 1")
    @Max(value = 500, message = "pageSize must be less than or equal to 500")
    private Integer pageSize = 20;

    public int getOffset() {
        return (pageNum - 1) * pageSize;
    }
}
