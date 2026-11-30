package com.disney.wdpro.service.dto;

import com.google.common.base.p;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class OlciEligibilityDTO {
    private int leadTime;
    private p<String> status = p.a();
    private p<String> startTime = p.a();
    private p<String> startDate = p.a();

    public int getLeadTime() {
        return this.leadTime;
    }

    public p<String> getStartDate() {
        return this.startDate;
    }

    public p<String> getStartTime() {
        return this.startTime;
    }

    public p<String> getStatus() {
        return this.status;
    }
}
