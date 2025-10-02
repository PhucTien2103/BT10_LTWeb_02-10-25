package vn.iotstar.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.*;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addInterceptors(InterceptorRegistry r) {
        r.addInterceptor(new LoginInterceptor())
         .addPathPatterns("/user/**", "/admin/**")
         .excludePathPatterns("/login", "/logout", "/css/**", "/js/**", "/images/**", "/assets/**");

        r.addInterceptor(new RoleInterceptor())
         .addPathPatterns("/user/**", "/admin/**")
         .excludePathPatterns("/login", "/logout", "/css/**", "/js/**", "/images/**", "/assets/**");
    }
}
