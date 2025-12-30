package com.github.freddy.config;  // ou muda para com.seunome.projeto.config

import com.github.freddy.mapper.ProductMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.web.config.EnableSpringDataWebSupport;
import static org.springframework.data.web.config.EnableSpringDataWebSupport.PageSerializationMode.VIA_DTO;

@Configuration
@EnableSpringDataWebSupport(pageSerializationMode = VIA_DTO)
public class BeanConfig {

    @Bean
    public ProductMapper productMapper() {
        // Bean gerenciado pelo Core do Spring
        return new ProductMapper();
    }
}
