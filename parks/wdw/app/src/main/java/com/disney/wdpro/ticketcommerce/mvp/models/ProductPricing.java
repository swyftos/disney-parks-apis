package com.disney.wdpro.ticketcommerce.mvp.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ticketsandpasses.service.model.evas.PartySelectItem;
import java.math.BigDecimal;
import java.util.Map;

/* JADX INFO: loaded from: classes28.dex */
public class ProductPricing implements Parcelable {
    public static final Parcelable.Creator<ProductPricing> CREATOR = new Parcelable.Creator<ProductPricing>() { // from class: com.disney.wdpro.ticketcommerce.mvp.models.ProductPricing.1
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
    private Map<String, PartySelectItem> partySelectMap;
    private BigDecimal pricePerDay;
    private BigDecimal subtotal;
    private BigDecimal tax;
    private BigDecimal total;

    public static class Builder {
        private String currency;
        private Map<String, PartySelectItem> partySelectMap;
        private BigDecimal pricePerDay;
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

        public Builder setPartySelectMap(Map<String, PartySelectItem> map) {
            this.partySelectMap = map;
            return this;
        }

        public Builder setPricePerDay(BigDecimal bigDecimal) {
            this.pricePerDay = bigDecimal;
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
        this.partySelectMap = builder.partySelectMap;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCurrency() {
        return this.currency;
    }

    public Map<String, PartySelectItem> getPartySelectMap() {
        return this.partySelectMap;
    }

    public BigDecimal getPricePerDay() {
        return this.pricePerDay;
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

    public void setPartySelectMap(Map<String, PartySelectItem> map) {
        this.partySelectMap = map;
    }

    public void setPricePerDay(BigDecimal bigDecimal) {
        this.pricePerDay = bigDecimal;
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
        parcel.writeString(this.tax.toString());
        parcel.writeString(this.total.toString());
        parcel.writeString(this.subtotal.toString());
        BigDecimal bigDecimal = this.pricePerDay;
        parcel.writeString(bigDecimal != null ? bigDecimal.toString() : null);
        parcel.writeValue(this.partySelectMap);
    }

    protected ProductPricing(Parcel parcel) {
        this.currency = parcel.readString();
        this.tax = new BigDecimal(parcel.readString());
        this.total = new BigDecimal(parcel.readString());
        this.subtotal = new BigDecimal(parcel.readString());
        String string = parcel.readString();
        this.pricePerDay = string != null ? new BigDecimal(string) : null;
        this.partySelectMap = (Map) parcel.readValue(PartySelectItem.class.getClassLoader());
    }
}
