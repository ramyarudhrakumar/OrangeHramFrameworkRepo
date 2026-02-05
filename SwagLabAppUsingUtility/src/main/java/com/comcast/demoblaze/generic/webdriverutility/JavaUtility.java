package com.comcast.demoblaze.generic.webdriverutility;


import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;


public class JavaUtility {
public int getRandomNumber(){

	Random random = new Random();
	int randomnum = random.nextInt(5000);
	return randomnum;
	
}
public String getSystemDateYYYYMMDD() {
	Date dateObj = new Date();
	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
	String date = sdf.format(dateObj);		
	return date;

}
}
