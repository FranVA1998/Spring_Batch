package com.springbatch.app.listener;

import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobExecutionListener;
import org.springframework.stereotype.Component;

@Component
public class FirstJobListener implements JobExecutionListener{

	@Override
	public void beforeJob(JobExecution jobExecution) {
		System.out.println("This is before job "+ jobExecution.getJobInstance().getJobName());
		System.out.println("Job paramns "+ jobExecution.getJobParameters());
		System.out.println("Job execution context "+ jobExecution.getExecutionContext());
		
		jobExecution.getExecutionContext().put("name", "Spring Batch Example");
	}

	@Override
	public void afterJob(JobExecution jobExecution) {
		System.out.println("This is after job "+ jobExecution.getJobInstance().getJobName());
		System.out.println("Job paramns "+ jobExecution.getJobParameters());
		System.out.println("Job execution context "+ jobExecution.getExecutionContext());
	}
	
}
