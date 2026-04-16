package com.springbatch.app.listener;

import org.springframework.batch.core.ExitStatus;
import org.springframework.batch.core.StepExecution;
import org.springframework.batch.core.StepExecutionListener;
import org.springframework.stereotype.Component;

@Component
public class FirstStepListener implements StepExecutionListener{

	@Override
	public void beforeStep(StepExecution stepExecution) {
		System.out.println("This is before step "+ stepExecution.getStepName());
		System.out.println("Job execution context "+ stepExecution.getJobExecution().getExecutionContext());
		System.out.println("Step execution context "+ stepExecution.getExecutionContext());
		
		stepExecution.getExecutionContext().put("name", "Spring Batch Example Step");
	}

	@Override
	public ExitStatus afterStep(StepExecution stepExecution) {
		System.out.println("This is after step "+ stepExecution.getStepName());
		System.out.println("Job execution context "+ stepExecution.getJobExecution().getExecutionContext());
		System.out.println("Step execution context "+ stepExecution.getExecutionContext());
		
		return ExitStatus.COMPLETED;
	}
}
