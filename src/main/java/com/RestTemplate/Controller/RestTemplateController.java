package com.RestTemplate.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class RestTemplateController {
	@Autowired
	RestTemplate rt;
	@GetMapping("/getHello")
	public String getHello()
	{
	String url="http://localhost:8080/get";
	ResponseEntity<String>x=rt.exchange(url,HttpMethod.GET,null,String.class);
	String b=x.getBody();
	return b;
	}
	@GetMapping("/getcheck")
	public Integer getCheck()
	{
		String url="http://localhost:8080/get8?a=89&b=7";
		ResponseEntity<Integer> x=rt.exchange(url,HttpMethod.GET,null,Integer.class);
		Integer b=x.getBody();
		return b;
	}
	@GetMapping("/getequal")
	public String getequal()
	{
		String url="http://localhost:8080/get3?a=Onesoft&b=onesoft@994030";
		ResponseEntity<String>x=rt.exchange(url,HttpMethod.GET,null,String.class);
		String b=x.getBody();
		return b;
	}
	@GetMapping(value="/getAllvalue")
	public List<PojoMobile> getAllvalue()
	{
		String url="http://localhost:8082/mob/api/getvalue";
		ResponseEntity<List<PojoMobile>>x=rt.exchange(url,HttpMethod.GET,null,new ParameterizedTypeReference<List<PojoMobile>>(){});
		List<PojoMobile> b=x.getBody();                                                                                                                                                                                                                                                                                                                                   
		return b;
	}
}


