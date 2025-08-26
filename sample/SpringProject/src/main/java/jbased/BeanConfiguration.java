package jbased;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {
@Bean
public Account getAccount() {
	Account acn = new Account ();
	acn.setAcc(12345);
	acn.setCustName("sobi");
	acn.setBalance(10000);
	return acn;
	
		
	}

}
