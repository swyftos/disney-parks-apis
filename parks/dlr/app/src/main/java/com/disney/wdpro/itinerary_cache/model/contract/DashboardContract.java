package com.disney.wdpro.itinerary_cache.model.contract;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.o0;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.itinerary_cache.couchbase.DScribeUtils;
import com.disney.wdpro.itinerary_cache.couchbase.DashboardCardCTA;
import com.disney.wdpro.itinerary_cache.couchbase.DashboardCardConfig;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansDashboardRepository;
import com.disney.wdpro.service.model.resort_dlr.DlrAccommodation;
import com.disney.wdpro.service.model.resort_dlr.DlrResortItem;
import com.google.common.base.y;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public class DashboardContract {
    private final boolean addCheckMark;
    private final String description;
    private final String descriptionAccessibility;
    private final String message;
    private final String messageAccessibility;
    private final String minAppVersion;
    private final String moduleAnalyticsAction;
    private final Map<String, String> moduleAnalyticsContext;
    private final String moduleDeepLink;
    private final Map<String, String> moduleImpressionAnalytics;
    private final String primaryCTAAccessibility;
    private final Map<String, String> primaryCTAAnalytics;
    private final String primaryCTAAnalyticsAction;
    private final String primaryCTADeepLink;
    private final String primaryCTATitle;
    private final String secondaryCTAAccessibility;
    private final Map<String, String> secondaryCTAAnalytics;
    private final String secondaryCTAAnalyticsAction;
    private final String secondaryCTADeepLink;
    private final String secondaryCTATitle;
    private final String title;
    private final String titleAccessibility;
    private final String titleImage;
    private final String titleImageType;

    public static class Builder {
        private boolean addCheckMark;
        private String description;
        private String descriptionAccessibility;
        private String message;
        private String messageAccessibility;
        private String minAppVersion;
        private String moduleAnalyticsAction;
        private Map<String, String> moduleAnalyticsContext;
        private String moduleDeepLink;
        private Map<String, String> moduleImpressionAnalytics;
        private String primaryCTAAccessibility;
        private Map<String, String> primaryCTAAnalytics;
        private String primaryCTAAnalyticsAction;
        private String primaryCTADeepLink;
        private String primaryCTATitle;
        private String secondaryCTAAccessibility;
        private Map<String, String> secondaryCTAAnalytics;
        private String secondaryCTAAnalyticsAction;
        private String secondaryCTADeepLink;
        private String secondaryCTATitle;
        private String title;
        private String titleAccessibility;
        private String titleImage;
        private String titleImageType;

        public Builder() {
        }

        public Builder addCheckMark(boolean z) {
            this.addCheckMark = z;
            return this;
        }

        public DashboardContract build() {
            return new DashboardContract(this);
        }

        public Builder description(String str) {
            this.description = str;
            return this;
        }

        public Builder descriptionAccessibility(String str) {
            this.descriptionAccessibility = str;
            return this;
        }

        public Builder message(String str) {
            this.message = str;
            return this;
        }

        public Builder messageAccessibility(String str) {
            this.messageAccessibility = str;
            return this;
        }

        public Builder minAppVersion(String str) {
            this.minAppVersion = str;
            return this;
        }

        public Builder moduleAnalyticsAction(String str) {
            this.moduleAnalyticsAction = str;
            return this;
        }

        public Builder moduleAnalyticsContext(Map<String, String> map) {
            this.moduleAnalyticsContext = map;
            return this;
        }

        public Builder moduleDeepLink(String str) {
            this.moduleDeepLink = str;
            return this;
        }

        public Builder moduleImpressionAnalytics(Map<String, String> map) {
            this.moduleImpressionAnalytics = map;
            return this;
        }

        public Builder primaryCTAAccessibility(String str) {
            this.primaryCTAAccessibility = str;
            return this;
        }

        public Builder primaryCTAAnalytics(Map<String, String> map) {
            this.primaryCTAAnalytics = map;
            return this;
        }

        public Builder primaryCTAAnalyticsAction(String str) {
            this.primaryCTAAnalyticsAction = str;
            return this;
        }

        public Builder primaryCTADeepLink(String str) {
            this.primaryCTADeepLink = str;
            return this;
        }

        public Builder primaryCTATitle(String str) {
            this.primaryCTATitle = str;
            return this;
        }

        public Builder secondaryCTAAccessibility(String str) {
            this.secondaryCTAAccessibility = str;
            return this;
        }

        public Builder secondaryCTAAnalytics(Map<String, String> map) {
            this.secondaryCTAAnalytics = map;
            return this;
        }

        public Builder secondaryCTAAnalyticsAction(String str) {
            this.secondaryCTAAnalyticsAction = str;
            return this;
        }

        public Builder secondaryCTADeepLink(String str) {
            this.secondaryCTADeepLink = str;
            return this;
        }

        public Builder secondaryCTATitle(String str) {
            this.secondaryCTATitle = str;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }

        public Builder titleAccessibility(String str) {
            this.titleAccessibility = str;
            return this;
        }

        public Builder titleImage(String str) {
            this.titleImage = str;
            return this;
        }

        public Builder titleImageType(String str) {
            this.titleImageType = str;
            return this;
        }

        public Builder(DlrResortItem dlrResortItem, MyPlansDashboardRepository myPlansDashboardRepository, x xVar, Context context) {
            String titleImageAnalyticsValue;
            DlrAccommodation dlrAccommodation;
            DashboardCardCTA dashboardResortCTA;
            if (myPlansDashboardRepository == null || dlrResortItem == null) {
                return;
            }
            String string = Integer.toString(xVar.f(x.v(), dlrResortItem.getStartDateTime()));
            String strH = xVar.h(dlrResortItem.getStartDateTime(), "MM/dd/yyyy");
            String reservationNumber = dlrResortItem.getReservationNumber();
            this.title = dlrResortItem.getName();
            this.titleAccessibility = dlrResortItem.getName();
            String descriptionForDashboardCard = DScribeUtils.getDescriptionForDashboardCard(xVar, dlrResortItem.getStartDateTime(), dlrResortItem.getEndDateTime());
            this.description = descriptionForDashboardCard;
            this.descriptionAccessibility = descriptionForDashboardCard;
            this.moduleDeepLink = o0.a(context, DScribeUtils.getReservationDetailsDeepLink(reservationNumber)).toString();
            this.moduleImpressionAnalytics = ItineraryCacheAnalyticsUtils.getModuleImpressionAnalytics(this.title, strH, reservationNumber);
            DashboardCardConfig resortCardConfigs = myPlansDashboardRepository.getResortCardConfig() != null ? myPlansDashboardRepository.getResortCardConfig() : DScribeUtils.getLocalDlrDashboardResortCardConfig(context);
            String primaryCTATitle = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
            if (resortCardConfigs != null) {
                titleImageAnalyticsValue = DScribeUtils.getTitleImageAnalyticsValue(resortCardConfigs.getImageTitle());
                this.titleImage = DScribeUtils.getTitleImageForResortCard(resortCardConfigs.getImageTitle());
                this.titleImageType = resortCardConfigs.getImageTitleType();
                this.minAppVersion = resortCardConfigs.getMinAppVersion();
                this.moduleAnalyticsAction = resortCardConfigs.getModuleCTAAnalytics();
                this.moduleAnalyticsContext = ItineraryCacheAnalyticsUtils.getDashBoardModuleAnalytics(this.title, titleImageAnalyticsValue, strH, string, ItineraryCacheAnalyticsUtils.EMPTY_FIELD);
                this.primaryCTAAnalyticsAction = resortCardConfigs.getPrimaryCTAAnalytics();
                this.secondaryCTAAnalyticsAction = resortCardConfigs.getSecondaryCTAAnalytics();
            } else {
                titleImageAnalyticsValue = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
            }
            List<DashboardCardCTA> resortCardCTAs = myPlansDashboardRepository.getResortCardCTAs() != null ? myPlansDashboardRepository.getResortCardCTAs() : DScribeUtils.getLocalDlrDashboardResortCardCTAs(context);
            if (dlrResortItem.getAccommodations() == null || dlrResortItem.getAccommodations().isEmpty() || resortCardCTAs == null || resortCardCTAs.isEmpty() || (dashboardResortCTA = DScribeUtils.getDashboardResortCTA(xVar, (dlrAccommodation = (DlrAccommodation) dlrResortItem.getAccommodations().get(0)), resortCardCTAs)) == null) {
                return;
            }
            primaryCTATitle = dashboardResortCTA.getPrimaryCTATitle() != null ? dashboardResortCTA.getPrimaryCTATitle() : primaryCTATitle;
            String primaryCTADeepLink = DScribeUtils.getPrimaryCTADeepLink(dashboardResortCTA.getPrimaryCTAAction(), reservationNumber, dlrAccommodation.getCode());
            primaryCTADeepLink = y.b(primaryCTADeepLink) ? primaryCTADeepLink : o0.a(context, primaryCTADeepLink).toString();
            Map<String, String> primaryCTAAnalytics = y.b(primaryCTADeepLink) ? null : ItineraryCacheAnalyticsUtils.getPrimaryCTAAnalytics(this.title, titleImageAnalyticsValue, strH, string, primaryCTATitle);
            this.message = dashboardResortCTA.getMessage();
            this.messageAccessibility = dashboardResortCTA.getMessage();
            this.addCheckMark = dashboardResortCTA.getDisplayMessageCheckmark();
            this.primaryCTATitle = primaryCTATitle;
            this.primaryCTAAccessibility = dashboardResortCTA.getPrimaryCTATitle();
            this.primaryCTADeepLink = primaryCTADeepLink;
            this.primaryCTAAnalytics = primaryCTAAnalytics;
            this.secondaryCTATitle = dashboardResortCTA.getSecondaryCTATitle();
            this.secondaryCTAAccessibility = dashboardResortCTA.getSecondaryCTATitle();
            this.secondaryCTADeepLink = o0.a(context, DScribeUtils.getReservationDetailsDeepLink(reservationNumber)).toString();
            this.secondaryCTAAnalytics = ItineraryCacheAnalyticsUtils.getSecondaryCTAAnalytics(this.title, titleImageAnalyticsValue, strH, string, this.secondaryCTATitle);
        }
    }

    public DashboardContract(Builder builder) {
        this.title = builder.title;
        this.titleAccessibility = builder.titleAccessibility;
        this.description = builder.description;
        this.descriptionAccessibility = builder.descriptionAccessibility;
        this.message = builder.message;
        this.messageAccessibility = builder.messageAccessibility;
        this.addCheckMark = builder.addCheckMark;
        this.titleImage = builder.titleImage;
        this.titleImageType = builder.titleImageType;
        this.primaryCTATitle = builder.primaryCTATitle;
        this.primaryCTAAccessibility = builder.primaryCTAAccessibility;
        this.primaryCTADeepLink = builder.primaryCTADeepLink;
        this.primaryCTAAnalyticsAction = builder.primaryCTAAnalyticsAction;
        this.primaryCTAAnalytics = builder.primaryCTAAnalytics;
        this.secondaryCTATitle = builder.secondaryCTATitle;
        this.secondaryCTAAccessibility = builder.secondaryCTAAccessibility;
        this.secondaryCTADeepLink = builder.secondaryCTADeepLink;
        this.secondaryCTAAnalyticsAction = builder.secondaryCTAAnalyticsAction;
        this.secondaryCTAAnalytics = builder.secondaryCTAAnalytics;
        this.moduleDeepLink = builder.moduleDeepLink;
        this.moduleAnalyticsAction = builder.moduleAnalyticsAction;
        this.moduleAnalyticsContext = builder.moduleAnalyticsContext;
        this.moduleImpressionAnalytics = builder.moduleImpressionAnalytics;
        this.minAppVersion = builder.minAppVersion;
    }

    public String getDescription() {
        return this.description;
    }

    public String getDescriptionAccessibility() {
        return this.descriptionAccessibility;
    }

    public String getMessage() {
        return this.message;
    }

    public String getMessageAccessibility() {
        return this.messageAccessibility;
    }

    public String getMinAppVersion() {
        return this.minAppVersion;
    }

    public String getModuleAnalyticsAction() {
        return this.moduleAnalyticsAction;
    }

    public Map<String, String> getModuleAnalyticsContext() {
        return this.moduleAnalyticsContext;
    }

    public String getModuleDeepLink() {
        return this.moduleDeepLink;
    }

    public Map<String, String> getModuleImpressionAnalytics() {
        return this.moduleImpressionAnalytics;
    }

    public String getPrimaryCTAAccessibility() {
        return this.primaryCTAAccessibility;
    }

    public Map<String, String> getPrimaryCTAAnalytics() {
        return this.primaryCTAAnalytics;
    }

    public String getPrimaryCTAAnalyticsAction() {
        return this.primaryCTAAnalyticsAction;
    }

    public String getPrimaryCTADeepLink() {
        return this.primaryCTADeepLink;
    }

    public String getPrimaryCTATitle() {
        return this.primaryCTATitle;
    }

    public String getSecondaryCTAAccessibility() {
        return this.secondaryCTAAccessibility;
    }

    public Map<String, String> getSecondaryCTAAnalytics() {
        return this.secondaryCTAAnalytics;
    }

    public String getSecondaryCTAAnalyticsAction() {
        return this.secondaryCTAAnalyticsAction;
    }

    public String getSecondaryCTADeepLink() {
        return this.secondaryCTADeepLink;
    }

    public String getSecondaryCTATitle() {
        return this.secondaryCTATitle;
    }

    public String getTitle() {
        return this.title;
    }

    public String getTitleAccessibility() {
        return this.titleAccessibility;
    }

    public String getTitleImage() {
        return this.titleImage;
    }

    public String getTitleImageType() {
        return this.titleImageType;
    }

    public boolean isCheckMarkAdded() {
        return this.addCheckMark;
    }
}
