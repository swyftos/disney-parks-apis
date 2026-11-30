package com.adobe.marketing.mobile.target;

import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import java.util.HashMap;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
final class TargetConstants {
    static final String A4T_ACTION_NAME = "AnalyticsForTarget";
    static final String API_URL_HOST_BASE = "%s.tt.omtrdc.net";
    static final String DATA_STORE_KEY = "ADOBEMOBILE_TARGET";
    static final int DEFAULT_NETWORK_TIMEOUT = 2;
    static final int DEFAULT_TARGET_SESSION_TIMEOUT_SEC = 1800;
    static final String DEFAULT_WRAPPER_FRIENDLY_NAME = "None";
    static final String DELIVERY_API_URL_BASE = "https://%s/rest/v1/delivery/?client=%s&sessionId=%s";
    static final String EDGE_HOST_BASE = "mboxedge%s";
    static final String EXTENSION_NAME = "com.adobe.module.target";
    static final String FRIENDLY_NAME = "Target";
    static final String HEADER_CONTENT_TYPE = "Content-Type";
    static final String HEADER_CONTENT_TYPE_JSON = "application/json";
    static final String HEADER_X_EXC_SDK = "X-EXC-SDK";
    static final String HEADER_X_EXC_SDK_BASE_TARGET_MOBILE_ANDROID = "AdobeTargetMobile-Android";
    static final String HEADER_X_EXC_SDK_VERSION = "X-EXC-SDK-Version";
    static final String LOG_TAG = "Target";
    static final HashMap<String, String> MAP_TO_CONTEXT_DATA_KEYS = createMap();
    static final String MBOX_AT_PROPERTY_KEY = "at_property";
    static final String PREVIEW_FLOATING_BUTTON_ASSET_FILE = "encoded_button_image.txt";

    private TargetConstants() {
    }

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

    static class TargetResponse {
        static final String ANALYTICS_PAYLOAD = "analytics.payload";
        static final String CLICK_METRIC_ANALYTICS_PAYLOAD = "clickmetric.analytics.payload";
        static final String RESPONSE_TOKENS = "responseTokens";

        private TargetResponse() {
        }
    }

    static class DataStoreKeys {
        static final String EDGE_HOST = "EDGE_HOST";
        static final String SESSION_ID = "SESSION_ID";
        static final String SESSION_TIMESTAMP = "SESSION_TIMESTAMP";
        static final String THIRD_PARTY_ID = "THIRD_PARTY_ID";
        static final String TNT_ID = "TNT_ID";

        private DataStoreKeys() {
        }
    }

    static final class EventName {
        static final String ANALYTICS_FOR_TARGET_REQUEST_EVENT_NAME = "AnalyticsForTargetRequest";
        static final String IDENTITY_RESET_COMPLETION_EVENT_NAME = "TargetReset";
        static final String IDENTITY_RESPONSE = "TargetResponseIdentity";
        static final String PREFETCH_RESPONSE = "TargetPrefetchResponse";
        static final String TARGET_RAW_RESPONSE_EVENT_NAME = "TargetRawResponse";
        static final String TARGET_REQUEST_RESPONSE = "TargetRequestResponse";

        private EventName() {
        }
    }

