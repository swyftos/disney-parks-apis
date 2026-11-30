package com.disney.wdpro.ticketsandpasses.service.model.evas;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class ParkAccessDetails implements Serializable {
    private static final long serialVersionUID = 1;
    private int daysAllowed;
    private int daysRemaining;
    private String eventCode;

    public int getDaysAllowed() {
        return this.daysAllowed;
    }

    public int getDaysRemaining() {
        return this.daysRemaining;
    }

    public String getEventCode() {
        return this.eventCode;
    }
}
