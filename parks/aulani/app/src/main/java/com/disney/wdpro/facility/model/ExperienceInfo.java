package com.disney.wdpro.facility.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class ExperienceInfo implements Serializable {
    private static final long serialVersionUID = -6323298805109640850L;
    private Config config;
    private Ctas ctas;
    private Strings strings;
    private StylesConfig styles;

    @Nullable
    public Config getConfigSection() {
        return this.config;
    }

    @Nullable
    public Ctas getCtasSection() {
        return this.ctas;
    }

    @Nullable
    public Strings getStringsSection() {
        return this.strings;
    }

    @Nullable
    public StylesConfig getStylesSection() {
        return this.styles;
    }

    public static class Config implements Serializable {
        private static final long serialVersionUID = 5291170032642619640L;
        private Async async;
        private CacheTTLSection cacheTtlInMinutes;
        private CalendarConfig calendar;
        private FDS fds;
        private General general;
        private LoadingScreenModel.LoadingScreenConfig loadingScreen;
        private Map<String, String> phoneNumbers;
        private PushNotificationsServiceConfig pushNotifications;
        private Map<String, String> validationRegex;
        private VideoPlayer videoPlayer;
        private Wayfinding wayFinding;

        public Async getAsyncSection() {
            return this.async;
        }

        public General getGeneralSection() {
            return this.general;
        }

        public CacheTTLSection getCacheTtlInMinutes() {
            return this.cacheTtlInMinutes;
        }

        public Wayfinding getWayFinding() {
            return this.wayFinding;
        }

        public FDS getFds() {
            return this.fds;
        }

        public LoadingScreenModel.LoadingScreenConfig getLoadingScreen() {
            return this.loadingScreen;
        }

        public PushNotificationsServiceConfig getPushNotifications() {
            return this.pushNotifications;
        }

        public CalendarConfig getCalendar() {
            return this.calendar;
        }

        @Nullable
        public VideoPlayer getVideoSection() {
            return this.videoPlayer;
        }

        @Nullable
        public Map<String, String> getPhoneNumbers() {
            return this.phoneNumbers;
        }

        @Nullable
        public Map<String, String> getValidationRegex() {
            return this.validationRegex;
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

        @Nullable
        public String getAsyncMessagingEntryWindowDays() {
            return this.asyncMessagingEntryWindowDays;
        }

        @Nullable
        public String getAsyncMessagingResorts() {
            return this.asyncMessagingResorts;
        }

        @Nullable
        public String getMinAppVersionForAsyncMessaging() {
            return this.minAppVersionForAsyncMessaging;
        }

        @Nullable
        public String getMinAppVersionForDynamicMessagingIOS() {
            return this.minAppVersionForDynamicMessagingIOS;
        }
    }

    public static class FDS implements Serializable {
        private String listAnalyticsCategory;
        private String listAnalyticsPageName;
        private String listAnalyticsSelectionActionName;

        @Nullable
        public String getListAnalyticsPageName() {
            return this.listAnalyticsPageName;
        }

        @Nullable
        public String getListAnalyticsCategory() {
            return this.listAnalyticsCategory;
        }

        @Nullable
        public String getListAnalyticsSelectionActionName() {
            return this.listAnalyticsSelectionActionName;
        }
    }

    public static class General implements Serializable {
        private static final long serialVersionUID = -8387101918697958142L;
        private DefaultLocation defaultMapLocationCoordinates;
        private String distinctlyDisneyAnimationUrl;
        private int distinctlyDisneyMaxDuration;
        private String minAppVersionEnableAdobeEdge;
        private String minAppVersionForDisneyLocationMonitor;
        private String minAppVersionForHybridAPBlockouts;
        private String minAppVersionForLinkToAcctTab;
        private String minAppVersionForNextBusSchedules;
        private String minVersionEnableInstallTutorial;

        @Nullable
        public String getMinVersionEnableInstallTutorial() {
            return this.minVersionEnableInstallTutorial;
        }

        @Nullable
        public String getDistinctlyDisneyAnimationUrl() {
            return this.distinctlyDisneyAnimationUrl;
        }

        @Nullable
        public int getDistinctlyDisneyMaxDuration() {
            return this.distinctlyDisneyMaxDuration;
        }

        public DefaultLocation getDefaultLocation() {
            return this.defaultMapLocationCoordinates;
        }

        @Nullable
        public String getMinAppVersionForDisneyLocationMonitor() {
            return this.minAppVersionForDisneyLocationMonitor;
        }

        @Nullable
        public String getMinAppVersionForNextBusSchedules() {
            return this.minAppVersionForNextBusSchedules;
        }

        @Nullable
        public String getMinAppVersionForHybridAPBlockouts() {
            return this.minAppVersionForHybridAPBlockouts;
        }

        @Nullable
        public String getMinAppVersionForLinkToAcctTab() {
            return this.minAppVersionForLinkToAcctTab;
        }

        @Nullable
        public String getMinAppVersionEnableAdobeEdge() {
            return this.minAppVersionEnableAdobeEdge;
        }
    }

    public static class DefaultLocation implements Serializable {
        private static final long serialVersionUID = -4379400514559609319L;
        private String latitude;
        private String longitude;

        @Nullable
        public String getLatitude() {
            return this.latitude;
        }

        @Nullable
        public String getLongitude() {
            return this.longitude;
        }
    }

    public static class Strings implements Serializable {
        private static final long serialVersionUID = -7079209869033997811L;
        private Map<String, String> finder;
        private LoadingScreenModel.LoadingScreenStrings loadingScreen;

        @Nullable
        public Map<String, String> getFinder() {
            return this.finder;
        }

        public LoadingScreenModel.LoadingScreenStrings getLoadingScreen() {
            return this.loadingScreen;
        }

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

            private String getRoot() {
                return ROOT;
            }

            private String getFinder() {
                return getRoot().concat(SEPARATOR).concat(FINDER);
            }

            private String getFinderDetail() {
                return getFinder().concat(SEPARATOR).concat("detail");
            }

            private String getFinderList() {
                return getFinder().concat(SEPARATOR).concat("list");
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

            public KeyBuilder getFinderListCapacityWalkUp() {
                this.path = getFinderList().concat(SEPARATOR).concat("capacityWalkUp");
                return this;
            }

            public KeyBuilder getFinderListMinEstWait() {
                this.path = getFinderList().concat(SEPARATOR).concat("minEstWait");
                return this;
            }

            public KeyBuilder getFinderListBaseParty() {
                this.path = getFinderList().concat(SEPARATOR).concat("baseParty");
                return this;
            }

            @Nullable
            public String build() {
                return this.path;
            }
        }
    }

    public static class Wayfinding implements Serializable {
        private static final long serialVersionUID = -4153205712773411606L;
        private String minAppVersionForSkyliner;

        @Nullable
        public String getMinAppVersionForSkyliner() {
            return this.minAppVersionForSkyliner;
        }
    }

    public static class LoadingScreenModel implements Serializable {

        public static class LoadingScreenConfig implements Serializable {
            private String contentColor;
            private String errorIcon;
            private String gradientColor1;
            private String gradientColor2;
            private Integer timeout;

            @Nullable
            public String getContentColor() {
                return this.contentColor;
            }

            @Nullable
            public String getErrorIcon() {
                return this.errorIcon;
            }

            @Nullable
            public String getGradientColor1() {
                return this.gradientColor1;
            }

            @Nullable
            public String getGradientColor2() {
                return this.gradientColor2;
            }

            @Nullable
            public Integer getTimeout() {
                return this.timeout;
            }
        }

        public static class LoadingScreenStrings implements Serializable {
            private String errorText;
            private String loadingText;
            private String retryText;

            @Nullable
            public String getErrorText() {
                return this.errorText;
            }

            @Nullable
            public String getLoadingText() {
                return this.loadingText;
            }

            @Nullable
            public String getRetryText() {
                return this.retryText;
            }
        }
    }

    public static class Ctas implements Serializable {
        private static final long serialVersionUID = 5291170032642619647L;
        private DetailCTAs detail;
        private Map<String, DefaultConfig> makeReservation;

        @JsonProperty("parkHours")
        private ScheduleList scheduleList;

        @Nullable
        public ScheduleList getParkHoursSection() {
            return this.scheduleList;
        }

        @Nullable
        public DetailCTAs getDetailSection() {
            return this.detail;
        }

        @Nullable
        public Map<String, DefaultConfig> getMakeReservationConfig() {
            return this.makeReservation;
        }
    }

    public static class ScheduleList implements Serializable {
        private static final long serialVersionUID = 5291170032642619440L;
        private List<Schedule> schedules;

        @Nullable
        public List<Schedule> getSchedules() {
            return this.schedules;
        }
    }

    public static class DetailCTAs extends ScheduleList implements Serializable {
        private static final long serialVersionUID = 2291170032641619440L;
        private List<Schedule> carLocator;

        @Nullable
        public List<Schedule> getCarLocatorCTAs() {
            return this.carLocator;
        }
    }

    public static class Schedule implements Serializable {
        private static final long serialVersionUID = 5291170032642619646L;
        private DynamicAnalytics analytics;
        private String deeplink;
        private String id;
        private String minAppVersion;
        private String type;

        @Nullable
        public String getMinAppVersion() {
            return this.minAppVersion;
        }

        @Nullable
        public String getId() {
            return this.id;
        }

        @Nullable
        public DynamicAnalytics getAnalytics() {
            return this.analytics;
        }

        @Nullable
        public String getDeeplink() {
            return this.deeplink;
        }

        @Nullable
        public String getType() {
            return this.type;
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

    public static class PushNotificationsServiceConfig implements Serializable {
        private static final long serialVersionUID = 4896465905940294077L;
        private String listServiceId;
        private ConfigurableURL listServiceUrlGet;
        private ConfigurableURL listServiceUrlPost;
        private String publicList;

        public String getListServiceId() {
            return this.listServiceId;
        }

        public String getPublicList() {
            return this.publicList;
        }

        public ConfigurableURL getListServiceUrlGet() {
            return this.listServiceUrlGet;
        }

        public ConfigurableURL getListServiceUrlPost() {
            return this.listServiceUrlPost;
        }
    }

    public static class CalendarConfig implements Serializable {
        private static final long serialVersionUID = 4896465905940294457L;
        private String myPlanDaysToShow;
        private String parkDaysToShow;

        public String getParkDaysToShow() {
            return this.parkDaysToShow;
        }

        @Nullable
        public String getMyPlanDaysToShow() {
            return this.myPlanDaysToShow;
        }
    }

    public static class StylesConfig implements Serializable {
        private static final long serialVersionUID = 8907149824300972632L;
        private ParkHoursStatus parkHoursStatus;

        @Nullable
        public ParkHoursStatus getParkHoursStatus() {
            return this.parkHoursStatus;
        }

        public static class ParkHoursStatus implements Serializable {
            private static final long serialVersionUID = -5971758793083005769L;
            private String icon;
            private String iconColor;
            private String textColor;

            @Nullable
            public String getIcon() {
                return this.icon;
            }

            @Nullable
            public String getIconColor() {
                return this.iconColor;
            }

            @Nullable
            public String getTextColor() {
                return this.textColor;
            }
        }
    }
}
