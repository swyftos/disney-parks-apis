package com.disney.cruise.disneycruise.db.entities;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
