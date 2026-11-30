package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.data.services.order.moo.model.promos.PromoDetails;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class OrderPaymentPromoDetails implements PromoDetails {
    private String description;
    private String disclaimer;
    private String id;
    private String name;
    private String promoCode;
    private String shortDescription;
    private String shortName;

    public static class Builder {
        private String description;
        private String disclaimer;
        private String id;
        private String name;
        private String promoCode;
        private String shortDescription;
        private String shortName;

        public OrderPaymentPromoDetails build() {
            return new OrderPaymentPromoDetails(this);
        }

        public Builder setDescription(String str) {
            this.description = str;
            return this;
        }

        public Builder setDisclaimer(String str) {
            this.disclaimer = str;
            return this;
        }

        public Builder setId(String str) {
            this.id = str;
            return this;
        }

        public Builder setName(String str) {
            this.name = str;
            return this;
        }

        public Builder setPromoCode(String str) {
            this.promoCode = str;
            return this;
        }

        public Builder setShortDescription(String str) {
            this.shortDescription = str;
            return this;
        }

        public Builder setShortName(String str) {
            this.shortName = str;
            return this;
        }
    }

    public OrderPaymentPromoDetails(Builder builder) {
        this.id = builder.id;
        this.promoCode = builder.promoCode;
        this.name = builder.name;
        this.description = builder.description;
        this.shortName = builder.shortName;
        this.shortDescription = builder.shortDescription;
        this.disclaimer = builder.disclaimer;
    }

    public String getDescription() {
        return this.description;
    }

    public String getDisclaimer() {
        return this.disclaimer;
    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getPromoCode() {
        return this.promoCode;
    }

    public String getShortDescription() {
        return this.shortDescription;
    }

    public String getShortName() {
        return this.shortName;
    }
}
