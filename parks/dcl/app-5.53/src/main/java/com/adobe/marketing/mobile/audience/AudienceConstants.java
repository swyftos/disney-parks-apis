package com.adobe.marketing.mobile.audience;

import com.adobe.marketing.mobile.MobilePrivacyStatus;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class AudienceConstants {
    static final String AUDIENCE_MANAGER_CUSTOMER_DATA_PREFIX = "c_";
    static final String AUDIENCE_MANAGER_EVENT_PATH = "event";
    static final String AUDIENCE_MANAGER_JSON_COOKIE_NAME_KEY = "cn";
    static final String AUDIENCE_MANAGER_JSON_COOKIE_VALUE_KEY = "cv";
    static final String AUDIENCE_MANAGER_JSON_DESTS_KEY = "dests";
    static final String AUDIENCE_MANAGER_JSON_STUFF_KEY = "stuff";
    static final String AUDIENCE_MANAGER_JSON_URL_KEY = "c";
    static final String AUDIENCE_MANAGER_JSON_USER_ID_KEY = "uuid";
    static final String AUDIENCE_MANAGER_OPT_OUT_URL_AAM = "d_uuid=%s";
    static final String AUDIENCE_MANAGER_OPT_OUT_URL_BASE = "https://%s/demoptout.jpg?";
    static final String AUDIENCE_MANAGER_SHARED_PREFS_DATA_STORE = "AAMDataStore";
    static final String AUDIENCE_MANAGER_SHARED_PREFS_PROFILE_KEY = "AAMUserProfile";
    static final String AUDIENCE_MANAGER_SHARED_PREFS_USER_ID_KEY = "AAMUserId";
    static final String AUDIENCE_MANAGER_URL_PARAM_DST = "d_dst=1";
    static final String AUDIENCE_MANAGER_URL_PARAM_RTBD = "d_rtbd=json";
    static final String AUDIENCE_MANAGER_URL_PLATFORM_KEY = "d_ptfm=";
    static final String AUDIENCE_MANAGER_USER_ID_KEY = "d_uuid";
    static final int DEFAULT_AAM_TIMEOUT = 2;
    static final String DEPRECATED_1X_HIT_DATABASE_FILENAME = "ADBMobileAAM.sqlite";
    static final String EXTENSION_NAME = "com.adobe.module.audience";
    static final String FRIENDLY_EXTENSION_NAME = "Audience";
    static final String LOG_TAG = "Audience";
    static final String MARKETING_CLOUD_ORG_ID = "d_orgid";
    static final String VISITOR_ID_BLOB_KEY = "d_blob";
    static final String VISITOR_ID_CID_DELIMITER = "%01";
    static final String VISITOR_ID_LOCATION_HINT_KEY = "dcs_region";
    static final String VISITOR_ID_MID_KEY = "d_mid";
    static final String VISITOR_ID_PARAMETER_KEY_CUSTOMER = "d_cid_ic";
    static final MobilePrivacyStatus DEFAULT_PRIVACY_STATUS = MobilePrivacyStatus.UNKNOWN;
    static final HashMap<String, String> MAP_TO_CONTEXT_DATA_KEYS = createMap();

    static HashMap<String, String> createMap() {
        HashMap<String, String> map = new HashMap<>();
        map.put("advertisingidentifier", AnalyticsConstants.ContextDataKeys.ADVERTISING_IDENTIFIER);
        map.put(AnalyticsConstants.EventDataKeys.Lifecycle.APP_ID, AnalyticsConstants.ContextDataKeys.APPLICATION_IDENTIFIER);
        map.put(AnalyticsConstants.EventDataKeys.Lifecycle.CARRIER_NAME, AnalyticsConstants.ContextDataKeys.CARRIER_NAME);
        map.put(AnalyticsConstants.EventDataKeys.Lifecycle.CRASH_EVENT, AnalyticsConstants.ContextDataKeys.CRASH_EVENT_KEY);
        map.put(AnalyticsConstants.EventDataKeys.Lifecycle.DAILY_ENGAGED_EVENT, AnalyticsConstants.ContextDataKeys.DAILY_ENGAGED_EVENT_KEY);
        map.put(AnalyticsConstants.EventDataKeys.Lifecycle.DAY_OF_WEEK, AnalyticsConstants.ContextDataKeys.DAY_OF_WEEK);
        map.put(AnalyticsConstants.EventDataKeys.Lifecycle.DAYS_SINCE_FIRST_LAUNCH, AnalyticsConstants.ContextDataKeys.DAYS_SINCE_FIRST_LAUNCH);
        map.put(AnalyticsConstants.EventDataKeys.Lifecycle.DAYS_SINCE_LAST_LAUNCH, AnalyticsConstants.ContextDataKeys.DAYS_SINCE_LAST_LAUNCH);
        map.put(AnalyticsConstants.EventDataKeys.Lifecycle.DAYS_SINCE_LAST_UPGRADE, AnalyticsConstants.ContextDataKeys.DAYS_SINCE_LAST_UPGRADE);
        map.put(AnalyticsConstants.EventDataKeys.Lifecycle.DEVICE_NAME, AnalyticsConstants.ContextDataKeys.DEVICE_NAME);
        map.put(AnalyticsConstants.EventDataKeys.Lifecycle.DEVICE_RESOLUTION, AnalyticsConstants.ContextDataKeys.DEVICE_RESOLUTION);
        map.put(AnalyticsConstants.EventDataKeys.Lifecycle.HOUR_OF_DAY, AnalyticsConstants.ContextDataKeys.HOUR_OF_DAY);
        map.put(AnalyticsConstants.EventDataKeys.Lifecycle.IGNORED_SESSION_LENGTH, AnalyticsConstants.ContextDataKeys.IGNORED_SESSION_LENGTH);
        map.put(AnalyticsConstants.EventDataKeys.Lifecycle.INSTALL_DATE, AnalyticsConstants.ContextDataKeys.INSTALL_DATE);
        map.put(AnalyticsConstants.EventDataKeys.Lifecycle.INSTALL_EVENT, AnalyticsConstants.ContextDataKeys.INSTALL_EVENT_KEY);
        map.put(AnalyticsConstants.EventDataKeys.Lifecycle.LAUNCH_EVENT, AnalyticsConstants.ContextDataKeys.LAUNCH_EVENT_KEY);
        map.put(AnalyticsConstants.EventDataKeys.Lifecycle.LAUNCHES, AnalyticsConstants.ContextDataKeys.LAUNCHES);
        map.put(AnalyticsConstants.EventDataKeys.Lifecycle.LAUNCHES_SINCE_UPGRADE, AnalyticsConstants.ContextDataKeys.LAUNCHES_SINCE_UPGRADE);
        map.put(AnalyticsConstants.EventDataKeys.Lifecycle.LOCALE, AnalyticsConstants.ContextDataKeys.LOCALE);
        map.put(AnalyticsConstants.EventDataKeys.Lifecycle.MONTHLY_ENGAGED_EVENT, AnalyticsConstants.ContextDataKeys.MONTHLY_ENGAGED_EVENT_KEY);
        map.put(AnalyticsConstants.EventDataKeys.Lifecycle.OPERATING_SYSTEM, AnalyticsConstants.ContextDataKeys.OPERATING_SYSTEM);
        map.put(AnalyticsConstants.EventDataKeys.Lifecycle.PREVIOUS_SESSION_LENGTH, AnalyticsConstants.ContextDataKeys.PREVIOUS_SESSION_LENGTH);
        map.put(AnalyticsConstants.EventDataKeys.Lifecycle.RUN_MODE, AnalyticsConstants.ContextDataKeys.RUN_MODE);
        map.put(AnalyticsConstants.EventDataKeys.Lifecycle.UPGRADE_EVENT, AnalyticsConstants.ContextDataKeys.UPGRADE_EVENT_KEY);
        return map;
    }

    AudienceConstants() {
    }

    static final class ContextDataKeys {
        static final String ADVERTISING_IDENTIFIER = "a.adid";
        static final String APPLICATION_IDENTIFIER = "a.AppID";
        static final String CARRIER_NAME = "a.CarrierName";
        static final String CRASH_EVENT_KEY = "a.CrashEvent";
        static final String DAILY_ENGAGED_EVENT_KEY = "a.DailyEngUserEvent";
        static final String DAYS_SINCE_FIRST_LAUNCH = "a.DaysSinceFirstUse";
        static final String DAYS_SINCE_LAST_LAUNCH = "a.DaysSinceLastUse";
        static final String DAYS_SINCE_LAST_UPGRADE = "a.DaysSinceLastUpgrade";
        static final String DAY_OF_WEEK = "a.DayOfWeek";
        static final String DEVICE_NAME = "a.DeviceName";
        static final String DEVICE_RESOLUTION = "a.Resolution";
        static final String HOUR_OF_DAY = "a.HourOfDay";
        static final String IGNORED_SESSION_LENGTH = "a.ignoredSessionLength";
        static final String INSTALL_DATE = "a.InstallDate";
        static final String INSTALL_EVENT_KEY = "a.InstallEvent";
        static final String LAUNCHES = "a.Launches";
        static final String LAUNCHES_SINCE_UPGRADE = "a.LaunchesSinceUpgrade";
        static final String LAUNCH_EVENT_KEY = "a.LaunchEvent";
        static final String LOCALE = "a.locale";
        static final String MONTHLY_ENGAGED_EVENT_KEY = "a.MonthlyEngUserEvent";
        static final String OPERATING_SYSTEM = "a.OSVersion";
        static final String PREVIOUS_SESSION_LENGTH = "a.PrevSessionLength";
        static final String RUN_MODE = "a.RunMode";
        static final String UPGRADE_EVENT_KEY = "a.UpgradeEvent";

        private ContextDataKeys() {
        }
    }

    static final class EventDataKeys {
        static final String STATE_OWNER = "stateowner";

        private EventDataKeys() {
        }

        static final class Analytics {
            static final String ANALYTICS_SERVER_RESPONSE_KEY = "analyticsserverresponse";

            private Analytics() {
            }
        }

        static final class Audience {
            static final String OPTED_OUT_HIT_SENT = "optedouthitsent";
            static final String UUID = "uuid";
            static final String VISITOR_PROFILE = "aamprofile";
            static final String VISITOR_TRAITS = "aamtraits";

            private Audience() {
            }
        }

        static final class Configuration {
            static final String AAM_CONFIG_SERVER = "audience.server";
            static final String AAM_CONFIG_TIMEOUT = "audience.timeout";
            static final String ANALYTICS_CONFIG_AAMFORWARDING = "analytics.aamForwardingEnabled";
            static final String EXPERIENCE_CLOUD_ORGID = "experienceCloud.org";
            static final String GLOBAL_CONFIG_PRIVACY = "global.privacy";
            static final String MODULE_NAME = "com.adobe.module.configuration";

            private Configuration() {
            }
        }

        static final class Identity {
            static final String ADVERTISING_IDENTIFIER = "advertisingidentifier";
            static final String MODULE_NAME = "com.adobe.module.identity";
            static final String VISITOR_IDS_LIST = "visitoridslist";
            static final String VISITOR_ID_BLOB = "blob";
            static final String VISITOR_ID_LOCATION_HINT = "locationhint";
            static final String VISITOR_ID_MID = "mid";

            static final class VisitorID {
                static final String ID = "ID";
                static final String ID_TYPE = "ID_TYPE";
                static final String STATE = "STATE";

                private VisitorID() {
                }
            }

            private Identity() {
            }
        }

        static final class Lifecycle {
            static final String APP_ID = "appid";
            static final String CARRIER_NAME = "carriername";
            static final String CRASH_EVENT = "crashevent";
            static final String DAILY_ENGAGED_EVENT = "dailyenguserevent";
            static final String DAYS_SINCE_FIRST_LAUNCH = "dayssincefirstuse";
            static final String DAYS_SINCE_LAST_LAUNCH = "dayssincelastuse";
            static final String DAYS_SINCE_LAST_UPGRADE = "dayssincelastupgrade";
            static final String DAY_OF_WEEK = "dayofweek";
            static final String DEVICE_NAME = "devicename";
            static final String DEVICE_RESOLUTION = "resolution";
            static final String HOUR_OF_DAY = "hourofday";
            static final String IGNORED_SESSION_LENGTH = "ignoredsessionlength";
            static final String INSTALL_DATE = "installdate";
            static final String INSTALL_EVENT = "installevent";
            static final String LAUNCHES = "launches";
            static final String LAUNCHES_SINCE_UPGRADE = "launchessinceupgrade";
            static final String LAUNCH_EVENT = "launchevent";
            static final String LIFECYCLE_CONTEXT_DATA = "lifecyclecontextdata";
            static final String LOCALE = "locale";
            static final String MONTHLY_ENGAGED_EVENT = "monthlyenguserevent";
            static final String OPERATING_SYSTEM = "osversion";
            static final String PREVIOUS_SESSION_LENGTH = "prevsessionlength";
            static final String RUN_MODE = "runmode";
            static final String UPGRADE_EVENT = "upgradeevent";

            private Lifecycle() {
            }
        }
    }
}
