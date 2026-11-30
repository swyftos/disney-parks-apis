package com.disney.wdpro.ticketsandpasses.service.model.evas;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class UpsellPrice implements Serializable {
    private static final long serialVersionUID = 1;
    private String difference;
    private String differenceDescription;

    public String getDifference() {
        return this.difference;
    }

    public String getDifferenceDescription() {
        return this.differenceDescription;
    }
}
