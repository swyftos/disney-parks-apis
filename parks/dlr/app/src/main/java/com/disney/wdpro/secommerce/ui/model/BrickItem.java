package com.disney.wdpro.secommerce.ui.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.secommerce.mvp.models.AgeGroup;
import com.disney.wdpro.secommerce.mvp.models.EventDateInfo;
import com.disney.wdpro.ticketsandpasses.service.model.Name;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Description;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Policy;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.relatedproducts.Category;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class BrickItem implements g, Parcelable {
    public static final Parcelable.Creator<BrickItem> CREATOR = new Parcelable.Creator<BrickItem>() { // from class: com.disney.wdpro.secommerce.ui.model.BrickItem.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BrickItem createFromParcel(Parcel parcel) {
            return new BrickItem(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BrickItem[] newArray(int i) {
            return new BrickItem[i];
        }
    };
    private String adultLabelString;
    private boolean allAges;
    private String allAgesLabelString;
    private int calendarThreshold;
    private Category category;
    private String childLabelAccessibilityString;
    private String childLabelString;
    private boolean comingSoon;
    private String comingSoonLabelString;
    private Description description;
    private Description disclaimer;
    private String eventEndDate;
    private String eventID;
    private String eventImageAlt;
    private String eventImageURL;
    private String eventName;
    private String eventSellableEndDate;
    private String eventSellableStartDate;
    private String eventStartDate;
    private Description facilityID;
    private Description learnMore;
    private String learnMoreAccessibilityLabelString;
    private String learnMoreLabelString;
    private Description learnMoreLink;
    private Description listDescription;
    private Map<String, Map<AgeGroup, EventDateInfo>> lowestPriceCalendarMap;
    private Map<String, List<PricePerAgeGroup>> lowestPricesByAffiliationMap;
    private boolean marketable;
    private int maxNumberOfTickets;
    private Description mobileListDescription;
    private String notAvailableLabelString;
    private Description parkName;
    private List<Policy> policies;
    private Map<String, List<String>> policyIdsMap;
    private String pricesPlusTaxFromLabel;
    private Map<String, Map<String, Name>> productInstanceNamesByIdMap;
    private String selectDatesLabelString;
    private String selectDatesRangeLabelString;
    private boolean sellable;
    private boolean soldOut;
    private String soldOutLabelString;
    private String specialEventTitleString;
    private List<String> ticketAffiliations;
    private String ticketStatus;
    private int viewType = 1;

    public static class Builder {
        private String adultLabelString;
        private boolean allAges;
        private String allAgesLabelString;
        private int calendarThreshold;
        private Category category;
        private String childLabelAccessibilityString;
        private String childLabelString;
        private boolean comingSoon;
        private String comingSoonLabelString;
        private Description description;
        private Description disclaimer;
        private String eventEndDate;
        private String eventID;
        private String eventImage;
        private String eventImageAlt;
        private String eventName;
        private String eventSellableEndDate;
        private String eventSellableStartDate;
        private String eventStartDate;
        private Description facilityID;
        private Description learnMore;
        private String learnMoreAccessibilityLabelString;
        private String learnMoreLabelString;
        private Description learnMoreLink;
        private Description listDescription;
        private Map<String, Map<AgeGroup, EventDateInfo>> lowestPriceCalendarMap;
        private Map<String, List<PricePerAgeGroup>> lowestPricesByAffiliationMap;
        private boolean marketable;
        private int maxNumberOfTickets;
        private Description mobileListDescription;
        private String notAvailableLabelString;
        private Description parkName;
        private List<Policy> policies;
        private Map<String, List<String>> policyIdsMap;
        private String pricesPlusTaxFromLabel;
        private Map<String, Map<String, Name>> productInstanceNamesByIdMap;
        private String selectDatesLabelString;
        private String selectDatesRangeLabelString;
        private boolean sellable;
        private boolean soldOut;
        private String soldOutLabelString;
        private String specialEventTitleString;
        private List<String> ticketAffiliations;
        private String ticketStatus;

        public Builder(String str, String str2) {
            this.eventID = str;
            this.eventName = str2;
        }

        public BrickItem build() {
            return new BrickItem(this);
        }

        public Builder setAdultLabelString(String str) {
            this.adultLabelString = str;
            return this;
        }

        public Builder setAllAges(boolean z) {
            this.allAges = z;
            return this;
        }

        public Builder setAllAgesLabelString(String str) {
            this.allAgesLabelString = str;
            return this;
        }

        public Builder setCalendarThreshold(int i) {
            this.calendarThreshold = i;
            return this;
        }

        public Builder setCategory(Category category) {
            this.category = category;
            return this;
        }

        public Builder setChildLabelAccessibilityString(String str) {
            this.childLabelAccessibilityString = str;
            return this;
        }

        public Builder setChildLabelString(String str) {
            this.childLabelString = str;
            return this;
        }

        public Builder setComingSoon(boolean z) {
            this.comingSoon = z;
            return this;
        }

        public Builder setComingSoonLabelString(String str) {
            this.comingSoonLabelString = str;
            return this;
        }

        public Builder setDescription(Description description) {
            this.description = description;
            return this;
        }

        public Builder setDisclaimer(Description description) {
            this.disclaimer = description;
            return this;
        }

        public Builder setEventEndDate(String str) {
            this.eventEndDate = str;
            return this;
        }

        public Builder setEventImage(String str) {
            this.eventImage = str;
            return this;
        }

        public Builder setEventImageAlt(String str) {
            this.eventImageAlt = str;
            return this;
        }

        public Builder setEventSellableEndDate(String str) {
            this.eventSellableEndDate = str;
            return this;
        }

        public Builder setEventSellableStartDate(String str) {
            this.eventSellableStartDate = str;
            return this;
        }

        public Builder setEventStartDate(String str) {
            this.eventStartDate = str;
            return this;
        }

        public Builder setFacilityID(Description description) {
            this.facilityID = description;
            return this;
        }

        public void setLearnMore(Description description) {
            this.learnMore = description;
        }

        public Builder setLearnMoreAccessibilityLabelString(String str) {
            this.learnMoreAccessibilityLabelString = str;
            return this;
        }

        public Builder setLearnMoreLabelString(String str) {
            this.learnMoreLabelString = str;
            return this;
        }

        public void setLearnMoreLink(Description description) {
            this.learnMoreLink = description;
        }

        public Builder setListDescription(Description description) {
            this.listDescription = description;
            return this;
        }

        public Builder setLowestPriceCalendarMap(Map<String, Map<AgeGroup, EventDateInfo>> map) {
            this.lowestPriceCalendarMap = map;
            return this;
        }

        public Builder setLowestPricesByAffiliationMap(Map<String, List<PricePerAgeGroup>> map) {
            this.lowestPricesByAffiliationMap = map;
            return this;
        }

        public Builder setMarketable(boolean z) {
            this.marketable = z;
            return this;
        }

        public Builder setMaxNumberOfTickets(int i) {
            this.maxNumberOfTickets = i;
            return this;
        }

        public Builder setMobileListDescription(Description description) {
            this.mobileListDescription = description;
            return this;
        }

        public Builder setNotAvailableLabelString(String str) {
            this.notAvailableLabelString = str;
            return this;
        }

        public Builder setParkName(Description description) {
            this.parkName = description;
            return this;
        }

        public Builder setPolicies(List<Policy> list) {
            this.policies = list;
            return this;
        }

        public Builder setPolicyIdsMap(Map<String, List<String>> map) {
            this.policyIdsMap = map;
            return this;
        }

        public Builder setPricesPlusTaxFromLabel(String str) {
            this.pricesPlusTaxFromLabel = str;
            return this;
        }

        public Builder setProductInstanceNamesByIdMap(Map<String, Map<String, Name>> map) {
            this.productInstanceNamesByIdMap = map;
            return this;
        }

        public Builder setSelectDatesLabelString(String str) {
            this.selectDatesLabelString = str;
            return this;
        }

        public Builder setSelectDatesRangeLabelString(String str) {
            this.selectDatesRangeLabelString = str;
            return this;
        }

        public Builder setSellable(boolean z) {
            this.sellable = z;
            return this;
        }

        public Builder setSoldOut(boolean z) {
            this.soldOut = z;
            return this;
        }

        public Builder setSoldOutLabelString(String str) {
            this.soldOutLabelString = str;
            return this;
        }

        public Builder setSpecialEventTitleString(String str) {
            this.specialEventTitleString = str;
            return this;
        }

        public Builder setTicketAffiliations(List<String> list) {
            this.ticketAffiliations = list;
            return this;
        }

        public Builder setTicketStatus(String str) {
            this.ticketStatus = str;
            return this;
        }
    }

    public BrickItem() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAdultLabelString() {
        return this.adultLabelString;
    }

    public String getAllAgesLabelString() {
        return this.allAgesLabelString;
    }

    public int getCalendarThreshold() {
        return this.calendarThreshold;
    }

    public Category getCategory() {
        return this.category;
    }

    public String getChildLabelAccessibilityString() {
        return this.childLabelAccessibilityString;
    }

    public String getChildLabelString() {
        return this.childLabelString;
    }

    public String getComingSoonLabelString() {
        return this.comingSoonLabelString;
    }

    public Description getDescription() {
        return this.description;
    }

    public Description getDisclaimer() {
        return this.disclaimer;
    }

    public String getEventEndDate() {
        return this.eventEndDate;
    }

    public String getEventID() {
        return this.eventID;
    }

    public String getEventImageAlt() {
        return this.eventImageAlt;
    }

    public String getEventImageURL() {
        return this.eventImageURL;
    }

    public String getEventName() {
        return this.eventName;
    }

    public String getEventSellableEndDate() {
        return this.eventSellableEndDate;
    }

    public String getEventSellableStartDate() {
        return this.eventSellableStartDate;
    }

    public String getEventStartDate() {
        return this.eventStartDate;
    }

    public Description getFacilityID() {
        return this.facilityID;
    }

    public Description getLearnMore() {
        return this.learnMore;
    }

    public String getLearnMoreAccessibilityLabelString() {
        return this.learnMoreAccessibilityLabelString;
    }

    public String getLearnMoreLabelString() {
        return this.learnMoreLabelString;
    }

    public Description getLearnMoreLink() {
        return this.learnMoreLink;
    }

    public Description getListDescription() {
        return this.listDescription;
    }

    public Map<String, Map<AgeGroup, EventDateInfo>> getLowestPriceCalendarMap() {
        return this.lowestPriceCalendarMap;
    }

    public Map<String, List<PricePerAgeGroup>> getLowestPricesByAffiliationMap() {
        return this.lowestPricesByAffiliationMap;
    }

    public int getMaxNumberOfTickets() {
        return this.maxNumberOfTickets;
    }

    public Description getMobileListDescription() {
        return this.mobileListDescription;
    }

    public String getNotAvailableLabelString() {
        return this.notAvailableLabelString;
    }

    public Description getParkName() {
        return this.parkName;
    }

    public List<Policy> getPolicies() {
        return this.policies;
    }

    public Map<String, List<String>> getPolicyIdsMap() {
        return this.policyIdsMap;
    }

    public String getPricesPlusTaxFromLabel() {
        return this.pricesPlusTaxFromLabel;
    }

    public Map<String, Map<String, Name>> getProductInstanceNamesByIdMap() {
        return this.productInstanceNamesByIdMap;
    }

    public String getSelectDatesLabelString() {
        return this.selectDatesLabelString;
    }

    public String getSelectDatesRangeLabelString() {
        return this.selectDatesRangeLabelString;
    }

    public String getSoldOutLabelString() {
        return this.soldOutLabelString;
    }

    public String getSpecialEventTitleString() {
        return this.specialEventTitleString;
    }

    public List<String> getTicketAffiliations() {
        return this.ticketAffiliations;
    }

    public String getTicketStatus() {
        return this.ticketStatus;
    }

    public int getViewType() {
        return this.viewType;
    }

    public boolean isAllAges() {
        return this.allAges;
    }

    public boolean isComingSoon() {
        return this.comingSoon;
    }

    public boolean isMarketable() {
        return this.marketable;
    }

    public boolean isSellable() {
        return this.sellable;
    }

    public boolean isSoldOut() {
        return this.soldOut;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.eventID);
        parcel.writeString(this.eventName);
        parcel.writeString(this.eventStartDate);
        parcel.writeString(this.eventEndDate);
        parcel.writeString(this.eventSellableStartDate);
        parcel.writeString(this.eventSellableEndDate);
        parcel.writeByte(this.sellable ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.soldOut ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.comingSoon ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.marketable ? (byte) 1 : (byte) 0);
        parcel.writeString(this.ticketStatus);
        parcel.writeString(this.eventImageURL);
        parcel.writeString(this.eventImageAlt);
        parcel.writeSerializable(this.description);
        parcel.writeInt(this.calendarThreshold);
        parcel.writeInt(this.maxNumberOfTickets);
        parcel.writeSerializable(this.parkName);
        parcel.writeSerializable(this.disclaimer);
        parcel.writeSerializable(this.learnMore);
        parcel.writeSerializable(this.facilityID);
        parcel.writeSerializable(this.learnMoreLink);
        parcel.writeSerializable(this.listDescription);
        parcel.writeSerializable(this.mobileListDescription);
        parcel.writeList(this.policies);
        parcel.writeList(this.ticketAffiliations);
        parcel.writeByte(this.allAges ? (byte) 1 : (byte) 0);
        parcel.writeString(this.notAvailableLabelString);
        parcel.writeString(this.comingSoonLabelString);
        parcel.writeString(this.soldOutLabelString);
        parcel.writeString(this.selectDatesLabelString);
        parcel.writeString(this.selectDatesRangeLabelString);
        parcel.writeString(this.learnMoreLabelString);
        parcel.writeString(this.learnMoreAccessibilityLabelString);
        parcel.writeString(this.specialEventTitleString);
        parcel.writeString(this.adultLabelString);
        parcel.writeString(this.childLabelString);
        parcel.writeString(this.childLabelAccessibilityString);
        parcel.writeString(this.allAgesLabelString);
        parcel.writeString(this.pricesPlusTaxFromLabel);
    }

    public BrickItem(Builder builder) {
        this.eventID = builder.eventID;
        this.eventName = builder.eventName;
        this.eventStartDate = builder.eventStartDate;
        this.eventEndDate = builder.eventEndDate;
        this.eventSellableStartDate = builder.eventSellableStartDate;
        this.eventSellableEndDate = builder.eventSellableEndDate;
        this.sellable = builder.sellable;
        this.soldOut = builder.soldOut;
        this.comingSoon = builder.comingSoon;
        this.marketable = builder.marketable;
        this.ticketStatus = builder.ticketStatus;
        this.eventImageURL = builder.eventImage;
        this.eventImageAlt = builder.eventImageAlt;
        this.description = builder.description;
        this.calendarThreshold = builder.calendarThreshold;
        this.maxNumberOfTickets = builder.maxNumberOfTickets;
        this.parkName = builder.parkName;
        this.disclaimer = builder.disclaimer;
        this.learnMore = builder.learnMore;
        this.facilityID = builder.facilityID;
        this.learnMoreLink = builder.learnMoreLink;
        this.listDescription = builder.listDescription;
        this.mobileListDescription = builder.mobileListDescription;
        this.policies = builder.policies;
        this.ticketAffiliations = builder.ticketAffiliations;
        this.productInstanceNamesByIdMap = builder.productInstanceNamesByIdMap;
        this.lowestPricesByAffiliationMap = builder.lowestPricesByAffiliationMap;
        this.lowestPriceCalendarMap = builder.lowestPriceCalendarMap;
        this.policyIdsMap = builder.policyIdsMap;
        this.allAges = builder.allAges;
        this.category = builder.category;
        this.notAvailableLabelString = builder.notAvailableLabelString;
        this.comingSoonLabelString = builder.comingSoonLabelString;
        this.soldOutLabelString = builder.soldOutLabelString;
        this.selectDatesLabelString = builder.selectDatesLabelString;
        this.selectDatesRangeLabelString = builder.selectDatesRangeLabelString;
        this.learnMoreLabelString = builder.learnMoreLabelString;
        this.learnMoreAccessibilityLabelString = builder.learnMoreAccessibilityLabelString;
        this.specialEventTitleString = builder.specialEventTitleString;
        this.adultLabelString = builder.adultLabelString;
        this.childLabelString = builder.childLabelString;
        this.childLabelAccessibilityString = builder.childLabelAccessibilityString;
        this.allAgesLabelString = builder.allAgesLabelString;
        this.pricesPlusTaxFromLabel = builder.pricesPlusTaxFromLabel;
    }

    protected BrickItem(Parcel parcel) {
        this.eventID = parcel.readString();
        this.eventName = parcel.readString();
        this.eventStartDate = parcel.readString();
        this.eventEndDate = parcel.readString();
        this.eventSellableStartDate = parcel.readString();
        this.eventSellableEndDate = parcel.readString();
        this.sellable = parcel.readByte() != 0;
        this.soldOut = parcel.readByte() != 0;
        this.comingSoon = parcel.readByte() != 0;
        this.marketable = parcel.readByte() != 0;
        this.ticketStatus = parcel.readString();
        this.eventImageURL = parcel.readString();
        this.eventImageAlt = parcel.readString();
        this.description = parcel.readSerializable();
        this.calendarThreshold = parcel.readInt();
        this.maxNumberOfTickets = parcel.readInt();
        this.parkName = parcel.readSerializable();
        this.disclaimer = parcel.readSerializable();
        this.learnMore = parcel.readSerializable();
        this.facilityID = parcel.readSerializable();
        this.learnMoreLink = parcel.readSerializable();
        this.listDescription = parcel.readSerializable();
        this.mobileListDescription = parcel.readSerializable();
        this.policies = parcel.readArrayList(Thread.currentThread().getContextClassLoader());
        this.ticketAffiliations = parcel.readArrayList(Thread.currentThread().getContextClassLoader());
        this.allAges = parcel.readByte() != 0;
        this.notAvailableLabelString = parcel.readString();
        this.comingSoonLabelString = parcel.readString();
        this.soldOutLabelString = parcel.readString();
        this.selectDatesLabelString = parcel.readString();
        this.selectDatesRangeLabelString = parcel.readString();
        this.learnMoreLabelString = parcel.readString();
        this.learnMoreAccessibilityLabelString = parcel.readString();
        this.specialEventTitleString = parcel.readString();
        this.adultLabelString = parcel.readString();
        this.childLabelString = parcel.readString();
        this.childLabelAccessibilityString = parcel.readString();
        this.allAgesLabelString = parcel.readString();
        this.pricesPlusTaxFromLabel = parcel.readString();
    }
}
