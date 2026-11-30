package com.disney.wdpro.reservations_linking_ui.model;

import java.io.Serializable;

/* JADX INFO: loaded from: classes26.dex */
public abstract class g implements Serializable {
    private static final long serialVersionUID = -7936026782546616312L;
    private String facilityId;
    private String facilityName;
    private String id;
    private String reservationNumber;
    private String type;

    public String a() {
        return this.facilityId;
    }

    public String b() {
        return this.facilityName;
    }

    public String c() {
        return this.reservationNumber;
    }

    public void d(String str) {
        this.facilityId = str;
    }

    public void e(String str) {
        this.facilityName = str;
    }

    public void f(String str) {
        this.reservationNumber = str;
    }
}
