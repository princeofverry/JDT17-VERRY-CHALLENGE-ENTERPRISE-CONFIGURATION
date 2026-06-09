package com.indivaragroup.jdt17.spring.boot.enterprise.startup;

import com.indivaragroup.jdt17.spring.boot.enterprise.config.CompanyProperties;
import com.indivaragroup.jdt17.spring.boot.enterprise.config.DatabaseProperties;
import com.indivaragroup.jdt17.spring.boot.enterprise.config.FeatureProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class StartupReportRunner implements ApplicationRunner {
    private final CompanyProperties company;
    private final DatabaseProperties database;
    private final FeatureProperties feature;

    private final Environment environment;

    @Override
    public void run(ApplicationArguments args) {

        String profile = environment.getProperty("string.profiles.active", "default");
        System.out.println("""
===================================
Environment : %s
Company     : %s
Timezone    : %s

Features
---------
Attendance      : %s
Direct Selling  : %s
Loyalty         : %s

Database Password : ********
===================================
"""
                .formatted(
                        profile,
                        company.name(),
                        company.Timezone(),
                        feature.attendance()
                                ? "ENABLED"
                                : "DISABLED",
                        feature.directSelling()
                                ? "ENABLED"
                                : "DISABLED",
                        feature.loyalty()
                                ? "ENABLED"
                                : "DISABLED"
                ));
    }
}
