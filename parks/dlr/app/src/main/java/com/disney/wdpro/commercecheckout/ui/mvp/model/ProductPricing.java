package com.disney.wdpro.commercecheckout.ui.mvp.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.math.BigDecimal;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class ProductPricing implements Parcelable {
    public static final Parcelable.Creator<ProductPricing> CREATOR = new Parcelable.Creator<ProductPricing>() { // from class: com.disney.wdpro.commercecheckout.ui.mvp.model.ProductPricing.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ProductPricing createFromParcel(Parcel parcel) {
            return new ProductPricing(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ProductPricing[] newArray(int i) {
            return new ProductPricing[i];
        }
    };
    private String currency;
    private String downPayment;
    private String monthlyPayment;
    private BigDecimal pricePerDay;
    private Map<String, KSelectedParty> selectedPartyMap;
    private BigDecimal subtotal;
    private BigDecimal tax;
    private BigDecimal total;

    public static class Builder {
        private String currency;
        private String downPayment;
        private String monthlyPayment;
        private BigDecimal pricePerDay;
        private Map<String, KSelectedParty> selectedPartyMap;
        private BigDecimal subtotal;
        private BigDecimal tax;
        private BigDecimal total;

        public ProductPricing build() {
            return new ProductPricing(this);
        }

        public Builder setCurrency(String str) {
            this.currency = str;
            return this;
        }

        public Builder setDownPayment(String str) {
            this.downPayment = str;
            return this;
        }

        public Builder setMonthlyPayment(String str) {
            this.monthlyPayment = str;
            return this;
        }

        public Builder setPricePerDay(BigDecimal bigDecimal) {
            this.pricePerDay = bigDecimal;
            return this;
        }

        public Builder setSelectedPartyMap(Map<String, KSelectedParty> map) {
            this.selectedPartyMap = map;
            return this;
        }

        public Builder setSubtotal(BigDecimal bigDecimal) {
            this.subtotal = bigDecimal;
            return this;
        }

        public Builder setTax(BigDecimal bigDecimal) {
            this.tax = bigDecimal;
            return this;
        }

        public Builder setTotal(BigDecimal bigDecimal) {
            this.total = bigDecimal;
            return this;
        }
    }

    public ProductPricing(Builder builder) {
        this.currency = builder.currency;
        this.tax = builder.tax;
        this.total = builder.total;
        this.subtotal = builder.subtotal;
        this.pricePerDay = builder.pricePerDay;
        this.selectedPartyMap = builder.selectedPartyMap;
        this.downPayment = builder.downPayment;
        this.monthlyPayment = builder.monthlyPayment;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCurrency() {
        return this.currency;
    }

    public BigDecimal getPricePerDay() {
        return this.pricePerDay;
    }

    public Map<String, KSelectedParty> getSelectedPartyMap() {
        return this.selectedPartyMap;
    }

    public BigDecimal getSubtotal() {
        return this.subtotal;
    }

    public BigDecimal getTax() {
        return this.tax;
    }

    public BigDecimal getTotal() {
        return this.total;
    }

    public void setCurrency(String str) {
        this.currency = str;
    }

    public void setDownPayment(String str) {
        this.downPayment = str;
    }

    public void setMonthlyPayment(String str) {
        this.monthlyPayment = str;
    }

    public void setPricePerDay(BigDecimal bigDecimal) {
        this.pricePerDay = bigDecimal;
    }

    public void setSelectedPartyMap(Map<String, KSelectedParty> map) {
        this.selectedPartyMap = map;
    }

    public void setSubtotal(BigDecimal bigDecimal) {
        this.subtotal = bigDecimal;
    }

    public void setTax(BigDecimal bigDecimal) {
        this.tax = bigDecimal;
    }

    public void setTotal(BigDecimal bigDecimal) {
        this.total = bigDecimal;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.currency);
        BigDecimal bigDecimal = this.tax;
        parcel.writeString(bigDecimal == null ? null : bigDecimal.toString());
        parcel.writeString(this.total.toString());
        BigDecimal bigDecimal2 = this.subtotal;
        parcel.writeString(bigDecimal2 == null ? null : bigDecimal2.toString());
        BigDecimal bigDecimal3 = this.pricePerDay;
        parcel.writeString(bigDecimal3 != null ? bigDecimal3.toString() : null);
        Map<String, KSelectedParty> map = this.selectedPartyMap;
        if (map != null) {
            parcel.writeValue(map);
        }
        parcel.writeString(this.downPayment);
        parcel.writeString(this.monthlyPayment);
    }

    protected ProductPricing(Parcel parcel) {
        this.currency = parcel.readString();
        this.tax = new BigDecimal(parcel.readString());
        this.total = new BigDecimal(parcel.readString());
        this.subtotal = new BigDecimal(parcel.readString());
        String string = parcel.readString();
        this.pricePerDay = string != null ? new BigDecimal(string) : null;
        this.selectedPartyMap = (Map) parcel.readValue(KSelectedParty.class.getClassLoader());
        this.downPayment = parcel.readString();
        this.monthlyPayment = parcel.readString();
    }
}
