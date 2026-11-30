package com.disney.wdpro.facialpass.service.models;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class AnnualPassOptInModel {
    private String annualPassUrl;
    private String fullName;
    private String governmentId;
    private boolean isOptIn;
    private String passName;
    private String passType;
    private String visualId;

    public AnnualPassOptInModel(String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        this.visualId = str;
        this.passType = str2;
        this.passName = str3;
        this.fullName = str4;
        this.governmentId = str5;
        this.annualPassUrl = str6;
        this.isOptIn = z;
    }

    public String getAnnualPassUrl() {
        return this.annualPassUrl;
    }

    public String getFullName() {
        return this.fullName;
    }

    public String getGovernmentId() {
        return this.governmentId;
    }

    public String getPassName() {
        return this.passName;
    }

    public String getPassType() {
        return this.passType;
    }

    public String getVisualId() {
        return this.visualId;
    }

    public boolean isOptIn() {
        return this.isOptIn;
    }

    public void setAnnualPassUrl(String str) {
        this.annualPassUrl = str;
    }

    public void setFullName(String str) {
        this.fullName = str;
    }

    public void setGovernmentId(String str) {
        this.governmentId = str;
    }

    public void setOptIn(boolean z) {
        this.isOptIn = z;
    }

    public void setPassName(String str) {
        this.passName = str;
    }

    public void setPassType(String str) {
        this.passType = str;
    }

    public void setVisualId(String str) {
        this.visualId = str;
    }
}
