package com.example.soap.ws.Config;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.*;
import org.springframework.core.io.ClassPathResource;
import org.springframework.ws.config.annotation.EnableWs;
import org.springframework.ws.transport.http.MessageDispatcherServlet;
import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;
import org.springframework.xml.xsd.*;
@Configuration
@EnableWs
public class SoapWSConfig {
  @Bean
  public ServletRegistrationBean<MessageDispatcherServlet> messageDispatcherServlet(ApplicationContext context) {
    MessageDispatcherServlet s = new MessageDispatcherServlet();
    s.setApplicationContext(context);
    s.setTransformWsdlLocations(true);
    return new ServletRegistrationBean<>(s, "/ws/*");
  }
  @Bean(name = "loanEligibility")
  public DefaultWsdl11Definition wsdl(XsdSchema schema) {
    DefaultWsdl11Definition d = new DefaultWsdl11Definition();
    d.setPortTypeName("LoanEligibilityindicator");
    d.setLocationUri("/ws");
    d.setTargetNamespace("http://www.example.com/soap/ws/loanEligibility");
    d.setSchema(schema);
    return d;
  }
  @Bean
  public XsdSchema schema() { return new SimpleXsdSchema(new ClassPathResource("loaneligibility.xsd")); }
}
