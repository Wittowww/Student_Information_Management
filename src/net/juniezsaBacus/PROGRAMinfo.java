package net.juniezsaBacus;

public class PROGRAMinfo {
    
    private String programCODE;
    private String programNAME;
    private String programCOLLEGE;

    public void setPROGRAMcode( String code){
        programCODE = code;
    }
    public void setPROGRAMname(String name){
        programNAME = name;
    }
    public void setPROGRAMcollege(String college){
        programCOLLEGE = college;
    }

    public String getPROGRAMcode(){
        return programCODE;
    }
    public String getPROGRAMname(){
        return programNAME;
    }
    public String getPROGRAMcollege(){
        return programCOLLEGE;
    }

    PROGRAMinfo(String code, String name, String college){
        this.programCODE = code;
        this.programNAME = name;
        this.programCOLLEGE = college;
    }
}
