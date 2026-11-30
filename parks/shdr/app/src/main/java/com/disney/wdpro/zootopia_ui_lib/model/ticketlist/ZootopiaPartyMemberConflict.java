package com.disney.wdpro.zootopia_ui_lib.model.ticketlist;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class ZootopiaPartyMemberConflict implements Serializable {
    private static final long serialVersionUID = 1;
    private String message;
    private String vid;

    public String getMessage() {
        return this.message;
    }

    public String getVid() {
        return this.vid;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setVid(String str) {
        this.vid = str;
    }
}
