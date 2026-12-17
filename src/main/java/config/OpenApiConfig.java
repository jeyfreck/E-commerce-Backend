package config;

import org.springframework.context.annotation.Bean;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.License;
public class OpenApiConfig {
    
@Bean
public OpenAPI OpenStoreAPI() {
    return new OpenAPI()
            .info(new Info()
                .title("OpenStore API")
                .version("1.0")
                .description("API documentation for OpenStore application")
                .contact(new Contact()
                    .name("OpenStore Team")
                    .email("tucorreo@dominio.com"))
                .license(new License()
                    .name("Apache 2.0")
                    .url("http://www.apache.org/licenses/LICENSE-2.0.html")));
    }
}
