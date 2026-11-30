package com.disney.wdpro.ticketsandpasses.linking.data;

import com.disney.wdpro.ticketsandpasses.service.FailureReason;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class EntitlementInfoDataEvent extends ResponseEvent<Void> {
    private LinkingEntitlement entitlement;
    private Throwable errorInfo;
    private FailureReason failedReason;
    private boolean isWillCallOrder;

    public static class EntitlementInfoDataEventBuilder {
        private LinkingEntitlement entitlement;
        private Throwable errorInfo;
        private FailureReason failedReason;

        public EntitlementInfoDataEvent build() {
            return new EntitlementInfoDataEvent(this);
        }

        public EntitlementInfoDataEventBuilder withErrorInfo(Throwable th) {
            this.errorInfo = th;
            return this;
        }

        public EntitlementInfoDataEventBuilder withFailedReason(FailureReason failureReason) {
            this.failedReason = failureReason;
            return this;
        }

        public EntitlementInfoDataEventBuilder withValidatedEntitlement(LinkingEntitlement linkingEntitlement) {
            this.entitlement = linkingEntitlement;
            return this;
        }
    }

    public EntitlementInfoDataEvent(EntitlementInfoDataEventBuilder entitlementInfoDataEventBuilder) {
        this.entitlement = entitlementInfoDataEventBuilder.entitlement;
        this.failedReason = entitlementInfoDataEventBuilder.failedReason;
        this.errorInfo = entitlementInfoDataEventBuilder.errorInfo;
    }

    public Throwable getErrorInfo() {
        return this.errorInfo;
    }

    public FailureReason getFailedReason() {
        return this.failedReason;
    }

    public LinkingEntitlement getValidatedEntitlement() {
        return this.entitlement;
    }

    @Override // com.disney.wdpro.ticketsandpasses.linking.data.ResponseEvent
    public boolean isSuccess() {
        return this.errorInfo == null && !this.isWillCallOrder;
    }

    public boolean isValidEntitlement() {
        return this.entitlement != null;
    }

    public boolean isWillCallOrder() {
        return this.isWillCallOrder;
    }

    public EntitlementInfoDataEvent(boolean z) {
        this.isWillCallOrder = z;
    }
}
