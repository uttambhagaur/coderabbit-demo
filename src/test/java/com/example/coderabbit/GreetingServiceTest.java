package com.example.coderabbit;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class GreetingServiceTest {

    @Autowired
    GreetingService service;

    @Test
    void formatsNameProperly() {
        String result = service.formatGreeting("Alice");
        assertThat(result).isEqualTo("Hello, Alice!");
    }

    @Test
    void handlesBlankName() {
        String result = service.formatGreeting("");
        assertThat(result).isEqualTo("Hello, Coderabbit!");
    }
}
