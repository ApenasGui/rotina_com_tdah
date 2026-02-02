package com.apenasgui.rotina_com_tdah.Entities.enums;

public enum MissionStatus {
    PENDING(1),
    DELAYED(2),
    COMPLETED(3);

    private int code;

    private MissionStatus(int code){
        this.code = code;
    }

    public int getCode() {
        return code;
    }

    public static MissionStatus valueOf(int code){
        for (MissionStatus value : MissionStatus.values()){
            if(value.getCode() == code){
                return value;
            }
        }
        throw new IllegalArgumentException("Invalid Mission Status");
    }
}
