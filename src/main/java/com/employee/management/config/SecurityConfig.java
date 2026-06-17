package com.employee.management.config;
import org.springframework.context.annotation.*;import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.*;import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
@Configuration
public class SecurityConfig{
@Bean InMemoryUserDetailsManager users(){
UserDetails a=User.withDefaultPasswordEncoder().username("admin").password("admin123").roles("ADMIN").build();
UserDetails e=User.withDefaultPasswordEncoder().username("employee").password("emp123").roles("EMPLOYEE").build();
return new InMemoryUserDetailsManager(a,e);}
@Bean SecurityFilterChain filter(HttpSecurity http)throws Exception{
http.csrf(c->c.disable()).authorizeHttpRequests(auth->auth
.requestMatchers(HttpMethod.GET,"/employees/**").hasAnyRole("ADMIN","EMPLOYEE")
.requestMatchers(HttpMethod.POST,"/employees/**").hasRole("ADMIN")
.requestMatchers(HttpMethod.DELETE,"/employees/**").hasRole("ADMIN")
.anyRequest().authenticated()).httpBasic(Customizer.withDefaults());
return http.build();}}