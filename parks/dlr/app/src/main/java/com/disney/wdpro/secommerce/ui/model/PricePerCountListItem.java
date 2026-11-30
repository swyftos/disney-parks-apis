package com.disney.wdpro.secommerce.ui.model;

import com.disney.wdpro.commons.adapter.g;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class PricePerCountListItem implements g {
    private String adultLabelString;
    private String allAgesLabelString;
    private String childLabelAccessibilityString;
    private String childLabelString;
    private List<PricePerCountItem> pricePerCountItemList;
    private String selectedTicketAgeGroupLabelAccessibilityString;
    private String selectedTicketAgeGroupLabelString;

    public static class Builder {
        private String adultLabelString;
        private String allAgesLabelString;
        private String childLabelAccessibilityString;
        private String childLabelString;
        private List<PricePerCountItem> pricePerCountItemList;
        private String selectedTicketAgeGroupLabelAccessibilityString;
        private String selectedTicketAgeGroupLabelString;

        public PricePerCountListItem build() {
            return new PricePerCountListItem(this);
        }

        public Builder setAdultLabelString(String str) {
            this.adultLabelString = str;
            return this;
        }

        public Builder setAllAgesLabelString(String str) {
            this.allAgesLabelString = str;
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

        public Builder setPricePerCountItemList(List<PricePerCountItem> list) {
            this.pricePerCountItemList = list;
            return this;
        }

        public Builder setSelectedTicketAgeGroupLabelAccessibilityString(String str) {
            this.selectedTicketAgeGroupLabelAccessibilityString = str;
            return this;
        }

        public Builder setSelectedTicketAgeGroupLabelString(String str) {
            this.selectedTicketAgeGroupLabelString = str;
            return this;
        }
    }

    public PricePerCountListItem(Builder builder) {
        this.pricePerCountItemList = builder.pricePerCountItemList;
        this.adultLabelString = builder.adultLabelString;
        this.childLabelString = builder.childLabelString;
        this.childLabelAccessibilityString = builder.childLabelAccessibilityString;
        this.allAgesLabelString = builder.allAgesLabelString;
        this.selectedTicketAgeGroupLabelString = builder.selectedTicketAgeGroupLabelString;
        this.selectedTicketAgeGroupLabelAccessibilityString = builder.selectedTicketAgeGroupLabelAccessibilityString;
    }

    public String getAdultLabelString() {
        return this.adultLabelString;
    }

    public String getAllAgesLabelString() {
        return this.allAgesLabelString;
    }

    public String getChildLabelAccessibilityString() {
        return this.childLabelAccessibilityString;
    }

    public String getChildLabelString() {
        return this.childLabelString;
    }

    public List<PricePerCountItem> getPricePerCountItemList() {
        return this.pricePerCountItemList;
    }

    public String getSelectedTicketAgeGroupLabelAccessibilityString() {
        return this.selectedTicketAgeGroupLabelAccessibilityString;
    }

    public String getSelectedTicketAgeGroupLabelString() {
        return this.selectedTicketAgeGroupLabelString;
    }

    public int getViewType() {
        return 10;
    }
}
