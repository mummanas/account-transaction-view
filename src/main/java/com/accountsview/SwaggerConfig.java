package com.accountsview;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;

import springfox.documentation.builders.ApiInfoBuilder;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.service.Contact;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

/*
 * Swagger Default Configuration Details
 * @ author Srinivasa
 */

@Configuration
@EnableSwagger2
public class SwaggerConfig {

	Logger logger = LoggerFactory.getLogger("SwaggerConfig.class");
	public static final Contact DEFAULT_CONTACT = new Contact("Accounts View Team", "v2/api-docs",
			"user@accoutnsview.com");

	@SuppressWarnings("unused")
	private ApiInfo apiEndPointsInfo() {
		return new ApiInfoBuilder().title("Accounts View REST API").description("REST API Definitions")
				.contact(DEFAULT_CONTACT).license("1.0").version("1.0.0").build();
	}
}
