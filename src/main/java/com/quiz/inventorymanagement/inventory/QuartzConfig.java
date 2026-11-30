package com.quiz.inventorymanagement.inventory;

import org.quartz.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class QuartzConfig {

 @Bean
 public JobDetail stockCheckJobDetail(){
     return JobBuilder.newJob(StockCheckJob.class)
             .withIdentity("stockCheckJob")
             .storeDurably()
             .build();
 }
    @Bean
    public Trigger stockCheckJobTrigger(JobDetail stockCheckJobDetail) {
        return TriggerBuilder.newTrigger()
                .forJob(stockCheckJobDetail)
                .withIdentity("stockCheckTrigger")
                .withSchedule(SimpleScheduleBuilder.simpleSchedule().withIntervalInSeconds(10)
                        .repeatForever())
                .build();
    }
}
