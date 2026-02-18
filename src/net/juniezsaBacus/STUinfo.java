package net.juniezsaBacus;

public class STUinfo {
    
    private String STUfirstname;
    private String STUlastname;
    private String STUid;
    private String STUgender;
    private String STUyear;
    private String STUprogramcode;

    public void setFirstname(String Fname){
        STUfirstname = Fname;
    }
    public void setLastname(String Lname){
        STUlastname = Lname;
    }
    public void setSTUid(String id){
        STUid = id;
    }
    public void setSTUgender(String gender){
        STUgender = gender;
    }
    public void setSTUyear(String year){
        STUyear = year;
    }
    public void setSTUprogramcode(String programcode){
        STUprogramcode = programcode;
    }

    public String getSTUfirstname(){
        return STUfirstname;
    }
    public String getSTUlastname(){
        return STUlastname;
    }
    public String getSTUid(){
        return STUid;
    }
    public String getSTUgender(){
        return STUgender;
    }
    public String getSTUyear(){
        return STUyear;
    }
    public String getSTUprogramcode(){
        return STUprogramcode;
    }

    STUinfo(String Fname, String Lname, String id, String gender, String year, String programcode){
        this.STUfirstname = Fname;
        this.STUlastname = Lname;
        this.STUid = id;
        this.STUgender = gender;
        this.STUyear = year;
        this.STUprogramcode = programcode;
    }
}
