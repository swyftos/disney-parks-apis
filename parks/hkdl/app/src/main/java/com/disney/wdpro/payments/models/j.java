package com.disney.wdpro.payments.models;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class j {
    private String amount;
    private String date;

    public j(String str, String str2) {
        c(str);
        d(str2);
    }

    public String a() {
        return this.amount;
    }

    public String b() {
        return this.date;
    }

    public void c(String str) {
        this.amount = str;
    }

    public void d(String str) {
        this.date = str;
    }
}
