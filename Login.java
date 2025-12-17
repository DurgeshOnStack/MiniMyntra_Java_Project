package com.Myntra;

public class Login {
private String userName;
private String userId;
private String uPass;
private String password="Durgesh@123";
Login(){
	this.userName="Unknown";
	this.userId="Unknown";
	this.password="Unknown";
}
Login(String userName,String userId,String uPass){
	setUserName(userName);
	setUserId(userId);
	setPassword(uPass);
}
public String getUserName() {
	return userName;
}
public void setUserName(String userName) {
	if(userName.isEmpty()==false) {
	this.userName = userName;
	}
	else {
		System.out.println("Please provide an UserName!");
	System.exit(0);
	}
}
public String getUserId() {
	return userId;
}
public void setUserId(String userId) {
	if(!userId.isEmpty()) {
		this.userId = userId;
		}
		else {
			System.out.println("Please provide an userId!");
			return;
		}
}
public String getPassword() {
	return password;
}
public void setPassword(String uPass) {
	if(uPass.equals(password)) {
		System.out.println("Login Successfull.\n");
	}
	else {
		System.out.println("Wrong password. Please try again!");
		System.exit(0);
	}
}
public  String toString() {
	return "UserName: "+userName+
			"\nUserID : "+userId+
			"\\nPassword : "+password;
}

}
