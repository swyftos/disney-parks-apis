package com.disney.wdpro.ticketcommerce.ui.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroup;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductPricing;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes28.dex */
public class PartyMixItem implements g, Parcelable, Comparable<PartyMixItem> {
    public static final Parcelable.Creator<PartyMixItem> CREATOR = new Parcelable.Creator<PartyMixItem>() { // from class: com.disney.wdpro.ticketcommerce.ui.model.PartyMixItem.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PartyMixItem createFromParcel(Parcel parcel) {
            return new PartyMixItem(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PartyMixItem[] newArray(int i) {
            return new PartyMixItem[i];
        }
    };
    public static final int MAX_TICKET_NUMBER = 20;
    private final AgeGroup ageGroup;
    private String ageGroupText;
    private boolean isEnabled;
    private final int maxItemQuantity;
    private String productInstanceId;
    private ProductPricing productPricing;
    private String sku;
    private int startAge;
    private int value;
    private BigDecimal visualPrice;

    public PartyMixItem(AgeGroup ageGroup, String str, BigDecimal bigDecimal, ProductPricing productPricing, int i) {
        this(ageGroup, str, 20, bigDecimal, productPricing, i);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AgeGroup getAgeGroup() {
        return this.ageGroup;
    }

    public String getAgeGroupText() {
        return this.ageGroupText;
    }

    public int getMaxItemQuantity() {
        return this.maxItemQuantity;
    }

    public String getProductInstanceId() {
        return this.productInstanceId;
    }

    public ProductPricing getProductPricing() {
        return this.productPricing;
    }

    public String getSku() {
        return this.sku;
    }

    public int getStartAge() {
        return this.startAge;
    }

    public int getValue() {
        return this.value;
    }

    public int getViewType() {
        return 4;
    }

    public BigDecimal getVisualPrice() {
        return this.visualPrice;
    }

    public boolean isEnabled() {
        return this.isEnabled;
    }

    public void setAgeGroupText(String str) {
        this.ageGroupText = str;
    }

    public void setEnabled(boolean z) {
        this.isEnabled = z;
    }

    public void setProductInstanceId(String str) {
        this.productInstanceId = str;
    }

    public void setProductPricing(ProductPricing productPricing) {
        this.productPricing = productPricing;
    }

    public void setSku(String str) {
        this.sku = str;
    }

    public void setStartAge(int i) {
        this.startAge = i;
    }

    public void setValue(int i) {
        this.value = i;
    }

    public void setVisualPrice(BigDecimal bigDecimal) {
        this.visualPrice = bigDecimal;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.maxItemQuantity);
        parcel.writeString(this.ageGroup.name());
        parcel.writeString(this.ageGroupText);
        parcel.writeInt(this.value);
        parcel.writeByte(this.isEnabled ? (byte) 1 : (byte) 0);
        parcel.writeString(this.visualPrice.toString());
        parcel.writeParcelable(this.productPricing, i);
        parcel.writeInt(this.startAge);
        parcel.writeString(this.sku);
    }

    public PartyMixItem(AgeGroup ageGroup, String str, int i, BigDecimal bigDecimal, ProductPricing productPricing, int i2) {
        this.maxItemQuantity = i;
        this.ageGroup = ageGroup;
        this.ageGroupText = str;
        this.value = 0;
        this.isEnabled = true;
        this.visualPrice = bigDecimal;
        this.productPricing = productPricing;
        this.startAge = i2;
    }

    @Override // java.lang.Comparable
    public int compareTo(PartyMixItem partyMixItem) {
        return Integer.compare(partyMixItem.getStartAge(), getStartAge());
    }

    protected PartyMixItem(Parcel parcel) {
        this.maxItemQuantity = parcel.readInt();
        this.ageGroup = AgeGroup.fromString(parcel.readString());
        this.ageGroupText = parcel.readString();
        this.value = parcel.readInt();
        this.isEnabled = parcel.readByte() != 0;
        this.visualPrice = new BigDecimal(parcel.readString());
        this.productPricing = (ProductPricing) parcel.readParcelable(ProductPricing.class.getClassLoader());
        this.startAge = parcel.readInt();
        this.sku = parcel.readString();
    }
}
