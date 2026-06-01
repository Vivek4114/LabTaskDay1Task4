package com.nit.main;

import java.io.File;

import org.springframework.context.support.FileSystemXmlApplicationContext;

import com.nit.sbeans.ElectricityBillGenerator;

public class DisplayElectricBill {
	public static void main(String[] args) {
		FileSystemXmlApplicationContext ctx = new FileSystemXmlApplicationContext("src/com/nit/config/AppConfig.xml");
		ElectricityBillGenerator bean =(ElectricityBillGenerator) ctx.getBean("ebg");
		System.out.println("Bill is : " +  bean.generateBill());
	}
}
