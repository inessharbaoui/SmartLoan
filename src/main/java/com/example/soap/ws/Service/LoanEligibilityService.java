package com.example.soap.ws.Service;
import java.util.List;
import org.springframework.stereotype.Service;
import com.example.soap.ws.loaneligibility.*;
@Service
public class LoanEligibilityService {
  public Acknowledgement checkLoanEligibility(CustomerRequest request) {
    Acknowledgement a = new Acknowledgement();
    List<String> m = a.getCriteriaMismatch();
    if (!(request.getAge() > 30 && request.getAge() <= 60)) m.add("Person age should in between 30 to 60");
    if (!(request.getYearlyIncome() > 200000)) m.add("minimum income should be more than 200000");
    if (!(request.getCibilScore() > 500)) m.add("Low CIBIL Score please try after 6 month");
    a.setIsEligible(m.isEmpty());
    a.setApprovedAmount(m.isEmpty() ? 500000 : 0);
    return a;
  }
}
