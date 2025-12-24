package User.Service.Application.User_Service.configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@OpenAPIDefinition
@Configuration
public class SwaggerConfig {
        @Bean
        public OpenAPI basicOpenAPI() {
            return new OpenAPI().info(new Info()
                    .title("User Service Application of Book Store Management")
                    .version("2.8.9")
                    .description("It is a User service application of Store Management where User can Issue or Submit the books to the book store by Decreasing or Increasing the book count!"));
        }

}
