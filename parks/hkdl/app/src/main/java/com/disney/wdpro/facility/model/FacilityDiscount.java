package com.disney.wdpro.facility.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@JsonDeserialize(builder = Builder.class)
public final class FacilityDiscount implements Serializable {
    private static final long serialVersionUID = -2085700410455398090L;
    private List<FacilityDiscountPercentage> discounts;
    private String title;

    public static final class Builder {
        private List<FacilityDiscountPercentage> discounts;
        private String title;

        public Builder() {
        }

        public FacilityDiscount build() {
            return new FacilityDiscount(this);
        }

        @JsonProperty("values")
        public Builder withDiscounts(List<FacilityDiscountPercentage> list) {
            this.discounts = list;
            return this;
        }

        @JsonProperty("subGroup")
        public Builder withTitle(String str) {
            this.title = str;
            return this;
        }

        public Builder(FacilityDiscount facilityDiscount) {
            this.title = facilityDiscount.title;
            this.discounts = facilityDiscount.discounts;
        }
    }

    public static final class FacilityDiscountPercentage implements Serializable {
        private static final long serialVersionUID = 1;
        private String description;
        private String percentage;

        private FacilityDiscountPercentage() {
        }

        public String getDiscountDescription() {
            return this.description;
        }

        public String getPercentage() {
            return this.percentage;
        }

        public FacilityDiscountPercentage(String str, String str2) {
            this.description = str;
            this.percentage = str2;
        }
    }

    public List<FacilityDiscountPercentage> getDiscounts() {
        return this.discounts;
    }

    public String getTitle() {
        return this.title;
    }

    private FacilityDiscount(Builder builder) {
        this.title = builder.title;
        this.discounts = builder.discounts;
    }
}
