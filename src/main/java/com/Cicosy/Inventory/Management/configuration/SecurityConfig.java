package com.Cicosy.Inventory.Management.configuration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.security.Security;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain (HttpSecurirty http) throws Exception{

        Security httpSecurity=http.sessionManagement(menagement -> menegement.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequest(Authorize-> Authorize.requestMatchers(*/api/**").authenticated())
                 .requestMatchers(*/api/super-admin/**").hasRole("ADMIN")
                 .anyRequest().permitAll()).addFilterBefore(new JwtValidator(),BasicAuthenticationFilter.class)
                 .csrf(AbstractHttpConfigurer::disable)
                 .cars(
                 cars ->cars.configurationSource(carsConfigarationSource())
)
        return null;


    }
}

                 private CorsConfigureationSource corsConfigurationSource( ){

                 return new CorsConfigurationSource(){
                 @Override

                private CorsConfigureationSource corsConfigurationSource(httpServletRequest request ){
                return null;
                }
                }
                 }