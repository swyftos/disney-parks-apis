package com.disney.wdpro.ticketsandpasses.service.model.evas;

import com.google.common.base.p;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class ParkAccessInformation implements Serializable {
    private static final long serialVersionUID = 1;
    private p<String> parkType = p.a();
    private p<List<ParkAccessDetails>> parkAccessDetails = p.a();

    public p<List<ParkAccessDetails>> getParkAccessDetails() {
        return this.parkAccessDetails;
    }

    public p<String> getParkType() {
        return this.parkType;
    }
}
