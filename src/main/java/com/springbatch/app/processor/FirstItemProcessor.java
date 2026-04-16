package com.springbatch.app.processor;

import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

@Component
public class FirstItemProcessor implements ItemProcessor<Integer,Long>{


	@Override
	public Long process(Integer item) throws Exception {
		System.out.println("Dentro del item processsor");
		System.out.println("Item processor: "+item);
		return Long.valueOf(item + 10);
	}

}
