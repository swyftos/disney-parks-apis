package com.disney.wdpro.ticketcommerce.mvp.models;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class DayInformation implements Parcelable {
    public static final Parcelable.Creator<DayInformation> CREATOR = new Parcelable.Creator<DayInformation>() { // from class: com.disney.wdpro.ticketcommerce.mvp.models.DayInformation.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DayInformation createFromParcel(Parcel parcel) {
            return new DayInformation(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DayInformation[] newArray(int i) {
            return new DayInformation[i];
        }
    };
    private final int dayNumber;
    private final List<String> featureIds;
    private final boolean isDefault;
    private final boolean isVariablePricing;
    private final List<String> lowestPriceMonths;
    private final ProductPricing nonVariableProductPricing;
    private final List<String> policyIds;
    private final String productInstanceId;
    private final String productName;
    private final ProductPricing productPricing;
    private final String sku;

    public static class Builder {
        private int dayNumber;
        private List<String> featureIds;
        private boolean isDefault;
        private boolean isVariablePricing;
        private List<String> lowestPriceMonths;
        private ProductPricing nonVariableProductPricing;
        private List<String> policyIds;
        private String productInstanceId;
        private String productName;
        private ProductPricing productPricing;
        private String sku;

        public DayInformation build() {
            return new DayInformation(this);
        }

        public Builder setDayNumber(int i) {
            this.dayNumber = i;
            return this;
        }

        public Builder setDefault(boolean z) {
            this.isDefault = z;
            return this;
        }

        public Builder setFeatureIds(List<String> list) {
            this.featureIds = list;
            return this;
        }

        public Builder setIsVariablePricing(boolean z) {
            this.isVariablePricing = z;
            return this;
        }

        public Builder setLowestPriceMonths(List<String> list) {
            this.lowestPriceMonths = list;
            return this;
        }

        public Builder setNonVariableProductPricing(ProductPricing productPricing) {
            this.nonVariableProductPricing = productPricing;
            return this;
        }

        public Builder setPolicyIds(List<String> list) {
            this.policyIds = list;
            return this;
        }

        public Builder setProductInstanceId(String str) {
            this.productInstanceId = str;
            return this;
        }

        public Builder setProductName(String str) {
            this.productName = str;
            return this;
        }

        public Builder setProductPricing(ProductPricing productPricing) {
            this.productPricing = productPricing;
            return this;
        }

        public Builder setSku(String str) {
            this.sku = str;
            return this;
        }
    }

    public DayInformation(Builder builder) {
        this.productInstanceId = builder.productInstanceId;
        this.productName = builder.productName;
        this.dayNumber = builder.dayNumber;
        this.productPricing = builder.productPricing;
        this.nonVariableProductPricing = builder.nonVariableProductPricing;
        this.isDefault = builder.isDefault;
        this.lowestPriceMonths = builder.lowestPriceMonths;
        this.policyIds = builder.policyIds;
        this.featureIds = builder.featureIds;
        this.isVariablePricing = builder.isVariablePricing;
        this.sku = builder.sku;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getDayNumber() {
        return this.dayNumber;
    }

    public List<String> getFeatureIds() {
        return this.featureIds;
    }

    public List<String> getLowestPriceMonths() {
        return this.lowestPriceMonths;
    }

    public ProductPricing getNonVariableProductPricing() {
        return this.nonVariableProductPricing;
    }

    public List<String> getPolicyIds() {
        return this.policyIds;
    }

    public String getProductInstanceId() {
        return this.productInstanceId;
    }

    public String getProductName() {
        return this.productName;
    }

    public ProductPricing getProductPricing() {
        return this.productPricing;
    }

    public String getSku() {
        return this.sku;
    }

    public boolean isDefault() {
        return this.isDefault;
    }

    public boolean isVariablePricing() {
        return this.isVariablePricing;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.productInstanceId);
        parcel.writeString(this.productName);
        parcel.writeInt(this.dayNumber);
        parcel.writeParcelable(this.productPricing, i);
        parcel.writeParcelable(this.nonVariableProductPricing, i);
        parcel.writeByte(this.isDefault ? (byte) 1 : (byte) 0);
        parcel.writeStringList(this.lowestPriceMonths);
        parcel.writeStringList(this.policyIds);
        parcel.writeStringList(this.featureIds);
        parcel.writeByte(this.isVariablePricing ? (byte) 1 : (byte) 0);
        parcel.writeString(this.sku);
    }

    protected DayInformation(Parcel parcel) {
        this.productInstanceId = parcel.readString();
        this.productName = parcel.readString();
        this.dayNumber = parcel.readInt();
        this.productPricing = (ProductPricing) parcel.readParcelable(ProductPricing.class.getClassLoader());
        this.nonVariableProductPricing = (ProductPricing) parcel.readParcelable(ProductPricing.class.getClassLoader());
        this.isDefault = parcel.readByte() != 0;
        ArrayList arrayList = new ArrayList();
        this.lowestPriceMonths = arrayList;
        parcel.readStringList(arrayList);
        ArrayList arrayList2 = new ArrayList();
        this.policyIds = arrayList2;
        parcel.readStringList(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        this.featureIds = arrayList3;
        parcel.readStringList(arrayList3);
        this.isVariablePricing = parcel.readByte() != 0;
        this.sku = parcel.readString();
    }
}
