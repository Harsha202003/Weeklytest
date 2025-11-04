package com.Weeklytest.service;
import java.sql.ResultSet;

import com.Weeklytest.bean.WeeklyEntity;
import com.Weeklytest.dao.Assessmentdao;
import com.Weeklytest.dao.Pythondao;
import com.Weeklytest.dao.WeeklytestDao;

	public class WeeklytestMappingImpl implements WeeklytestMapping{

		@Override
		public ResultSet fatch(String r) {
			WeeklytestDao d = new WeeklytestDao();
			ResultSet result = d.fatch(r);
			return result;
		}
		
		public ResultSet fatchpython(String r) {
			Pythondao d1=new Pythondao();
			//WeeklytestDao d = new WeeklytestDao();
			System.out.print("hii"+r);
			ResultSet result = d1.fatch(r);
			return result;
		}
		
	

		public ResultSet fatchAssessmentLinks(String course,String type) {
			Assessmentdao dao= new Assessmentdao();
			ResultSet data=dao.fatchdata(course,type);
			return data;
		}
		

	}



