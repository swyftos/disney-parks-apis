package com.disney.wdpro.ticketcommerce.mvp.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.TicketDay;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes28.dex */
public class ProductInformation implements Parcelable {
    public static final Parcelable.Creator<ProductInformation> CREATOR = new Parcelable.Creator<ProductInformation>() { // from class: com.disney.wdpro.ticketcommerce.mvp.models.ProductInformation.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ProductInformation createFromParcel(Parcel parcel) {
            return new ProductInformation(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ProductInformation[] newArray(int i) {
            return new ProductInformation[i];
        }
    };
    private AgeGroup ageGroup;
    private final List<DayInformation> dayInformationList;
    private final int startAge;
    private final ProductPricing startingPrice;
    private final Map<String, List<TicketDay>> ticketDays;
    private final ProductUpsellPrice upsellPrice;

    public static class Builder {
        private AgeGroup ageGroup = AgeGroup.UNDEFINED_AGE_GROUP;
        private List<DayInformation> dayInformationList;
        private int startAge;
        private ProductPricing startingPrice;
        private Map<String, List<TicketDay>> ticketDays;
        private ProductUpsellPrice upsellPrice;

        public ProductInformation build() {
            return new ProductInformation(this);
        }

        public Builder setAgeGroup(AgeGroup ageGroup) {
            this.ageGroup = ageGroup;
            return this;
        }

        public Builder setDayInformationList(List<DayInformation> list) {
            this.dayInformationList = list;
            return this;
        }

        public Builder setStartAge(int i) {
            this.startAge = i;
            return this;
        }

        public Builder setStartingPrice(ProductPricing productPricing) {
            this.startingPrice = productPricing;
            return this;
        }

        public Builder setTicketDays(Map<String, List<TicketDay>> map) {
            this.ticketDays = map;
            return this;
        }

        public Builder setUpsellPrice(ProductUpsellPrice productUpsellPrice) {
            this.upsellPrice = productUpsellPrice;
            return this;
        }
    }

    public ProductInformation(Builder builder) {
        this.startAge = builder.startAge;
        this.ageGroup = builder.ageGroup;
        this.startingPrice = builder.startingPrice;
        this.upsellPrice = builder.upsellPrice;
        this.dayInformationList = builder.dayInformationList;
        this.ticketDays = builder.ticketDays;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AgeGroup getAgeGroup() {
        return this.ageGroup;
    }

    public List<DayInformation> getDayInformationList() {
        return this.dayInformationList;
    }

    public int getStartAge() {
        return this.startAge;
    }

    public ProductPricing getStartingPrice() {
        return this.startingPrice;
    }

    public Map<String, List<TicketDay>> getTicketDays() {
        return this.ticketDays;
    }

    public ProductUpsellPrice getUpsellPrice() {
        return this.upsellPrice;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.startAge);
        parcel.writeString(this.ageGroup.name());
        parcel.writeParcelable(this.startingPrice, i);
        parcel.writeParcelable(this.upsellPrice, i);
        parcel.writeTypedList(this.dayInformationList);
        parcel.writeValue(this.ticketDays);
    }

    protected ProductInformation(Parcel parcel) {
        this.startAge = parcel.readInt();
        this.ageGroup = AgeGroup.fromString(parcel.readString());
        this.startingPrice = (ProductPricing) parcel.readParcelable(ProductPricing.class.getClassLoader());
        this.upsellPrice = (ProductUpsellPrice) parcel.readParcelable(ProductUpsellPrice.class.getClassLoader());
        this.dayInformationList = parcel.createTypedArrayList(DayInformation.CREATOR);
        this.ticketDays = (Map) parcel.readValue(TicketDay.class.getClassLoader());
    }
}
