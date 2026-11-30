package com.disney.wdpro.ticketcommerce.ui.model;

import com.disney.wdpro.ticketcommerce.mvp.models.ProductPricing;

/* JADX INFO: loaded from: classes28.dex */
public class PricePerGroup implements Comparable<PricePerGroup> {
    private final String ageGroup;
    private final String formattedPrice;
    private final boolean isAvailable;
    private final boolean isEnabled;
    private final boolean isProductOffered;
    private final boolean isStopSale;
    private final ProductPricing price;
    private final String priceDifference;
    private final String priceDifferenceDescription;
    private final int startAge;

    public static class Builder {
        private String ageGroup;
        private String formattedPrice;
        private boolean isAvailable;
        private boolean isEnabled;
        private boolean isProductOffered;
        private boolean isStopSale;
        private ProductPricing price;
        private String priceDifference;
        private String priceDifferenceDescription;
        private int startAge;

        public PricePerGroup build() {
            return new PricePerGroup(this);
        }

        public Builder setAgeGroup(String str) {
            this.ageGroup = str;
            return this;
        }

        public Builder setFormattedPrice(String str) {
            this.formattedPrice = str;
            return this;
        }

        public Builder setIsAvailable(boolean z) {
            this.isAvailable = z;
            return this;
        }

        public Builder setIsEnabled(boolean z) {
            this.isEnabled = z;
            return this;
        }

        public Builder setIsProductOffered(boolean z) {
            this.isProductOffered = z;
            return this;
        }

        public Builder setIsStopSale(boolean z) {
            this.isStopSale = z;
            return this;
        }

        public Builder setPrice(ProductPricing productPricing) {
            this.price = productPricing;
            return this;
        }

        public Builder setPriceDifference(String str) {
            this.priceDifference = str;
            return this;
        }

        public Builder setPriceDifferenceDescription(String str) {
            this.priceDifferenceDescription = str;
            return this;
        }

        public Builder setStartAge(int i) {
            this.startAge = i;
            return this;
        }
    }

    public PricePerGroup(Builder builder) {
        this.ageGroup = builder.ageGroup;
        this.price = builder.price;
        this.formattedPrice = builder.formattedPrice;
        this.startAge = builder.startAge;
        this.priceDifference = builder.priceDifference;
        this.priceDifferenceDescription = builder.priceDifferenceDescription;
        this.isProductOffered = builder.isProductOffered;
        this.isStopSale = builder.isStopSale;
        this.isAvailable = builder.isAvailable;
        this.isEnabled = builder.isEnabled;
    }

    public String getAgeGroup() {
        return this.ageGroup;
    }

    public String getFormattedPrice() {
        return this.formattedPrice;
    }

    public boolean getIsProductOffered() {
        return this.isProductOffered;
    }

    public boolean getIsStopSale() {
        return this.isStopSale;
    }

    public ProductPricing getPrice() {
        return this.price;
    }

    public String getPriceDifference() {
        return this.priceDifference;
    }

    public String getPriceDifferenceDescription() {
        return this.priceDifferenceDescription;
    }

    public int getStartAge() {
        return this.startAge;
    }

    public boolean isAvailable() {
        return this.isAvailable;
    }

    public boolean isEnabled() {
        return this.isEnabled;
    }

    @Override // java.lang.Comparable
    public int compareTo(PricePerGroup pricePerGroup) {
        return Integer.compare(pricePerGroup.getStartAge(), getStartAge());
    }
}
