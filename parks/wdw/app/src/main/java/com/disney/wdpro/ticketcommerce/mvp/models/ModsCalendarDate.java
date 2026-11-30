package com.disney.wdpro.ticketcommerce.mvp.models;

import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class ModsCalendarDate {
    private final boolean fpAvailability;
    private final ProductPricing pricing;
    private final List<PricingPerSku> pricingPerSku;
    private final boolean stopSale;
    private final Date validityEndDate;
    private final Date validityStartDate;

    public static class Builder {
        private boolean fpAvailability;
        private ProductPricing pricing;
        private List<PricingPerSku> pricingPerSku;
        private boolean stopSale;
        private Date validityEndDate;
        private Date validityStartDate;

        public ModsCalendarDate build() {
            return new ModsCalendarDate(this);
        }

        public Builder setFpAvailability(boolean z) {
            this.fpAvailability = z;
            return this;
        }

        public Builder setPricing(ProductPricing productPricing) {
            this.pricing = productPricing;
            return this;
        }

        public Builder setPricingPerSku(List<PricingPerSku> list) {
            this.pricingPerSku = list;
            return this;
        }

        public Builder setStopSale(boolean z) {
            this.stopSale = z;
            return this;
        }

        public Builder setValidityEndDate(Date date) {
            this.validityEndDate = date != null ? new Date(date.getTime()) : null;
            return this;
        }

        public Builder setValidityStartDate(Date date) {
            this.validityStartDate = date != null ? new Date(date.getTime()) : null;
            return this;
        }
    }

    public ModsCalendarDate(Builder builder) {
        this.validityStartDate = builder.validityStartDate;
        this.validityEndDate = builder.validityEndDate;
        this.pricing = builder.pricing;
        this.fpAvailability = builder.fpAvailability;
        this.stopSale = builder.stopSale;
        this.pricingPerSku = builder.pricingPerSku;
    }

    public ProductPricing getPricing() {
        return this.pricing;
    }

    public List<PricingPerSku> getPricingPerSku() {
        return this.pricingPerSku;
    }

    public Date getValidityEndDate() {
        Date date = this.validityEndDate;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    public Date getValidityStartDate() {
        Date date = this.validityStartDate;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    public boolean isFpAvailability() {
        return this.fpAvailability;
    }

    public boolean isStopSale() {
        return this.stopSale;
    }
}
