package com.springbatch.app.writer;

import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;
import org.springframework.stereotype.Component;

@Component
public class FirstItemWriter implements ItemWriter<Long>{

	@Override
	public void write(Chunk<? extends Long> chunk) throws Exception {
		System.out.println("Dentro del item writer");
		for(Long item: chunk) {
			System.out.println("Item writer: "+item);
		}
	}

}
