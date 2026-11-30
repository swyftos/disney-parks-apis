package com.disney.wdpro.ticketcommerce.mvp.models;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes28.dex */
public class PricingPerSku implements Parcelable {
    public static final Parcelable.Creator<PricingPerSku> CREATOR = new Parcelable.Creator<PricingPerSku>() { // from class: com.disney.wdpro.ticketcommerce.mvp.models.PricingPerSku.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PricingPerSku createFromParcel(Parcel parcel) {
            return new PricingPerSku(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PricingPerSku[] newArray(int i) {
            return new PricingPerSku[i];
        }
    };
    private String ageGroup;
    private ProductPricing pricing;
    private String sku;

    public static class Builder {
        private String ageGroup;
        private ProductPricing pricing;
        private String sku;

        public PricingPerSku build() {
            return new PricingPerSku(this);
        }

        public Builder setAgeGroup(String str) {
            this.ageGroup = str;
            return this;
        }

        public Builder setPricing(ProductPricing productPricing) {
            this.pricing = productPricing;
            return this;
        }

        public Builder setSku(String str) {
            this.sku = str;
            return this;
        }
    }

    public PricingPerSku(Builder builder) {
        this.sku = builder.sku;
        this.ageGroup = builder.ageGroup;
        this.pricing = builder.pricing;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAgeGroup() {
        return this.ageGroup;
    }

    public ProductPricing getPricing() {
        return this.pricing;
    }

    public String getSku() {
        return this.sku;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.sku);
        parcel.writeString(this.ageGroup);
        parcel.writeParcelable(this.pricing, i);
    }

    protected PricingPerSku(Parcel parcel) {
        this.sku = parcel.readString();
        this.ageGroup = parcel.readString();
        this.pricing = (ProductPricing) parcel.readParcelable(ProductPricing.class.getClassLoader());
    }
}
