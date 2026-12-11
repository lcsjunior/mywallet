package com.example.wallet.config;

import com.example.wallet.interceptor.IdempotencyInterceptor;
import com.example.wallet.interceptor.ProblemDetailInterceptor;
import java.util.List;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.ErrorResponse;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

  private static final String DEPOSITS_PATH = "/v1/wallets/*/deposits";

  private static final String WITHDRAWALS_PATH = "/v1/wallets/*/withdrawals";

  private static final String TRANSFERS_PATH = "/v1/transfers";

  private final IdempotencyInterceptor idempotencyInterceptor;

  private final ProblemDetailInterceptor problemDetailInterceptor;

  public WebMvcConfig(
      IdempotencyInterceptor idempotencyInterceptor,
      ProblemDetailInterceptor problemDetailInterceptor) {
    this.idempotencyInterceptor = idempotencyInterceptor;
    this.problemDetailInterceptor = problemDetailInterceptor;
  }

  @Override
  public void addInterceptors(InterceptorRegistry registry) {
    registry
        .addInterceptor(idempotencyInterceptor)
        .addPathPatterns(DEPOSITS_PATH, WITHDRAWALS_PATH, TRANSFERS_PATH);
  }

  @Override
  public void addErrorResponseInterceptors(List<ErrorResponse.Interceptor> interceptors) {
    interceptors.add(problemDetailInterceptor);
  }
}
