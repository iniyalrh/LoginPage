package com.example.loginpage.DataModel;

public class DataModel {

   private String gender , email, city;

   public DataModel(String gender , String email , String city){
       this.gender = gender;
       this.email = email;
       this.city = city;

   }

    public DataModel() {

    }

    public String getgender() {
        return gender;}
   public void setgender(String gender){this.gender = gender;}

        public String getemail() {
            return email;}
            public void setemail(String email){this.email = email;}

            public String getcity() {
                return city;}
                public void setcity(String city){this.city = city;}

   }

