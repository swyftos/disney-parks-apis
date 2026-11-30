package com.disney.wdpro.facility.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class ExperienceInfo implements Serializable {
    private static final long serialVersionUID = -6323298805109640850L;
    private Config config;
    private Ctas ctas;
    private Strings strings;
    private StylesConfig styles;

    public static class AboutThisAppConfig implements Serializable {

        @JsonProperty("maxAppVersionForHelpInfo")
        private String maxAppVersionForHelpInfo;

        public String getMaxAppVersionForHelpInfo() {
            return this.maxAppVersionForHelpInfo;
        }
    }

    public static class Async implements Serializable {
        private static final long serialVersionUID = -2444825833125820353L;

        @JsonProperty("AsyncMessagingEntryWindowDays")
        private String asyncMessagingEntryWindowDays;
        private String asyncMessagingResorts;
        private String minAppVersionForAsyncMessaging;

        @JsonProperty("minAppVersionForDynamicMessagingiOS")
        private String minAppVersionForDynamicMessagingIOS;

        @JsonProperty("minAppVersionForSalesforceMessaging")
        private String minAppVersionForSalesforceMessaging;

        public String getAsyncMessagingEntryWindowDays() {
            return this.asyncMessagingEntryWindowDays;
        }

        public String getAsyncMessagingResorts() {
            return this.asyncMessagingResorts;
        }

        public String getMinAppVersionForAsyncMessaging() {
            return this.minAppVersionForAsyncMessaging;
        }

        public String getMinAppVersionForDynamicMessagingIOS() {
            return this.minAppVersionForDynamicMessagingIOS;
        }

        public String getMinAppVersionForSalesforceMessaging() {
            return this.minAppVersionForSalesforceMessaging;
        }
    }

    public static class BrazeNotifications {
        private String shouldForceDisable;
        private String skipFlagCheck;

        public String getShouldForceDisable() {
            return this.shouldForceDisable;
        }

        public String getSkipFlagCheck() {
            return this.skipFlagCheck;
        }
    }

    public static class CTASection implements Serializable {
        private DynamicAnalytics analytics;
        private String deeplink;
        private String icon;
        private String id;
        private String minAppVersion;
        private String title;
        private String type;

        public DynamicAnalytics getAnalytics() {
            return this.analytics;
        }

        public String getDeeplink() {
            return this.deeplink;
        }

        public String getIcon() {
            return this.icon;
        }

        public String getId() {
            return this.id;
        }

        public String getMinAppVersion() {
            return this.minAppVersion;
        }

        public String getTitle() {
            return this.title;
        }

        public String getType() {
            return this.type;
        }
    }

    public static class CalendarConfig implements Serializable {
        private static final long serialVersionUID = 4896465905940294457L;
        private String myPlanDaysToShow;
        private String parkDaysToShow;

        public String getMyPlanDaysToShow() {
            return this.myPlanDaysToShow;
        }

        public String getParkDaysToShow() {
            return this.parkDaysToShow;
        }
    }

    public static class Config implements Serializable {
        private static final long serialVersionUID = 5291170032642619640L;
        private AboutThisAppConfig aboutThisAppConfig;
        private Async async;

        @JsonProperty("featureMenuBadgeConfig")
        private FeatureBadgeConfig badgeConfig;
        private CacheTTLSection cacheTtlInMinutes;
        private CalendarConfig calendar;
        private Map<String, String> couchbase;
        private FDS fds;
        private General general;

        @JsonProperty("geoFence")
        private Geofence geofence;
        private LoadingScreenModel.LoadingScreenConfig loadingScreen;

        @JsonProperty("minAppVersionForCBToMapAndroid")
        private String minAppVersionForCBToMapAndroid;
        private MobileOrderConfig mobileOrderConfig;
        private Map<String, String> phoneNumbers;
        private PushNotificationsServiceConfig pushNotifications;
        private TogglableFeatures togglableFeatures;
        private Map<String, String> validationRegex;
        private VideoPlayer videoPlayer;
        private Wayfinding wayFinding;

        public AboutThisAppConfig getAboutThisAppConfig() {
            return this.aboutThisAppConfig;
        }

        public Async getAsyncSection() {
            return this.async;
        }

        public FeatureBadgeConfig getBadgeConfig() {
            return this.badgeConfig;
        }

        public CacheTTLSection getCacheTtlInMinutes() {
            return this.cacheTtlInMinutes;
        }

        public CalendarConfig getCalendar() {
            return this.calendar;
        }

        public Map<String, String> getCouchbaseConfig() {
            return this.couchbase;
        }

        public FDS getFds() {
            return this.fds;
        }

        public General getGeneralSection() {
            return this.general;
        }

        public Geofence getGeofence() {
            return this.geofence;
        }

        public LoadingScreenModel.LoadingScreenConfig getLoadingScreen() {
            return this.loadingScreen;
        }

        public String getMinAppVersionForCBToMapAndroid() {
            return this.minAppVersionForCBToMapAndroid;
        }

        public MobileOrderConfig getMobileOrderConfig() {
            return this.mobileOrderConfig;
        }

        public Map<String, String> getPhoneNumbers() {
            return this.phoneNumbers;
        }

        public PushNotificationsServiceConfig getPushNotifications() {
            return this.pushNotifications;
        }

        public TogglableFeatures getTogglableFeatures() {
            return this.togglableFeatures;
        }

        public Map<String, String> getValidationRegex() {
            return this.validationRegex;
        }

        public VideoPlayer getVideoSection() {
            return this.videoPlayer;
        }

        public Wayfinding getWayFinding() {
            return this.wayFinding;
        }

        public void setBadgeConfig(FeatureBadgeConfig featureBadgeConfig) {
            this.badgeConfig = featureBadgeConfig;
        }
    }

    public static class Ctas implements Serializable {
        private static final long serialVersionUID = 5291170032642619647L;
        private DetailCTAs detail;
        private Map<String, DefaultConfig> makeReservation;

        @JsonProperty("parkHours")
        private ScheduleList scheduleList;

        public DetailCTAs getDetailSection() {
            return this.detail;
        }

        public Map<String, DefaultConfig> getMakeReservationConfig() {
            return this.makeReservation;
        }

        public ScheduleList getParkHoursSection() {
            return this.scheduleList;
        }
    }

    public static class DefaultConfig {
        private String analyticsActionName;
        private String deeplink;
        private String icon;
        private String minAppVersion;
        private String title;

        public String getAnalyticsActionName() {
            return this.analyticsActionName;
        }

        public String getDeeplink() {
            return this.deeplink;
        }

        public String getIcon() {
            return this.icon;
        }

        public String getMinAppVersion() {
            return this.minAppVersion;
        }

        public String getTitle() {
            return this.title;
        }
    }

    public static class DefaultLocation implements Serializable {
        private static final long serialVersionUID = -4379400514559609319L;
        private String latitude;
        private String longitude;

        public String getLatitude() {
            return this.latitude;
        }

        public String getLongitude() {
            return this.longitude;
        }
    }

    public static class DetailCTAs extends ScheduleList implements Serializable {
        private static final long serialVersionUID = 2291170032641619440L;
        private List<Schedule> carLocator;

        public List<Schedule> getCarLocatorCTAs() {
            return this.carLocator;
        }
    }

    public static class FDS implements Serializable {
        private String listAnalyticsCategory;
        private String listAnalyticsPageName;
        private String listAnalyticsSelectionActionName;

        public String getListAnalyticsCategory() {
            return this.listAnalyticsCategory;
        }

        public String getListAnalyticsPageName() {
            return this.listAnalyticsPageName;
        }

        public String getListAnalyticsSelectionActionName() {
            return this.listAnalyticsSelectionActionName;
        }
    }

    public static class General implements Serializable {
        private static final long serialVersionUID = -8387101918697958142L;
        private DefaultLocation defaultMapLocationCoordinates;
        private String distinctlyDisneyAnimationUrl;
        private int distinctlyDisneyMaxDuration;
        private String minAppVersionDiscoverySearchService;
        private String minAppVersionEnableAdobeEdge;
        private String minAppVersionForBlockSocket;
        private String minAppVersionForContentSquare;
        private String minAppVersionForDisneyLocationMonitor;
        private String minAppVersionForHybridAPBlockouts;
        private String minAppVersionForLinkToAcctTab;
        private String minAppVersionForNRNativeCrashReportAndroid;
        private String minAppVersionForNextBusSchedules;
        private String minAppVersionForOneTrust;
        private String minAppVersionForRemoteConfigFromCB;
        private String minVersionEnableInstallTutorial;

        public DefaultLocation getDefaultLocation() {
            return this.defaultMapLocationCoordinates;
        }

        public String getDistinctlyDisneyAnimationUrl() {
            return this.distinctlyDisneyAnimationUrl;
        }

        public int getDistinctlyDisneyMaxDuration() {
            return this.distinctlyDisneyMaxDuration;
        }

        public String getMinAppVersionDiscoverySearchService() {
            return this.minAppVersionDiscoverySearchService;
        }

        public String getMinAppVersionEnableAdobeEdge() {
            return this.minAppVersionEnableAdobeEdge;
        }

        public String getMinAppVersionForBlockSocket() {
            return this.minAppVersionForBlockSocket;
        }

        public String getMinAppVersionForContentSquare() {
            return this.minAppVersionForContentSquare;
        }

        public String getMinAppVersionForDisneyLocationMonitor() {
            return this.minAppVersionForDisneyLocationMonitor;
        }

        public String getMinAppVersionForHybridAPBlockouts() {
            return this.minAppVersionForHybridAPBlockouts;
        }

        public String getMinAppVersionForLinkToAcctTab() {
            return this.minAppVersionForLinkToAcctTab;
        }

        public String getMinAppVersionForNRNativeCrashReportAndroid() {
            return this.minAppVersionForNRNativeCrashReportAndroid;
        }

        public String getMinAppVersionForNextBusSchedules() {
            return this.minAppVersionForNextBusSchedules;
        }

        public String getMinAppVersionForOneTrust() {
            return this.minAppVersionForOneTrust;
        }

        public String getMinVersionEnableInstallTutorial() {
            return this.minVersionEnableInstallTutorial;
        }

        public String minAppVersionForRemoteConfigFromCB() {
            return this.minAppVersionForRemoteConfigFromCB;
        }
    }

    public static class Geofence implements Serializable {

        @JsonProperty("Hongkong")
        private String hongkong;

        @JsonProperty("MainlandChina")
        private String mainlandChina;

        public String getHongkong() {
            return this.hongkong;
        }

        public String getMainlandChina() {
            return this.mainlandChina;
        }
    }

    public static class LoadingScreenModel implements Serializable {

        public static class LoadingScreenConfig implements Serializable {
            private String contentColor;
            private String errorIcon;
            private String gradientColor1;
            private String gradientColor2;
            private Integer timeout;

            public String getContentColor() {
                return this.contentColor;
            }

            public String getErrorIcon() {
                return this.errorIcon;
            }

            public String getGradientColor1() {
                return this.gradientColor1;
            }

            public String getGradientColor2() {
                return this.gradientColor2;
            }

            public Integer getTimeout() {
                return this.timeout;
            }
        }

        public static class LoadingScreenStrings implements Serializable {
            private String errorText;
            private String loadingText;
            private String retryText;

            public String getErrorText() {
                return this.errorText;
            }

            public String getLoadingText() {
                return this.loadingText;
            }

            public String getRetryText() {
                return this.retryText;
            }
        }
    }

    public static class MobileOrderConfig implements Serializable {
        private String dashboardPollingInSec;
        private String hubWaitTimePollingInSec;
        private String minAppVersion;

        public String getMinAppVersion() {
            return this.minAppVersion;
        }

        public String getPollingDashboard() {
            return this.dashboardPollingInSec;
        }

        public String getPollingLuisa() {
            return this.hubWaitTimePollingInSec;
        }
    }

    public static class NotificationScreen implements Serializable {
        private String multipleNotification;
        private String singleNotification;

        public String getMultipleNotification() {
            return this.multipleNotification;
        }

        public String getSingleNotification() {
            return this.singleNotification;
        }
    }

    public static class PushNotificationsServiceConfig implements Serializable {
        private static final long serialVersionUID = 4896465905940294077L;
        private String listServiceId;
        private ConfigurableURL listServiceUrlGet;
        private ConfigurableURL listServiceUrlPost;
        private String publicList;

        public String getListServiceId() {
            return this.listServiceId;
        }

        public ConfigurableURL getListServiceUrlGet() {
            return this.listServiceUrlGet;
        }

        public ConfigurableURL getListServiceUrlPost() {
            return this.listServiceUrlPost;
        }

        public String getPublicList() {
            return this.publicList;
        }
    }

    public static class Schedule implements Serializable {
        private static final long serialVersionUID = 5291170032642619646L;
        private DynamicAnalytics analytics;
        private String deeplink;
        private String id;
        private String minAppVersion;
        private String type;

        public DynamicAnalytics getAnalytics() {
            return this.analytics;
        }

        public String getDeeplink() {
            return this.deeplink;
        }

        public String getId() {
            return this.id;
        }

        public String getMinAppVersion() {
            return this.minAppVersion;
        }

        public String getType() {
            return this.type;
        }
    }

    public static class ScheduleList implements Serializable {
        private static final long serialVersionUID = 5291170032642619440L;
        private List<CTASection> CTASection;
        private List<Schedule> schedules;

        public List<CTASection> getCTASection() {
            return this.CTASection;
        }

        public List<Schedule> getSchedules() {
            return this.schedules;
        }
    }

    public static class Strings implements Serializable {
        private static final long serialVersionUID = -7079209869033997811L;
        private Map<String, String> finder;
        private LoadingScreenModel.LoadingScreenStrings loadingScreen;
        private NotificationScreen notificationScreen;

        public static class KeyBuilder implements Serializable {
            private static final String BASE_PARTY = "baseParty";
            private static final String CAPACITY_WALK_UP = "capacityWalkUp";
            private static final String DETAIL = "detail";
            private static final String FINDER = "finder";
            private static final String LIST = "list";
            private static final String MIN_EST_WAIT = "minEstWait";
            private static final String ROOT = "com";
            private static final String SEPARATOR = ".";
            private static final String WALK_UP_CTA = "walkupcta";
            private static final long serialVersionUID = 6141997630216194140L;
            private String path = "";

            private String getFinder() {
                return getRoot().concat(SEPARATOR).concat(FINDER);
            }

            private String getFinderDetail() {
                return getFinder().concat(SEPARATOR).concat("detail");
            }

            private String getFinderList() {
                return getFinder().concat(SEPARATOR).concat(LIST);
            }

            private String getRoot() {
                return ROOT;
            }

            public String build() {
                return this.path;
            }

            public KeyBuilder getFinderDetailBaseParty() {
                this.path = getFinderDetail().concat(SEPARATOR).concat("baseParty");
                return this;
            }

            public KeyBuilder getFinderDetailCapacityWalkUp() {
                this.path = getFinderDetail().concat(SEPARATOR).concat("capacityWalkUp");
                return this;
            }

            public KeyBuilder getFinderDetailMinEstWait() {
                this.path = getFinderDetail().concat(SEPARATOR).concat("minEstWait");
                return this;
            }

            public KeyBuilder getFinderDetailWalkUpCta() {
                this.path = getFinderDetail().concat(SEPARATOR).concat(WALK_UP_CTA);
                return this;
            }

            public KeyBuilder getFinderListBaseParty() {
                this.path = getFinderList().concat(SEPARATOR).concat("baseParty");
                return this;
            }

            public KeyBuilder getFinderListCapacityWalkUp() {
                this.path = getFinderList().concat(SEPARATOR).concat("capacityWalkUp");
                return this;
            }

            public KeyBuilder getFinderListMinEstWait() {
                this.path = getFinderList().concat(SEPARATOR).concat("minEstWait");
                return this;
            }
        }

        public Map<String, String> getFinder() {
            return this.finder;
        }

        public LoadingScreenModel.LoadingScreenStrings getLoadingScreen() {
            return this.loadingScreen;
        }

        public NotificationScreen getNotificationScreen() {
            return this.notificationScreen;
        }
    }

    public static class StylesConfig implements Serializable {
        private static final long serialVersionUID = 8907149824300972632L;
        private ParkHoursStatus parkHoursStatus;

        public static class ParkHoursStatus implements Serializable {
            private static final long serialVersionUID = -5971758793083005769L;
            private String icon;
            private String iconColor;
            private String textColor;

            public String getIcon() {
                return this.icon;
            }

            public String getIconColor() {
                return this.iconColor;
            }

            public String getTextColor() {
                return this.textColor;
            }
        }

        public ParkHoursStatus getParkHoursStatus() {
            return this.parkHoursStatus;
        }
    }

    public static class TogglableFeatures implements Serializable {
        private BrazeNotifications braze_Notifications;

        public BrazeNotifications getBraze_Notifications() {
            return this.braze_Notifications;
        }
    }

    public static class Wayfinding implements Serializable {
        private static final long serialVersionUID = -4153205712773411606L;
        private String minAppVersionForSkyliner;

        public String getMinAppVersionForSkyliner() {
            return this.minAppVersionForSkyliner;
        }
    }

    public Config getConfigSection() {
        return this.config;
    }

    public Ctas getCtasSection() {
        return this.ctas;
    }

    public Strings getStringsSection() {
        return this.strings;
    }

    public StylesConfig getStylesSection() {
        return this.styles;
    }
}
