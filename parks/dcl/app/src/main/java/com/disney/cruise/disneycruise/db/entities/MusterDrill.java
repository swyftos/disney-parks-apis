package com.disney.cruise.disneycruise.db.entities;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class MusterDrill {
    private int id;
    private String stationCode;

    public MusterDrill(int id, String stationCode) {
        this.id = id;
        this.stationCode = stationCode;
    }

    public int getId() {
        return this.id;
    }

    public String getStationCode() {
        return this.stationCode;
    }
}
