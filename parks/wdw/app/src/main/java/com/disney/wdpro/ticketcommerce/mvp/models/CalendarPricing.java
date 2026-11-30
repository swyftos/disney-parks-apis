package com.disney.wdpro.ticketcommerce.mvp.models;

import java.math.BigDecimal;

/* JADX INFO: loaded from: classes28.dex */
public final class CalendarPricing {
    private final AgeGroup ageGroup;
    private final String id;
    private final boolean isAvailable;
    private final boolean isEnabled;
    private final boolean isStopSale;
    private final BigDecimal pricePerDay;
    private final ProductPricing productPricing;
    private final String validityEndDate;
    private final String validityStartDate;

    public static class Builder {
        private AgeGroup ageGroup;
        private String id;
        private boolean isAvailable;
        private boolean isEnabled;
        private boolean isStopSale;
        private BigDecimal pricePerDay;
        private ProductPricing productPricing;
        private String validityEndDate;
        private String validityStartDate;

        public CalendarPricing build() {
            return new CalendarPricing(this);
        }

        public Builder setAgeGroup(AgeGroup ageGroup) {
            this.ageGroup = ageGroup;
            return this;
        }

        public Builder setAvailable(boolean z) {
            this.isAvailable = z;
            return this;
        }

        public Builder setEnabled(boolean z) {
            this.isEnabled = z;
            return this;
        }

        public Builder setId(String str) {
            this.id = str;
            return this;
        }

        public Builder setIsStopsSale(boolean z) {
            this.isStopSale = z;
            return this;
        }

        public Builder setPricePerDay(BigDecimal bigDecimal) {
            this.pricePerDay = bigDecimal;
            return this;
        }

        public Builder setProductPricing(ProductPricing productPricing) {
            this.productPricing = productPricing;
            return this;
        }

        public Builder setValidityEndDate(String str) {
            this.validityEndDate = str;
            return this;
        }

        public Builder setValidityStartDate(String str) {
            this.validityStartDate = str;
            return this;
        }
    }

    public AgeGroup getAgeGroup() {
        return this.ageGroup;
    }

    public String getId() {
        return this.id;
    }

    public BigDecimal getPricePerDay() {
        return this.pricePerDay;
    }

    public ProductPricing getProductPricing() {
        return this.productPricing;
    }

    public String getValidityEndDate() {
        return this.validityEndDate;
    }

    public String getValidityStartDate() {
        return this.validityStartDate;
    }

    public boolean isAvailable() {
        return this.isAvailable;
    }

    public boolean isEnabled() {
        return this.isEnabled;
    }

    public boolean isStopSale() {
        return this.isStopSale;
    }

    private CalendarPricing(Builder builder) {
        this.id = builder.id;
        this.ageGroup = builder.ageGroup;
        this.pricePerDay = builder.pricePerDay;
        this.productPricing = builder.productPricing;
        this.validityStartDate = builder.validityStartDate;
        this.validityEndDate = builder.validityEndDate;
        this.isStopSale = builder.isStopSale;
        this.isEnabled = builder.isEnabled;
        this.isAvailable = builder.isAvailable;
    }
}
