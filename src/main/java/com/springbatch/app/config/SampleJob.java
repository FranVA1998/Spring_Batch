package com.springbatch.app.config;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

import com.springbatch.app.listener.FirstJobListener;
import com.springbatch.app.listener.FirstStepListener;
import com.springbatch.app.processor.FirstItemProcessor;
import com.springbatch.app.reader.FirstItemReader;
import com.springbatch.app.service.SecondTasklet;
import com.springbatch.app.writer.FirstItemWriter;

@Configuration
public class SampleJob {
	
	/*
	@Autowired
	private SecondTasklet secondTasklet;
	
	@Autowired
	private FirstJobListener firstJobListener;
	
	@Autowired
	private FirstStepListener firstStepListener;
	*/
	
	@Autowired
	private FirstItemReader firstItemReader;
	
	@Autowired
	private FirstItemProcessor firstItemProcessor;
	
	@Autowired
	private FirstItemWriter firstItemWriter;
	
	/*
	@Bean
	public Job firstJob(JobRepository jobRepository, Step firstStep, Step secondStep) {
		return  new JobBuilder("firstJob", jobRepository)
				.incrementer(new RunIdIncrementer())
				.start(firstStep)
				.next(secondStep)
				.listener(firstJobListener)
				.build();
	}
	*/
	
	@Bean
	public Job secondJob(JobRepository jobRepository, 
						Step firstChunkStep
						) {
		return new JobBuilder("secondJob", jobRepository)
				.incrementer(new RunIdIncrementer())
				.start(firstChunkStep)
				.build();
	}
	
	/*
	@Bean
	public Step firstStep(JobRepository jobRepository,
							PlatformTransactionManager transactionManager,
							Tasklet firstTasklet) {
		return new StepBuilder("firstStep", jobRepository)
                .tasklet(firstTasklet, transactionManager)
                .listener(firstStepListener)
				.build();
	}
	
	@Bean
	public Step secondStep(JobRepository jobRepository,
							PlatformTransactionManager transactionManager
							//,Tasklet secondtTasklet OLD
							) {
		return new StepBuilder("secondStep", jobRepository)
				//.tasklet(secondtTasklet, transactionManager) OLD
				.tasklet(secondTasklet, transactionManager) // NEW
				.build();
				
	}
	*/
	
	@Bean
	public Step firstChunkStep(JobRepository jobRepository,
							PlatformTransactionManager transactionManager) {
		return new StepBuilder("firstChunkStep", jobRepository)
				.<Integer, Long>chunk(5, transactionManager)
				.reader(firstItemReader)
				//.processor(firstItemProcessor)
				.writer(firstItemWriter)
				.build();
				
	}
	
	
	/*
	@Bean
	public Tasklet firstTasklet() {
		 return (contribution, chunkContext) -> {
	            System.out.println("This is first tasklet step.");
	            System.out.println("Job execution context in tasklet "+ chunkContext.getStepContext().getStepExecution().getJobExecution().getExecutionContext());
	            return RepeatStatus.FINISHED;
	  };
	}
	*/
	
//	@Bean
//	public Tasklet secondtTasklet() {
//		 return (contribution, chunkContext) -> {
//	            System.out.println("This is second tasklet step.");
//	            return RepeatStatus.FINISHED;
//	  };
//	}

}
