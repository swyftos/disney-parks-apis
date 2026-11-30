package com.disney.wdpro.facility.model;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class DSPSchedule implements Serializable {
    private List<OperationSchedule> operationSchedules;
    private String serverTime;

    public List<OperationSchedule> getOperationSchedules() {
        return this.operationSchedules;
    }

    public String getServerTime() {
        return this.serverTime;
    }

    public void setOperationSchedules(List<OperationSchedule> list) {
        this.operationSchedules = list;
    }

    public void setServerTime(String str) {
        this.serverTime = str;
    }
}
