package com.joke.SpringJokeApp;

import java.sql.*;//class import 

class javajdbc1 {
	public static void main(String []args)throws SQLException{
	 String user = "postgres";
	 String pass = "123";
	 String db = "userdb";
	 String url = "jdbc:postgresql://localhost:5432/"+db;
	try{
	   Class.forName("org.postgresql.Driver");//driver loaded
	   Connection conn = DriverManager.getConnection(url,user,pass);//create connection
	   System.out.println("connection succesfulll");
	   Statement st = conn.createStatement();// prepare statement
	   ResultSet rs = st.executeQuery("Select * from empdetails");//execute query
	    while(rs.next()){
	     String row = rs.getString(1);
	    System.out.println(row);
	    conn.close();
	    } 
	}catch(Exception e ){
	  System.out.println(e);
	  }

  }//close of main method
}//close of class