package com.disney.wdpro.ticketsandpasses.service.model;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class SessionCommitResponse implements Serializable {
    private static final long serialVersionUID = 1;
    private final EntitlementData entitlements;

    public SessionCommitResponse(EntitlementData entitlementData) {
        this.entitlements = entitlementData;
    }

    public EntitlementData getEntitlements() {
        return this.entitlements;
    }
}
