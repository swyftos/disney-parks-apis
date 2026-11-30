package com.disney.wdpro.ticketcommerce.ui.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductInfoHelper;
import com.disney.wdpro.ticketcommerce.mvp.models.SellableProduct;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class ConfigureTicketSelection implements Parcelable {
    public static final Parcelable.Creator<ConfigureTicketSelection> CREATOR = new Parcelable.Creator<ConfigureTicketSelection>() { // from class: com.disney.wdpro.ticketcommerce.ui.model.ConfigureTicketSelection.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConfigureTicketSelection createFromParcel(Parcel parcel) {
            return new ConfigureTicketSelection(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConfigureTicketSelection[] newArray(int i) {
            return new ConfigureTicketSelection[i];
        }
    };
    private int numberOfDays;
    private List<PartyMixItem> partyMixItemList;
    private BigDecimal price;
    private ProductInfoHelper productInfoHelper;
    private SellableProduct sellableProduct;
    private boolean specialOffer;
    private BigDecimal tax;
    private Date validFrom;
    private Date validTo;

    public static class Builder {
        private int numberOfDays;
        private List<PartyMixItem> partyMixItemList;
        private BigDecimal price;
        private ProductInfoHelper productInfoHelper;
        private SellableProduct sellableProduct;
        private boolean specialOffer;
        private BigDecimal tax;
        private Date validFrom;
        private Date validTo;

        public ConfigureTicketSelection build() {
            return new ConfigureTicketSelection(this);
        }

        public Builder setNumberOfDays(int i) {
            this.numberOfDays = i;
            return this;
        }

        public Builder setPartyMixItemList(List<PartyMixItem> list) {
            this.partyMixItemList = list;
            return this;
        }

        public Builder setPrice(BigDecimal bigDecimal) {
            this.price = bigDecimal;
            return this;
        }

        public Builder setProductInfoHelper(ProductInfoHelper productInfoHelper) {
            this.productInfoHelper = productInfoHelper;
            return this;
        }

        public Builder setSellableProduct(SellableProduct sellableProduct) {
            this.sellableProduct = sellableProduct;
            return this;
        }

        public Builder setSpecialOffer() {
            this.specialOffer = true;
            return this;
        }

        public Builder setTax(BigDecimal bigDecimal) {
            this.tax = bigDecimal;
            return this;
        }

        public Builder setValidFrom(Date date) {
            this.validFrom = (Date) date.clone();
            return this;
        }

        public Builder setValidTo(Date date) {
            this.validTo = (Date) date.clone();
            return this;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getNumberOfDays() {
        return this.numberOfDays;
    }

    public List<PartyMixItem> getPartyMixItemList() {
        return this.partyMixItemList;
    }

    public BigDecimal getPrice() {
        return this.price;
    }

    public ProductInfoHelper getProductInfoHelper() {
        return this.productInfoHelper;
    }

    public SellableProduct getSellableProduct() {
        return this.sellableProduct;
    }

    public BigDecimal getTax() {
        return this.tax;
    }

    public Date getValidFrom() {
        Date date = this.validFrom;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    public Date getValidTo() {
        Date date = this.validTo;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    public boolean isSpecialOffer() {
        return this.specialOffer;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.numberOfDays);
        parcel.writeString(this.tax.toString());
        parcel.writeString(this.price.toString());
        int i2 = (this.validFrom == null || this.validTo == null) ? 0 : 1;
        parcel.writeByte((byte) i2);
        if (i2 != 0) {
            parcel.writeLong(this.validFrom.getTime());
            parcel.writeLong(this.validTo.getTime());
        }
        parcel.writeList(this.partyMixItemList);
        parcel.writeParcelable(this.sellableProduct, i);
        parcel.writeByte(this.specialOffer ? (byte) 1 : (byte) 0);
    }

    private ConfigureTicketSelection(Builder builder) {
        this.tax = builder.tax;
        this.price = builder.price;
        this.numberOfDays = builder.numberOfDays;
        this.partyMixItemList = builder.partyMixItemList;
        this.validFrom = builder.validFrom;
        this.validTo = builder.validTo;
        this.sellableProduct = builder.sellableProduct;
        this.specialOffer = builder.specialOffer;
        this.productInfoHelper = builder.productInfoHelper;
    }

    public ConfigureTicketSelection(Parcel parcel) {
        this.numberOfDays = parcel.readInt();
        this.tax = new BigDecimal(parcel.readString());
        this.price = new BigDecimal(parcel.readString());
        if (parcel.readByte() == 1) {
            this.validFrom = new Date(parcel.readLong());
            this.validTo = new Date(parcel.readLong());
        }
        ArrayList arrayList = new ArrayList();
        this.partyMixItemList = arrayList;
        parcel.readList(arrayList, PartyMixItem.class.getClassLoader());
        this.sellableProduct = (SellableProduct) parcel.readParcelable(SellableProduct.class.getClassLoader());
        this.specialOffer = parcel.readByte() != 0;
    }
}