    static final class EventDataKeys {
        static final String A4T_SESSION_ID = "a.target.sessionId";
        static final String AT_PROPERTY = "at_property";
        static final String CLEAR_PREFETCH_CACHE = "clearcache";
        static final String CONTEXT = "context";
        static final String CONTEXT_DATA = "contextdata";
        static final String DEFAULT_CONTENT = "defaultContent";
        static final String ENVIRONMENT_ID = "environmentId";
        static final String EXECUTE = "execute";
        static final String EXPERIENCE_CLOUD = "experienceCloud";
        static final String ID = "id";
        static final String IS_LOCATION_CLICKED = "islocationclicked";
        static final String IS_LOCATION_DISPLAYED = "islocationdisplayed";
        static final String IS_RAW_EVENT = "israwevent";
        static final String LOAD_REQUEST = "request";
        static final String MBOX_NAME = "name";
        static final String MBOX_NAMES = "names";
        static final String MBOX_PARAMETERS = "parameters";
        static final String NOTIFICATIONS = "notifications";
        static final String ORDER_PARAMETERS = "order";
        static final String PREFETCH = "prefetch";
        static final String PREFETCH_ERROR = "prefetcherror";
        static final String PREFETCH_RESULT = "prefetchresult";
        static final String PREVIEW_RESTART_DEEP_LINK = "restartdeeplink";
        static final String PRODUCT_PARAMETERS = "product";
        static final String PROFILE_PARAMETERS = "profileParameters";
        static final String PROPERTY = "property";
        static final String RESET_EXPERIENCE = "resetexperience";
        static final String RESPONSE_DATA = "responsedata";
        static final String SESSION_ID = "sessionid";
        static final String TARGET_CONTENT = "content";
        static final String TARGET_DATA_PAYLOAD = "data";
        static final String TARGET_PARAMETERS = "targetparams";
        static final String TARGET_RESPONSE_EVENT_ID = "responseEventId";
        static final String TARGET_RESPONSE_PAIR_ID = "responsePairId";
        static final String THIRD_PARTY_ID = "thirdpartyid";
        static final String TNT_ID = "tntid";
        static final String TOKEN = "token";
        static final String TRACK_ACTION = "action";
        static final String TRACK_INTERNAL = "trackinternal";

        static final class Order {
            static final String ID = "id";
            static final String PURCHASED_PRODUCT_IDS = "purchasedProductIds";
            static final String TOTAL = "total";

            private Order() {
            }
        }

        static final class Product {
            static final String CATEGORY_ID = "categoryId";
            static final String ID = "id";

            private Product() {
            }
        }

        private EventDataKeys() {
        }
    }

    static final class Configuration {
        static final String EXTENSION_NAME = "com.adobe.module.configuration";
        static final String GLOBAL_CONFIG_PRIVACY = "global.privacy";
        static final String TARGET_CLIENT_CODE = "target.clientCode";
        static final String TARGET_ENVIRONMENT_ID = "target.environmentId";
        static final String TARGET_NETWORK_TIMEOUT = "target.timeout";
        static final String TARGET_PREVIEW_ENABLED = "target.previewEnabled";
        static final String TARGET_PROPERTY_TOKEN = "target.propertyToken";
        static final String TARGET_SERVER = "target.server";
        static final String TARGET_SESSION_TIMEOUT = "target.sessionTimeout";

        private Configuration() {
        }
    }

    static final class Identity {
        static final String ADVERTISING_IDENTIFIER = "advertisingidentifier";
        static final String EXTENSION_NAME = "com.adobe.module.identity";
        static final String VISITOR_IDS_ID_KEY_TYPE = "ID_TYPE";
        static final String VISITOR_IDS_KEY_AUTHENTICATION_STATE = "STATE";
        static final String VISITOR_IDS_KEY_ID = "ID";
        static final String VISITOR_IDS_LIST = "visitoridslist";
        static final String VISITOR_ID_BLOB = "blob";
        static final String VISITOR_ID_LOCATION_HINT = "locationhint";
        static final String VISITOR_ID_MID = "mid";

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
        static final String EXTENSION_NAME = "com.adobe.module.lifecycle";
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

    static final class EventHub {
        static final String EXTENSION_NAME = "com.adobe.module.eventhub";
        static final String VERSION = "version";
        static final String WRAPPER = "wrapper";
        static final String WRAPPER_FRIENDLY_NAME = "friendlyName";

        private EventHub() {
        }
    }

    static class PreviewKeys {
        static final String DEEPLINK = "deeplink";
        static final String DEEPLINK_SCHEME = "adbinapp";
        static final String DEEPLINK_SCHEME_PATH_CANCEL = "cancel";
        static final String DEEPLINK_SCHEME_PATH_CONFIRM = "confirm";
        static final String DEFAULT_TARGET_PREVIEW_ENDPOINT = "hal.testandtarget.omniture.com";
        static final String PREVIEW_ENDPOINT = "at_preview_endpoint";
        static final String PREVIEW_PARAMETERS = "at_preview_params";
        static final String PREVIEW_TOKEN = "at_preview_token";

        private PreviewKeys() {
        }
    }
}
