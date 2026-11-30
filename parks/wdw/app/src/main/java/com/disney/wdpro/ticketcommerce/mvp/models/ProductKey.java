package com.disney.wdpro.ticketcommerce.mvp.models;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes28.dex */
public class ProductKey implements Parcelable {
    public static final Parcelable.Creator<ProductKey> CREATOR = new Parcelable.Creator<ProductKey>() { // from class: com.disney.wdpro.ticketcommerce.mvp.models.ProductKey.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ProductKey createFromParcel(Parcel parcel) {
            return new ProductKey(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ProductKey[] newArray(int i) {
            return new ProductKey[i];
        }
    };
    private final String addOn;
    private final String discountGroup;
    private final String productType;

    public static class Builder {
        private String addOn;
        private String discountGroup;
        private String productType;

        public ProductKey build() {
            return new ProductKey(this);
        }

        public Builder setAddOn(String str) {
            this.addOn = str;
            return this;
        }

        public Builder setDiscountGroup(String str) {
            this.discountGroup = str;
            return this;
        }

        public Builder setProductType(String str) {
            this.productType = str;
            return this;
        }
    }

    public ProductKey(Builder builder) {
        this.addOn = builder.addOn;
        this.discountGroup = builder.discountGroup;
        this.productType = builder.productType;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAddOn() {
        return this.addOn;
    }

    public String getDiscountGroup() {
        return this.discountGroup;
    }

    public String getProductType() {
        return this.productType;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.addOn);
        parcel.writeString(this.discountGroup);
        parcel.writeString(this.productType);
    }

    protected ProductKey(Parcel parcel) {
        this.addOn = parcel.readString();
        this.discountGroup = parcel.readString();
        this.productType = parcel.readString();
    }
}
