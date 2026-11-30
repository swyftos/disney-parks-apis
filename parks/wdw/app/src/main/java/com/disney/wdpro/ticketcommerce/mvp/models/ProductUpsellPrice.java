package com.disney.wdpro.ticketcommerce.mvp.models;

import android.os.Parcel;
import android.os.Parcelable;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes28.dex */
public class ProductUpsellPrice implements Parcelable {
    public static final Parcelable.Creator<ProductUpsellPrice> CREATOR = new Parcelable.Creator<ProductUpsellPrice>() { // from class: com.disney.wdpro.ticketcommerce.mvp.models.ProductUpsellPrice.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ProductUpsellPrice createFromParcel(Parcel parcel) {
            return new ProductUpsellPrice(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ProductUpsellPrice[] newArray(int i) {
            return new ProductUpsellPrice[i];
        }
    };
    private BigDecimal difference;
    private String differenceDescription;

    public ProductUpsellPrice(BigDecimal bigDecimal, String str) {
        this.difference = bigDecimal;
        this.differenceDescription = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BigDecimal getDifference() {
        return this.difference;
    }

    public String getDifferenceDescription() {
        return this.differenceDescription;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.difference.toString());
        parcel.writeString(this.differenceDescription);
    }

    protected ProductUpsellPrice(Parcel parcel) {
        this.difference = new BigDecimal(parcel.readString());
        this.differenceDescription = parcel.readString();
    }
}
