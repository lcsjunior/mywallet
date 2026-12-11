package com.example.wallet.interceptor;

import java.net.URI;
import org.springframework.http.HttpRequest;
import org.springframework.http.ProblemDetail;
import org.springframework.stereotype.Component;
import org.springframework.web.ErrorResponse;

@Component
public class ProblemDetailInterceptor implements ErrorResponse.Interceptor {

  private static final URI DEFAULT_TYPE = URI.create("about:blank");

  @Override
  public void handleError(ProblemDetail problemDetail, ErrorResponse errorResponse) {
    if (problemDetail.getType() == null) {
      problemDetail.setType(DEFAULT_TYPE);
    }
  }

  @Override
  public void handleError(
      ProblemDetail problemDetail, ErrorResponse errorResponse, HttpRequest request) {
    handleError(problemDetail, errorResponse);
    if (problemDetail.getInstance() == null) {
      problemDetail.setInstance(URI.create(request.getURI().getRawPath()));
    }
  }
}
