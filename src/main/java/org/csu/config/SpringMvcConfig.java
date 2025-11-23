package org.csu.config;

import org.csu.interceptor.ResourcesInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PropertiesLoaderUtils;
import org.springframework.web.servlet.config.annotation.DefaultServletHandlerConfigurer;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.context.annotation.ComponentScan;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;

@Configuration
@ComponentScan("com.itheima.controller")
@EnableWebMvc
public class SpringMvcConfig implements WebMvcConfigurer {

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