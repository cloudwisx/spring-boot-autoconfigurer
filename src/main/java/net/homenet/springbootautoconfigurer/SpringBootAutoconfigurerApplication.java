package net.homenet.springbootautoconfigurer;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.condition.ConditionEvaluationReport;

@SpringBootApplication
public class SpringBootAutoconfigurerApplication implements ApplicationRunner {

    public static void main(String[] args) {
        SpringApplication.run(SpringBootAutoconfigurerApplication.class, args);
    }

    private final ConditionEvaluationReport report;
    public SpringBootAutoconfigurerApplication(
        @SuppressWarnings("SpringJavaInjectionPointsAutowiringInspection")
        ConditionEvaluationReport report
    ) {
        this.report = report;
    }

    /**
     * 스프링 부트의 자동구성으로 등록된 빈과 어떤 조건을 만족해 빈으로 등록되었는지 표시
     */
    @Override
    @SuppressWarnings("MappingBeforeCount")
    public void run(ApplicationArguments args) {
        long count = report.getConditionAndOutcomesBySource().entrySet().stream()
            .filter(entry -> entry.getValue().isFullMatch())
            .filter(entry -> !entry.getKey().contains("Jmx"))
            .peek(entry -> {
                System.out.println(entry.getKey());
                entry.getValue().forEach(co -> System.out.println("\t" + co.getOutcome()));
                System.out.println();
            })
            .count();

        System.out.println("Count=" + count);
    }
}
