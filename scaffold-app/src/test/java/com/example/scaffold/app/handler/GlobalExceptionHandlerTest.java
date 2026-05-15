package com.example.scaffold.app.handler;

import com.example.scaffold.common.exception.BizException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.scaffold.app.config.TraceIdFilter;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = GlobalExceptionHandlerTest.TestController.class)
@Import({GlobalExceptionHandler.class, GlobalExceptionHandlerTest.TestController.class, TraceIdFilter.class})
class GlobalExceptionHandlerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturnBusinessErrorWhenBizExceptionThrown() throws Exception {
        mockMvc.perform(get("/test/biz-error").header("X-Trace-Id", "biz-trace-id"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("B0001"))
                .andExpect(jsonPath("$.message").value("business failed"))
                .andExpect(jsonPath("$.traceId").value("biz-trace-id"));
    }

    @Test
    void shouldReturnParamErrorWhenRequestBodyInvalid() throws Exception {
        mockMvc.perform(post("/test/validate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("A0400"))
                .andExpect(jsonPath("$.traceId").exists());
    }

    @Test
    void shouldReturnParamErrorWhenRequestParamMissing() throws Exception {
        mockMvc.perform(get("/test/required-param"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("A0400"));
    }

    @Test
    void shouldReturnSystemErrorWhenUnknownExceptionThrown() throws Exception {
        mockMvc.perform(get("/test/system-error"))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.code").value("B0500"))
                .andExpect(jsonPath("$.message").value("system error"))
                .andExpect(jsonPath("$.traceId").exists());
    }

    @RestController
    public static class TestController {

        @GetMapping("/test/biz-error")
        void bizError() {
            throw new BizException("business failed");
        }

        @PostMapping("/test/validate")
        void validate(@Valid @RequestBody TestRequest request) {
        }

        @GetMapping("/test/required-param")
        void requiredParam(@RequestParam String keyword) {
        }

        @GetMapping("/test/system-error")
        void systemError() {
            throw new IllegalStateException("internal details");
        }
    }

    static class TestRequest {

        @NotBlank
        private String name;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }
}
