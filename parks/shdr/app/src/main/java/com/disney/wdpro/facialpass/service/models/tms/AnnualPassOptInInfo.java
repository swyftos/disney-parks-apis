package com.disney.wdpro.facialpass.service.models.tms;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class AnnualPassOptInInfo implements Serializable {
    private String annualPassUrl;
    private String fullName;
    private String governmentId;
    private String guestAgeGroup;
    private String passName;
    private String passType;
    private String sku;
    private String visualId;

    public static class Builder {
        private String annualPassUrl;
        private String fullName;
        private String governmentId;
        private String guestAgeGroup;
        private String passName;
        private String passType;
        private String sku;
        private String visualId;

        public Builder(String str, String str2) {
            this.visualId = str;
            this.passName = str2;
        }

        public AnnualPassOptInInfo builder() {
            return new AnnualPassOptInInfo(this);
        }

        public Builder withAnnualPassUrl(String str) {
            this.annualPassUrl = str;
            return this;
        }

        public Builder withFullName(String str) {
            this.fullName = str;
            return this;
        }

        public Builder withGovernmentId(String str) {
            this.governmentId = str;
            return this;
        }

        public Builder withGuestAgeGroup(String str) {
            this.guestAgeGroup = str;
            return this;
        }

        public Builder withPassType(String str) {
            this.passType = str;
            return this;
        }

        public Builder withSku(String str) {
            this.sku = str;
            return this;
        }
    }

    public AnnualPassOptInInfo(Builder builder) {
        this.visualId = builder.visualId;
        this.passName = builder.passName;
        this.fullName = builder.fullName;
        this.guestAgeGroup = builder.guestAgeGroup;
        this.governmentId = builder.governmentId;
        this.sku = builder.sku;
        this.annualPassUrl = builder.annualPassUrl;
        this.passType = builder.passType;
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

    public String getGuestAgeGroup() {
        return this.guestAgeGroup;
    }

    public String getPassName() {
        return this.passName;
    }

    public String getPassType() {
        return this.passType;
    }

    public String getSku() {
        return this.sku;
    }

    public String getVisualId() {
        return this.visualId;
    }
}
