package com.disney.wdpro.my_plans_ui;

import android.content.Intent;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.deeplink.c;
import com.disney.wdpro.my_plans_ui.manager.MyPlansManager;
import com.disney.wdpro.my_plans_ui.model.transformer.ItineraryItemTransformer;
import com.disney.wdpro.my_plans_ui.viewholder.MyPlansMockData;
import com.disney.wdpro.service.business.DestinationCode;
import com.google.common.base.s;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class MyPlansConfiguration {
    public static final String DLR_RESERVATION_CANCEL_NUMBER = "(714) 781-3463";
    public static final String EEC_BOOK_URL = "mdx://enchanting-extras/list";
    public static final String MY_PLANS_ADAPTERS = "my_plans_adapters";
    public static final String WDW_RESERVATION_CANCEL_NUMBER = "(407) 939-7895";
    private String cancelActivityReservationPhone;
    private DestinationCode destinationCode;
    private NavigationEntry linkToAccountNavigationEntry;
    private MyPlansMockData mockData;
    private MyPlansManager myPlansManager;
    private c nonStdRedeemFlowDeepLink;
    private Intent orderFoodIntent;
    private NavigationEntry partyNotOnBoardedNavigationEntry;
    private NavigationEntry partyOnBoardedNavigationEntry;
    private Boolean resortOLCIEnabled;
    private Integer resortOLCIGate;
    private Map<Integer, com.disney.wdpro.commons.adapter.c> sectionAdapters;
    private c stdRedeemFlowDeepLink;
    private Map<Class, ItineraryItemTransformer> transformerMap;

    public static class Builder {
        private String cancelActivityReservationPhone;
        private DestinationCode destinationCode;
        private NavigationEntry linkToAccountNavigationEntry;
        private MyPlansMockData mockData;
        private MyPlansManager myPlansManager;
        private c nonStdRedeemFlowDeepLink;
        private Intent orderFoodIntent;
        private NavigationEntry partyNotOnBoardedNavigationEntry;
        private NavigationEntry partyOnBoardedNavigationEntry;
        private Boolean resortOLCIEnabled;
        private Integer resortOLCIGate;
        private Map<Integer, com.disney.wdpro.commons.adapter.c> sectionAdapters;
        private c stdRedeemFlowDeepLink;
        private Map<Class, ItineraryItemTransformer> transformerMap;

        public MyPlansConfiguration build() {
            s.t(this.destinationCode, "Destination Code can not be null");
            s.t(this.myPlansManager, "MyPlansManager can not be null");
            s.t(this.cancelActivityReservationPhone, "cancelActivityReservationPhone can not be null");
            DestinationCode destinationCode = this.destinationCode;
            DestinationCode destinationCode2 = DestinationCode.DLR;
            if (!destinationCode.equals(destinationCode2)) {
                s.t(this.linkToAccountNavigationEntry, "NavigationEntry for Link to Account can not be null.");
                s.t(this.sectionAdapters, "SectionAdapters can not be null");
                s.t(this.transformerMap, "TransformerMap can not be null");
                s.t(this.partyOnBoardedNavigationEntry, "NavigationEntry for Party OnBoarded can not be null.");
                s.t(this.partyNotOnBoardedNavigationEntry, "NavigationEntry for Party Not OnBoarded can not be null.");
            } else if (this.destinationCode.equals(destinationCode2)) {
                s.t(this.stdRedeemFlowDeepLink, "DeepLink for Standard Redeem flow can not be null.");
                s.t(this.nonStdRedeemFlowDeepLink, "DeepLink for Non Standard Redeem flow can not be null.");
            }
            return new MyPlansConfiguration(this);
        }

        public Builder withCancelActivityReservationPhone(String str) {
            this.cancelActivityReservationPhone = str;
            return this;
        }

        public Builder withDestinationCode(DestinationCode destinationCode) {
            this.destinationCode = destinationCode;
            return this;
        }

        public Builder withLinkToAccountNavigationEntry(NavigationEntry navigationEntry) {
            this.linkToAccountNavigationEntry = navigationEntry;
            return this;
        }

        public Builder withMockData(MyPlansMockData myPlansMockData) {
            this.mockData = myPlansMockData;
            return this;
        }

        public Builder withMyPlansManager(MyPlansManager myPlansManager) {
            this.myPlansManager = myPlansManager;
            return this;
        }

        public Builder withNonStdRedeemFlowDeepLink(c cVar) {
            this.nonStdRedeemFlowDeepLink = cVar;
            return this;
        }

        public Builder withOrderFoodIntent(Intent intent) {
            this.orderFoodIntent = intent;
            return this;
        }

        public Builder withPartyNotOnBoardedNavigationEntry(NavigationEntry navigationEntry) {
            this.partyNotOnBoardedNavigationEntry = navigationEntry;
            return this;
        }

        public Builder withPartyOnBoardedNavigationEntry(NavigationEntry navigationEntry) {
            this.partyOnBoardedNavigationEntry = navigationEntry;
            return this;
        }

        public Builder withResortOLCIEnabled(Boolean bool) {
            this.resortOLCIEnabled = bool;
            return this;
        }

        public Builder withResortOLCIGate(Integer num) {
            this.resortOLCIGate = num;
            return this;
        }

        public Builder withSectionAdapters(Map<Integer, com.disney.wdpro.commons.adapter.c> map) {
            this.sectionAdapters = map;
            return this;
        }

        public Builder withStdRedeemFlowDeepLink(c cVar) {
            this.stdRedeemFlowDeepLink = cVar;
            return this;
        }

        public Builder withTransformerMap(Map<Class, ItineraryItemTransformer> map) {
            this.transformerMap = map;
            return this;
        }
    }

    public String getCancelActivityReservationPhone() {
        return this.cancelActivityReservationPhone;
    }

    public DestinationCode getDestinationCode() {
        return this.destinationCode;
    }

    public NavigationEntry getLinkToAccountNavigationEntry() {
        return this.linkToAccountNavigationEntry;
    }

    public MyPlansMockData getMockData() {
        return this.mockData;
    }

    public MyPlansManager getMyPlansManager() {
        return this.myPlansManager;
    }

    public c getNonStdRedeemFlowDeepLink() {
        return this.nonStdRedeemFlowDeepLink;
    }

    public Intent getOrderFoodIntent() {
        return this.orderFoodIntent;
    }

    public NavigationEntry getPartyNotOnBoardedNavigationEntry() {
        return this.partyNotOnBoardedNavigationEntry;
    }

    public NavigationEntry getPartyOnBoardedNavigationEntry() {
        return this.partyOnBoardedNavigationEntry;
    }

    public Boolean getResortOLCIEnabled() {
        return this.resortOLCIEnabled;
    }

    public Integer getResortOLCIGate() {
        return this.resortOLCIGate;
    }

    public Map<Integer, com.disney.wdpro.commons.adapter.c> getSectionAdapters() {
        return this.sectionAdapters;
    }

    public c getStdRedeemFlowDeepLink() {
        return this.stdRedeemFlowDeepLink;
    }

    public Map<Class, ItineraryItemTransformer> getTransformerMap() {
        return this.transformerMap;
    }

    private MyPlansConfiguration(Builder builder) {
        this.destinationCode = builder.destinationCode;
        this.myPlansManager = builder.myPlansManager;
        this.sectionAdapters = builder.sectionAdapters;
        this.resortOLCIGate = builder.resortOLCIGate;
        this.resortOLCIEnabled = builder.resortOLCIEnabled;
        this.transformerMap = builder.transformerMap;
        this.cancelActivityReservationPhone = builder.cancelActivityReservationPhone;
        this.linkToAccountNavigationEntry = builder.linkToAccountNavigationEntry;
        this.partyOnBoardedNavigationEntry = builder.partyOnBoardedNavigationEntry;
        this.partyNotOnBoardedNavigationEntry = builder.partyNotOnBoardedNavigationEntry;
        this.orderFoodIntent = builder.orderFoodIntent;
        this.stdRedeemFlowDeepLink = builder.stdRedeemFlowDeepLink;
        this.nonStdRedeemFlowDeepLink = builder.nonStdRedeemFlowDeepLink;
        this.mockData = builder.mockData;
    }

    public MyPlansConfiguration() {
    }
}
