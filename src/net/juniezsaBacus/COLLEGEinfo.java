package net.juniezsaBacus;

public class COLLEGEinfo {
    
    private String collegeCODE;
    private String collegeNAME;

    public void setcollegeCODE(String CODE){
        collegeCODE = CODE;
    }
    public void setcollegeNAME(String NAME){
        collegeNAME = NAME;
    }

    public String getcollegeCODE(){
        return collegeCODE;
    }
    public String getcollegeNAME(){
        return collegeNAME;
    }

    COLLEGEinfo(String CODE, String NAME){
        this.collegeCODE =CODE;
        this.collegeNAME = NAME;
    }
}
