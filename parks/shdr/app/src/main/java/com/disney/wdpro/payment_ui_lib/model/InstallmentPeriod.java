package com.disney.wdpro.payment_ui_lib.model;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class InstallmentPeriod {
    private String installmentPeriod;
    private String installmentPeriodWithMonth;

    public InstallmentPeriod(String str, String str2) {
        this.installmentPeriod = str;
        this.installmentPeriodWithMonth = str2;
    }

    public String getInstallmentPeriod() {
        return this.installmentPeriod;
    }

    public String toString() {
        return this.installmentPeriodWithMonth;
    }
}
