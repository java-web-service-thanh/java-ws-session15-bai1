package com.re.bai01;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(authorize -> authorize
                        // 1. Cấu hình các đường dẫn công khai (permitAll) xếp ĐẦU TIÊN
                        .requestMatchers("/", "/public/**").permitAll()

                        // 2. Cấu hình phân quyền dựa trên vai trò cho các trang quản trị
                        // Lưu ý: hasRole("ADMIN") sẽ tự động kiểm tra authority dạng "ROLE_ADMIN" trong hệ thống
                        .requestMatchers("/admin/**").hasRole("ADMIN")

                        // 3. Mọi request còn lại (ví dụ: /user/profile) bắt buộc phải đăng nhập thành công
                        .anyRequest().authenticated()
                )
                // Sử dụng cấu hình Form Login mặc định của Spring Security
                .formLogin(form -> form.permitAll())
                // Cấu hình Logout mặc định công khai
                .logout(logout -> logout.permitAll());

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
        // Tạo người dùng thông thường (Vai trò USER)
        UserDetails user = User.builder()
                .username("user")
                .password(passwordEncoder.encode("password"))
                .roles("USER") // Spring Security tự động map thành Authority: ROLE_USER
                .build();

        // Tạo người dùng quản trị (Vai trò ADMIN)
        UserDetails admin = User.builder()
                .username("admin")
                .password(passwordEncoder.encode("password"))
                .roles("ADMIN") // Spring Security tự động map thành Authority: ROLE_ADMIN
                .build();

        return new InMemoryUserDetailsManager(user, admin);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        // Sử dụng BCrypt làm cơ chế mã hóa mật khẩu tiêu chuẩn
        return new BCryptPasswordEncoder();
    }
}