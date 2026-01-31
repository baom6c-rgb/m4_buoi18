package com.codegym;

import com.codegym.model.Weather;
import com.codegym.repository.WeatherRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringBootWeatherApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringBootWeatherApplication.class, args);
    }

    // Tạo dữ liệu mẫu khi ứng dụng chạy
    @Bean
    CommandLineRunner init(WeatherRepository repo) {
        return args -> {
            repo.save(new Weather("hanoi", "Mát mẻ, có mưa nhẹ", 23.5));
            repo.save(new Weather("danang", "Nắng đẹp", 30.2));
            repo.save(new Weather("hochiminh", "Nắng nóng", 34.1));
        };
    }
}
