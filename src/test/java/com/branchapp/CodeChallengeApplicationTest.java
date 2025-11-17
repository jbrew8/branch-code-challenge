package com.branchapp;

import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ConfigurableApplicationContext;

import static org.mockito.Mockito.mockStatic;

@SpringBootTest
public class CodeChallengeApplicationTest {

    @Test
    public void contextLoads() {
        // this test will fail if the spring context can't be loaded
    }

    /**
     * The primary purpose of this test is to get code coverage for the spring boot application
     * main class. This is probably overkill, and I concede that 100% coverage may not be necessary.
     */
    @Test
    public void test_main_class() {

        final String[] EMPTY_ARRAY = new String[0];
        try(MockedStatic<SpringApplication> mocked = mockStatic(SpringApplication.class)) {
            mocked.when(() -> SpringApplication.run(CodeChallengeApplicationTest.class, EMPTY_ARRAY))
                    .thenReturn(Mockito.mock(ConfigurableApplicationContext.class));

            CodeChallengeApplication.main(EMPTY_ARRAY);

            mocked.verify(() -> SpringApplication.run(CodeChallengeApplication.class, EMPTY_ARRAY));
        }
    }
}
