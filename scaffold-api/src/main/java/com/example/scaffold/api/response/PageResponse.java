package com.example.scaffold.api.response;

import java.util.Collections;
import java.util.List;

import com.example.scaffold.api.query.PageQuery;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PageResponse<T> {

    private List<T> records;

    private Long total;

    private Integer pageNum;

    private Integer pageSize;

    public static <T> PageResponse<T> of(List<T> records, long total, PageQuery query) {
        return PageResponse.<T>builder()
                .records(records == null ? Collections.emptyList() : records)
                .total(total)
                .pageNum(query.getPageNum())
                .pageSize(query.getPageSize())
                .build();
    }
}
