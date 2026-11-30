package com.disney.wdpro.ticketsandpasses.service.api.tms;

import com.google.common.base.s;
import java.util.Calendar;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class SellableProductsRequestData {
    private String contextId;
    private String destination;
    private String ownerId;
    private Calendar sellableOnDate;
    private String storeId;
    private boolean useEnv2;

    public static class Builder {
        private String contextId;
        private String destination;
        private String ownerId;
        private Calendar sellableOnDate;
        private String storeId;
        private boolean useEnv2;

        public SellableProductsRequestData build() {
            s.t(this.ownerId, "The field ownerId is mandatory");
            s.t(this.storeId, "The field storeId is mandatory");
            s.t(this.destination, "The field destination is mandatory");
            return new SellableProductsRequestData(this);
        }

        public Builder contextId(String str) {
            this.contextId = str;
            return this;
        }

        public Builder destination(String str) {
            this.destination = str;
            return this;
        }

        public Builder ownerId(String str) {
            this.ownerId = str;
            return this;
        }

        public Builder sellableOnDate(Calendar calendar) {
            this.sellableOnDate = calendar;
            return this;
        }

        public Builder storeId(String str) {
            this.storeId = str;
            return this;
        }

        public Builder useEnv2(boolean z) {
            this.useEnv2 = z;
            return this;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getContextId() {
        return this.contextId;
    }

    public String getDestination() {
        return this.destination;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public Calendar getSellableOnDate() {
        return this.sellableOnDate;
    }

    public String getStoreId() {
        return this.storeId;
    }

    public boolean isUseEnv2() {
        return this.useEnv2;
    }

    private SellableProductsRequestData(Builder builder) {
        this.ownerId = builder.ownerId;
        this.storeId = builder.storeId;
        this.contextId = builder.contextId;
        this.destination = builder.destination;
        this.useEnv2 = builder.useEnv2;
        this.sellableOnDate = builder.sellableOnDate;
    }
}
