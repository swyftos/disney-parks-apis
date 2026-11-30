package com.disney.wdpro.ticketcommerce.mvp.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.commercecheckout.ui.mvp.model.GeneralDynamicDescription;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class SellableProduct implements Parcelable {
    public static final Parcelable.Creator<SellableProduct> CREATOR = new Parcelable.Creator<SellableProduct>() { // from class: com.disney.wdpro.ticketcommerce.mvp.models.SellableProduct.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SellableProduct createFromParcel(Parcel parcel) {
            return new SellableProduct(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SellableProduct[] newArray(int i) {
            return new SellableProduct[i];
        }
    };
    private final String affiliationKey;
    private final String affiliationName;
    private final String affiliationSubtitle;
    private BlockoutDate blockoutDate;
    private String calendarDescriptionMultiDay;
    private String calendarDescriptionSingleDay;
    private String calendarLink;
    private String calendarLinkText;
    private String calendarTitleMultiDay;
    private String calendarTitleSingleDay;
    private GeneralDynamicDescription generalDynamicDescription;
    private String imageUrl;
    private final String productBackDescription;
    private final List<ProductInformation> productInformationList;
    private final List<String> productInstanceFeatureIds;
    private final boolean productIsSpecialOffer;
    private final boolean productIsVariablePricing;
    private final ProductKey productKey;
    private final String productListBenefits;
    private final String productListDescription;
    private final String productTicketDaysText;
    private final List<String> productTypeFeatureIds;
    private final String productTypeId;
    private final String productTypeName;

    public static class Builder {
        private String affiliationKey;
        private String affiliationName;
        private String affiliationSubtitle;
        private BlockoutDate blockoutDate;
        private String calendarDescriptionMultiDay;
        private String calendarDescriptionSingleDay;
        private String calendarLink;
        private String calendarLinkText;
        private String calendarTitleMultiDay;
        private String calendarTitleSingleDay;
        private GeneralDynamicDescription generalDynamicDescription;
        private String imageUrl;
        private String productBackDescription;
        private List<ProductInformation> productInformationList;
        private List<String> productInstanceFeatureIds;
        private boolean productIsSpecialOffer;
        private boolean productIsVariablePricing;
        private ProductKey productKey;
        private String productListBenefits;
        private String productListDescription;
        private String productTicketDaysText;
        private List<String> productTypeFeatureIds;
        private String productTypeId;
        private String productTypeName;

        public SellableProduct build() {
            return new SellableProduct(this);
        }

        public Builder setAffiliationKey(String str) {
            this.affiliationKey = str;
            return this;
        }

        public Builder setAffiliationName(String str) {
            this.affiliationName = str;
            return this;
        }

        public Builder setAffiliationSubtitle(String str) {
            this.affiliationSubtitle = str;
            return this;
        }

        public Builder setBlockoutDate(BlockoutDate blockoutDate) {
            this.blockoutDate = blockoutDate;
            return this;
        }

        public Builder setCalendarDescriptionMultiDay(String str) {
            this.calendarDescriptionMultiDay = str;
            return this;
        }

        public Builder setCalendarDescriptionSingleDay(String str) {
            this.calendarDescriptionSingleDay = str;
            return this;
        }

        public Builder setCalendarLink(String str) {
            this.calendarLink = str;
            return this;
        }

        public Builder setCalendarLinkText(String str) {
            this.calendarLinkText = str;
            return this;
        }

        public Builder setCalendarTitleMultiDay(String str) {
            this.calendarTitleMultiDay = str;
            return this;
        }

        public Builder setCalendarTitleSingleDay(String str) {
            this.calendarTitleSingleDay = str;
            return this;
        }

        public Builder setGeneralDynamicDescription(GeneralDynamicDescription generalDynamicDescription) {
            this.generalDynamicDescription = generalDynamicDescription;
            return this;
        }

        public Builder setImageUrl(String str) {
            this.imageUrl = str;
            return this;
        }

        public Builder setIsSpecialOffer(boolean z) {
            this.productIsSpecialOffer = z;
            return this;
        }

        public Builder setIsVariablePricing(boolean z) {
            this.productIsVariablePricing = z;
            return this;
        }

        public Builder setProductBackDescription(String str) {
            this.productBackDescription = str;
            return this;
        }

        public Builder setProductInformationList(List<ProductInformation> list) {
            this.productInformationList = list;
            return this;
        }

        public Builder setProductInstanceFeatureIds(List<String> list) {
            this.productInstanceFeatureIds = list;
            return this;
        }

        public Builder setProductKey(ProductKey productKey) {
            this.productKey = productKey;
            return this;
        }

        public Builder setProductListBenefits(String str) {
            this.productListBenefits = str;
            return this;
        }

        public Builder setProductListDescription(String str) {
            this.productListDescription = str;
            return this;
        }

        public Builder setProductTicketDaysText(String str) {
            this.productTicketDaysText = str;
            return this;
        }

        public Builder setProductTypeFeatureIds(List<String> list) {
            this.productTypeFeatureIds = list;
            return this;
        }

        public Builder setProductTypeId(String str) {
            this.productTypeId = str;
            return this;
        }

        public Builder setProductTypeName(String str) {
            this.productTypeName = str;
            return this;
        }
    }

    public SellableProduct(Builder builder) {
        this.productTypeId = builder.productTypeId;
        this.productTicketDaysText = builder.productTicketDaysText;
        this.productIsVariablePricing = builder.productIsVariablePricing;
        this.productIsSpecialOffer = builder.productIsSpecialOffer;
        this.productTypeName = builder.productTypeName;
        this.productInformationList = builder.productInformationList;
        this.affiliationName = builder.affiliationName;
        this.affiliationSubtitle = builder.affiliationSubtitle;
        this.productListDescription = builder.productListDescription;
        this.productBackDescription = builder.productBackDescription;
        this.productListBenefits = builder.productListBenefits;
        this.affiliationKey = builder.affiliationKey;
        this.productKey = builder.productKey;
        this.productTypeFeatureIds = builder.productTypeFeatureIds;
        this.productInstanceFeatureIds = builder.productInstanceFeatureIds;
        this.blockoutDate = builder.blockoutDate;
        this.calendarTitleSingleDay = builder.calendarTitleSingleDay;
        this.calendarTitleMultiDay = builder.calendarTitleMultiDay;
        this.calendarDescriptionSingleDay = builder.calendarDescriptionSingleDay;
        this.calendarDescriptionMultiDay = builder.calendarDescriptionMultiDay;
        this.calendarLinkText = builder.calendarLinkText;
        this.calendarLink = builder.calendarLink;
        this.imageUrl = builder.imageUrl;
        this.generalDynamicDescription = builder.generalDynamicDescription;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAffiliationKey() {
        return this.affiliationKey;
    }

    public String getAffiliationName() {
        return this.affiliationName;
    }

    public String getAffiliationSubtitle() {
        return this.affiliationSubtitle;
    }

    public BlockoutDate getBlockoutDate() {
        return this.blockoutDate;
    }

    public String getCalendarDescriptionMultiDay() {
        return this.calendarDescriptionMultiDay;
    }

    public String getCalendarDescriptionSingleDay() {
        return this.calendarDescriptionSingleDay;
    }

    public String getCalendarLink() {
        return this.calendarLink;
    }

    public String getCalendarLinkText() {
        return this.calendarLinkText;
    }

    public String getCalendarTitleMultiDay() {
        return this.calendarTitleMultiDay;
    }

    public String getCalendarTitleSingleDay() {
        return this.calendarTitleSingleDay;
    }

    public GeneralDynamicDescription getGeneralDynamicDescription() {
        return this.generalDynamicDescription;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public String getProductBackDescription() {
        return this.productBackDescription;
    }

    public List<ProductInformation> getProductInformationList() {
        return this.productInformationList;
    }

    public List<String> getProductInstanceFeatureIds() {
        return this.productInstanceFeatureIds;
    }

    public boolean getProductIsSpecialOffer() {
        return this.productIsSpecialOffer;
    }

    public boolean getProductIsVariablePricing() {
        return this.productIsVariablePricing;
    }

    public ProductKey getProductKey() {
        return this.productKey;
    }

    public String getProductListDescription() {
        return this.productListDescription;
    }

    public String getProductTicketDaysText() {
        return this.productTicketDaysText;
    }

    public List<String> getProductTypeFeatureIds() {
        return this.productTypeFeatureIds;
    }

    public String getProductTypeId() {
        return this.productTypeId;
    }

    public String getProductTypeName() {
        return this.productTypeName;
    }

    public String getproductListBenefits() {
        return this.productListBenefits;
    }

    public void setGeneralDynamicDescription(GeneralDynamicDescription generalDynamicDescription) {
        this.generalDynamicDescription = generalDynamicDescription;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.productTypeId);
        parcel.writeString(this.productTicketDaysText);
        parcel.writeByte(this.productIsVariablePricing ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.productIsSpecialOffer ? (byte) 1 : (byte) 0);
        parcel.writeString(this.productTypeName);
        parcel.writeString(this.productListDescription);
        parcel.writeString(this.productBackDescription);
        parcel.writeString(this.productListBenefits);
        parcel.writeList(this.productInformationList);
        parcel.writeString(this.affiliationName);
        parcel.writeString(this.affiliationSubtitle);
        parcel.writeString(this.affiliationKey);
        parcel.writeParcelable(this.productKey, i);
        parcel.writeStringList(this.productTypeFeatureIds);
        parcel.writeStringList(this.productInstanceFeatureIds);
        parcel.writeParcelable(this.blockoutDate, i);
    }

    protected SellableProduct(Parcel parcel) {
        this.productTypeId = parcel.readString();
        this.productTicketDaysText = parcel.readString();
        this.productIsVariablePricing = parcel.readByte() != 0;
        this.productIsSpecialOffer = parcel.readByte() != 0;
        this.productTypeName = parcel.readString();
        this.productListDescription = parcel.readString();
        this.productBackDescription = parcel.readString();
        this.productListBenefits = parcel.readString();
        ArrayList arrayList = new ArrayList();
        this.productInformationList = arrayList;
        parcel.readList(arrayList, ProductInformation.class.getClassLoader());
        this.affiliationName = parcel.readString();
        this.affiliationSubtitle = parcel.readString();
        this.affiliationKey = parcel.readString();
        this.productKey = (ProductKey) parcel.readParcelable(ProductKey.class.getClassLoader());
        ArrayList arrayList2 = new ArrayList();
        this.productTypeFeatureIds = arrayList2;
        parcel.readStringList(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        this.productInstanceFeatureIds = arrayList3;
        parcel.readStringList(arrayList3);
        this.blockoutDate = (BlockoutDate) parcel.readParcelable(BlockoutDate.class.getClassLoader());
    }
}
