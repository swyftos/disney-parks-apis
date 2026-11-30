package com.disney.wdpro.opp.dine.common;

import com.disney.wdpro.commons.x;
import com.google.common.base.s;
import com.google.common.base.y;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppConfiguration {
    private final String arrivalWindowTimeRange;
    private final int campaignNotificationIconRes;
    private final String dinePlanBalanceFaqUrl;
    private final long dismissBuyFlowTimeOut;
    private final boolean displayMerchandiseDinePlanDisclaimer;
    private final boolean displayPlantBasedDisclaimer;
    private final boolean displayProp65Disclaimer;
    private final String hybridMenuMinAppVersionOverride;
    private final boolean isGetDirectionsFeatureEnabled;
    private final boolean isTimeUpScreenFeatureEnabled;
    private final String locationCoordinatesOverride;
    private final String merchandiseTermsAndConditionsFile;
    private final String mobileOrderFacetId;
    private final int notificationIconRes;
    private final String notificationIntentProviderSettings;
    private final OppNavigationConfig oppNavigationConfig;
    private final boolean previewMenu;
    private final String promotionsAndDiscountsFaqUrl;
    private final List<String> restaurantListSectionsOrderIndexList;

    public static class Builder {
        private String arrivalWindowTimeRange;
        private int campaignNotificationIconRes;
        private String dinePlanBalanceFaqUrl;
        private boolean displayMerchandiseDinePlanDisclaimer;
        private boolean displayPlantBasedDisclaimer;
        private boolean displayProp65Disclaimer;
        private String hybridMenuMinAppVersionOverride;
        private boolean isGetDirectionsFeatureEnabled;
        private boolean isTimeUpScreenFeatureEnabled;
        private String locationCoordinatesOverride;
        private String merchandiseTermsAndConditionsFile;
        private String mobileOrderFacetId;
        private String notificationIntentProviderSettings;
        private OppNavigationConfig oppNavigationConfig;
        private boolean previewMenu;
        private String promotionsAndDiscountsFaqUrl;
        private List<String> restaurantListSectionsOrderIndexList;
        private long dismissBuyFlowTimeOut = x.N(30);
        private int notificationIconRes = 0;

        public OppConfiguration build() {
            s.t(this.oppNavigationConfig, "OppNavigationConfig is not set.");
            s.t(this.notificationIntentProviderSettings, "Value for 'notificationIntentProviderSettings' is not set.");
            s.z(!y.b(this.mobileOrderFacetId), "Value for 'mobileOrderFacetId' is not set.");
            s.z(this.notificationIconRes > 0, "Notification icon must be set");
            return new OppConfiguration(this);
        }

        public Builder setArrivalWindowTimeRange(String str) {
            this.arrivalWindowTimeRange = str;
            return this;
        }

        public Builder setCampaignNotificationIconRes(int i) {
            this.campaignNotificationIconRes = i;
            return this;
        }

        public Builder setDinePlanBalanceFaqUrl(String str) {
            this.dinePlanBalanceFaqUrl = str;
            return this;
        }

        public Builder setDismissBuyFlowTimeOut(long j) {
            this.dismissBuyFlowTimeOut = j;
            return this;
        }

        public Builder setDisplayMerchandiseDinePlanDisclaimer(boolean z) {
            this.displayMerchandiseDinePlanDisclaimer = z;
            return this;
        }

        public Builder setDisplayPlantBaseDisclaimer(boolean z) {
            this.displayPlantBasedDisclaimer = z;
            return this;
        }

        public Builder setDisplayProp65Disclaimer(boolean z) {
            this.displayProp65Disclaimer = z;
            return this;
        }

        public Builder setGetDirectionsFeature(boolean z) {
            this.isGetDirectionsFeatureEnabled = z;
            return this;
        }

        public Builder setHybridMenuMinAppVersionOverride(String str) {
            this.hybridMenuMinAppVersionOverride = str;
            return this;
        }

        public Builder setLocationCoordinatesOverride(String str) {
            this.locationCoordinatesOverride = str;
            return this;
        }

        public Builder setMerchandiseTermsAndConditionsFile(String str) {
            this.merchandiseTermsAndConditionsFile = str;
            return this;
        }

        public Builder setMobileOrderFacetId(String str) {
            this.mobileOrderFacetId = str;
            return this;
        }

        public Builder setNotificationIconRes(int i) {
            this.notificationIconRes = i;
            return this;
        }

        public Builder setNotificationIntentProviderSettings(String str) {
            this.notificationIntentProviderSettings = str;
            return this;
        }

        public Builder setOppNavigationConfig(OppNavigationConfig oppNavigationConfig) {
            this.oppNavigationConfig = oppNavigationConfig;
            return this;
        }

        public Builder setPreviewMenuSetting(boolean z) {
            this.previewMenu = z;
            return this;
        }

        public Builder setPromotionsAndDiscountsFaqUrl(String str) {
            this.promotionsAndDiscountsFaqUrl = str;
            return this;
        }

        public Builder setRestaurantListSectionsOrderIndexList(List<String> list) {
            this.restaurantListSectionsOrderIndexList = list;
            return this;
        }

        public Builder setTimeUpScreenFeatureEnabled(boolean z) {
            this.isTimeUpScreenFeatureEnabled = z;
            return this;
        }
    }

    public String getArrivalWindowTimeRange() {
        return this.arrivalWindowTimeRange;
    }

    public int getCampaignNotificationIconRes() {
        return this.campaignNotificationIconRes;
    }

    public String getDinePlanBalanceFaqUrl() {
        return this.dinePlanBalanceFaqUrl;
    }

    public long getDismissBuyFlowTimeOut() {
        return this.dismissBuyFlowTimeOut;
    }

    public String getHybridMenuMinAppVersionOverride() {
        return this.hybridMenuMinAppVersionOverride;
    }

    public String getLocationCoordinatesOverride() {
        return this.locationCoordinatesOverride;
    }

    public String getMerchandiseTermsAndConditionsFile() {
        return this.merchandiseTermsAndConditionsFile;
    }

    public String getMobileOrderFacetId() {
        return this.mobileOrderFacetId;
    }

    public int getNotificationIconRes() {
        return this.notificationIconRes;
    }

    public String getNotificationIntentProviderSettings() {
        return this.notificationIntentProviderSettings;
    }

    public OppNavigationConfig getOppNavigationConfig() {
        return this.oppNavigationConfig;
    }

    public String getPromotionsAndDiscountsFaqUrl() {
        return this.promotionsAndDiscountsFaqUrl;
    }

    public List<String> getRestaurantListSectionsOrderIndexList() {
        return this.restaurantListSectionsOrderIndexList;
    }

    public boolean getTimeUpScreenFeatureEnabled() {
        return this.isTimeUpScreenFeatureEnabled;
    }

    public boolean isGetDirectionsFeatureEnabled() {
        return this.isGetDirectionsFeatureEnabled;
    }

    public boolean isPreviewMenuEnabled() {
        return this.previewMenu;
    }

    public boolean shouldDisplayMerchandiseDinePlanDisclaimer() {
        return this.displayMerchandiseDinePlanDisclaimer;
    }

    public boolean shouldDisplayPlantBasedDisclaimer() {
        return this.displayPlantBasedDisclaimer;
    }

    public boolean shouldDisplayProp65Disclaimer() {
        return this.displayProp65Disclaimer;
    }

    private OppConfiguration(Builder builder) {
        this.oppNavigationConfig = builder.oppNavigationConfig;
        this.dinePlanBalanceFaqUrl = builder.dinePlanBalanceFaqUrl;
        this.promotionsAndDiscountsFaqUrl = builder.promotionsAndDiscountsFaqUrl;
        this.campaignNotificationIconRes = builder.campaignNotificationIconRes;
        this.notificationIntentProviderSettings = builder.notificationIntentProviderSettings;
        this.dismissBuyFlowTimeOut = builder.dismissBuyFlowTimeOut;
        this.mobileOrderFacetId = builder.mobileOrderFacetId;
        this.restaurantListSectionsOrderIndexList = builder.restaurantListSectionsOrderIndexList;
        this.displayProp65Disclaimer = builder.displayProp65Disclaimer;
        this.displayPlantBasedDisclaimer = builder.displayPlantBasedDisclaimer;
        this.displayMerchandiseDinePlanDisclaimer = builder.displayMerchandiseDinePlanDisclaimer;
        this.previewMenu = builder.previewMenu;
        this.arrivalWindowTimeRange = builder.arrivalWindowTimeRange;
        this.notificationIconRes = builder.notificationIconRes;
        this.merchandiseTermsAndConditionsFile = builder.merchandiseTermsAndConditionsFile;
        this.locationCoordinatesOverride = builder.locationCoordinatesOverride;
        this.isGetDirectionsFeatureEnabled = builder.isGetDirectionsFeatureEnabled;
        this.hybridMenuMinAppVersionOverride = builder.hybridMenuMinAppVersionOverride;
        this.isTimeUpScreenFeatureEnabled = builder.isTimeUpScreenFeatureEnabled;
    }
}
