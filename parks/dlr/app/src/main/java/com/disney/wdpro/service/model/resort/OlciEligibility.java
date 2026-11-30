package com.disney.wdpro.service.model.resort;

import com.disney.wdpro.service.dto.OlciEligibilityDTO;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class OlciEligibility implements Serializable {
    private static final long serialVersionUID = -2971662224295203599L;
    private final int leadTime;
    private final String startDate;
    private final String startTime;
    private final String status;

    protected OlciEligibility(Builder builder) {
        this.leadTime = builder.leadTime;
        this.status = builder.status;
        this.startTime = builder.startTime;
        this.startDate = builder.startDate;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            OlciEligibility olciEligibility = (OlciEligibility) obj;
            if (this.leadTime != olciEligibility.leadTime) {
                return false;
            }
            String str = this.status;
            if (str == null ? olciEligibility.status != null : !str.equals(olciEligibility.status)) {
                return false;
            }
            String str2 = this.startTime;
            if (str2 == null ? olciEligibility.startTime != null : !str2.equals(olciEligibility.startTime)) {
                return false;
            }
            String str3 = this.startDate;
            if (str3 != null) {
                return str3.equals(olciEligibility.startDate);
            }
            if (olciEligibility.startDate == null) {
                return true;
            }
        }
        return false;
    }

    public int getLeadTime() {
        return this.leadTime;
    }

    public String getStartDate() {
        return this.startDate;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public String getStatus() {
        return this.status;
    }

    public int hashCode() {
        int i = this.leadTime * 31;
        String str = this.status;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.startTime;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.startDate;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public static class Builder {
        private int leadTime;
        private String startDate;
        private String startTime;
        private String status;

        public Builder(int i, String str, String str2, String str3) {
            this.leadTime = i;
            this.status = str;
            this.startTime = str2;
            this.startDate = str3;
        }

        public OlciEligibility build() {
            return new OlciEligibility(this);
        }

        public Builder(OlciEligibilityDTO olciEligibilityDTO) {
            this.leadTime = olciEligibilityDTO.getLeadTime();
            if (olciEligibilityDTO.getStatus().d()) {
                this.status = (String) olciEligibilityDTO.getStatus().c();
            }
            if (olciEligibilityDTO.getStartTime().d()) {
                this.startTime = (String) olciEligibilityDTO.getStartTime().c();
            }
            if (olciEligibilityDTO.getStartDate().d()) {
                this.startDate = (String) olciEligibilityDTO.getStartDate().c();
            }
        }
    }
}
