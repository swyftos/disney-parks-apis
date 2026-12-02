package com.disney.cruise.disneycruise.db.entities;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class MusterDrillFlow {
    private String checkInFlow;
    private int id;

    public MusterDrillFlow(int id, String checkInFlow) {
        this.id = id;
        this.checkInFlow = checkInFlow;
    }

    public int getId() {
        return this.id;
    }

    public String getCheckInFlow() {
        return this.checkInFlow;
    }
}
