package com.example.soap.ws.Endpoint;
import org.springframework.ws.server.endpoint.annotation.*;
import com.example.soap.ws.loaneligibility.*;
import com.example.soap.ws.Service.LoanEligibilityService;
@Endpoint
public class LoanEligibilityindicatorEndpoint {
  private static final String NAMESPACE = "http://www.example.com/soap/ws/loanEligibility";
  private final LoanEligibilityService service;
  public LoanEligibilityindicatorEndpoint(LoanEligibilityService service) { this.service = service; }
  @PayloadRoot(namespace = NAMESPACE, localPart = "CustomerRequest")
  @ResponsePayload
  public Acknowledgement getLoanStatus(@RequestPayload CustomerRequest request) {
    return service.checkLoanEligibility(request);
  }
}
