package com.example.scaffold.api.response;

import java.util.Arrays;

import com.example.scaffold.api.query.PageQuery;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class PageResponseTest {

    @Test
    void shouldBuildPageResponseFromQuery() {
        PageQuery query = new PageQuery();
        query.setPageNum(2);
        query.setPageSize(10);

        PageResponse<String> response = PageResponse.of(Arrays.asList("a", "b"), 12L, query);

        assertThat(response.getRecords()).containsExactly("a", "b");
        assertThat(response.getTotal()).isEqualTo(12L);
        assertThat(response.getPageNum()).isEqualTo(2);
        assertThat(response.getPageSize()).isEqualTo(10);
        assertThat(query.getOffset()).isEqualTo(10);
    }
}
