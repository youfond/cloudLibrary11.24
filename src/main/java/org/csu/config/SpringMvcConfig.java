package org.csu.config;

import org.csu.interceptor.ResourcesInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PropertiesLoaderUtils;
import org.springframework.web.servlet.config.annotation.DefaultServletHandlerConfigurer;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.view.InternalResourceViewResolver;
import org.springframework.context.annotation.ComponentScan;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;

@Configuration
@ComponentScan("org.csu.controller")
@EnableWebMvc
public class SpringMvcConfig implements WebMvcConfigurer {

    @Bean
    public InternalResourceViewResolver viewResolver() {
        InternalResourceViewResolver resolver = new InternalResourceViewResolver();
        resolver.setPrefix("/WEB-INF/views/");
        resolver.setSuffix(".jsp");
        return resolver;
    }

    @Override
    public void configureDefaultServletHandling(DefaultServletHandlerConfigurer configurer) {
        configurer.enable();
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        try {
            // 加载权限配置文件
            Resource resource = new ClassPathResource("ignoreUrl.properties");
            Properties properties = PropertiesLoaderUtils.loadProperties(resource);
            String ignoreUrlStr = properties.getProperty("ignoreUrl");
            List<String> ignoreUrls = Arrays.asList(ignoreUrlStr.split(","));
            
            ResourcesInterceptor interceptor = new ResourcesInterceptor();
            interceptor.setIgnoreUrl(ignoreUrls);
            
            registry.addInterceptor(interceptor)
                    .addPathPatterns("/**")
                    .excludePathPatterns("/css/**", "/js/**", "/img/**");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}