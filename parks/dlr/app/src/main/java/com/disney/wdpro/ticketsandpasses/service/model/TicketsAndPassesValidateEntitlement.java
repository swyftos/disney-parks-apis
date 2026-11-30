package com.disney.wdpro.ticketsandpasses.service.model;

import com.disney.wdpro.ticketsandpasses.service.FailureReason;
import com.google.common.base.p;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class TicketsAndPassesValidateEntitlement {
    private EntitlementType entitlementType;
    private Status status;
    private p<FailureReason> reason = p.a();
    private p<String> entitlementId = p.a();

    public enum EntitlementType {
        WILLCALLATS,
        WILLCALLSF,
        WILLCALLNS,
        CLAIM_DLR,
        TICKERATE_BARCODE,
        VISUAL_ID,
        VISUALID,
        TRANSFER_BARCODE,
        VISUALID_LINKED_TICKET,
        BARCODE,
        OTHER
    }

    public enum Status {
        SUCCESS,
        VALIDATED,
        ERROR,
        error,
        VALIDATION_FAILED
    }

    public p<String> getEntitlementId() {
        return this.entitlementId;
    }

    public EntitlementType getEntitlementType() {
        EntitlementType entitlementType = this.entitlementType;
        return entitlementType == null ? EntitlementType.OTHER : entitlementType;
    }

    public p<FailureReason> getReason() {
        return this.reason;
    }

    public Status getStatus() {
        return this.status;
    }
}
