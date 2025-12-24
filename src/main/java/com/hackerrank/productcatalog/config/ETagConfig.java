package com.hackerrank.productcatalog.config;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.filter.ShallowEtagHeaderFilter;

@Configuration
public class ETagConfig {
    /**
     * Filter automático que genera ETags basados en el contenido de la respuesta.
     * Spring calcula el hash MD5 del response body.
     */
    @Bean
    public FilterRegistrationBean<ShallowEtagHeaderFilter> shallowEtagHeaderFilter() {
        FilterRegistrationBean<ShallowEtagHeaderFilter> filterBean = new FilterRegistrationBean<>(
                new ShallowEtagHeaderFilter());

        // Aplicar solo a rutas de API
        filterBean.addUrlPatterns("/products/*");
        filterBean.setName("etagFilter");

        return filterBean;
    }
}