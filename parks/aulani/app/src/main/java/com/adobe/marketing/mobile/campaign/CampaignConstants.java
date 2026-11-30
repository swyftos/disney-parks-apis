package com.adobe.marketing.mobile.campaign;

import com.disney.wdpro.httpclient.HttpStatus;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
final class CampaignConstants {
    static final String ACP_CAMPAIGN_DATASTORE_NAME = "CampaignDataStore";
    static final String AEPSDK_CACHE_BASE_DIR = "aepsdkcache";
    static final String CACHE_BASE_DIR = "campaign";
    static final String CAMPAIGN_INTERACTION_TYPE = "type";
    static final String CAMPAIGN_INTERACTION_URL = "url";
    static final String CAMPAIGN_NAMED_COLLECTION_EXPERIENCE_CLOUD_ID_KEY = "ExperienceCloudId";
    static final String CAMPAIGN_NAMED_COLLECTION_NAME = "CampaignCollection";
    static final String CAMPAIGN_NAMED_COLLECTION_REGISTRATION_TIMESTAMP_KEY = "CampaignRegistrationTimestamp";
    static final String CAMPAIGN_NAMED_COLLECTION_REMOTES_URL_KEY = "CampaignRemoteUrl";
    static final String CAMPAIGN_PUSH_PLATFORM = "pushPlatform";
    static final String CAMPAIGN_REGISTRATION_URL = "https://%s/rest/head/mobileAppV5/%s/subscriptions/%s";
    static final String CAMPAIGN_RULES_DOWNLOAD_URL = "https://%s/%s/%s/%s/rules.zip";
    static final int CAMPAIGN_TIMEOUT_DEFAULT = 5;
    static final String CAMPAIGN_TRACKING_URL = "https://%s/r/?id=%s,%s,%s&mcId=%s";
    static final String CHARSET_UTF_8 = "UTF-8";
    static final int DEFAULT_LOCAL_NOTIFICATION_DELAY_SECONDS = 0;
    static final int DEFAULT_REGISTRATION_DELAY_DAYS = 7;
    static final long DEFAULT_TIMESTAMP_VALUE = -1;
    static final String DEPRECATED_1X_HIT_DATABASE_FILENAME = "ADBMobileCampaign.sqlite";
    static final String EXPERIENCE_CLOUD_ID = "marketingCloudId";
    static final String EXTENSION_NAME = "com.adobe.module.campaign";
    static final String FRIENDLY_NAME = "Campaign";
    static final String HTTP_HEADER_CONTENT_TYPE_JSON_APPLICATION = "application/json";
    static final String HTTP_HEADER_ETAG = "Etag";
    static final String HTTP_HEADER_IF_MODIFIED_SINCE = "If-Modified-Since";
    static final String HTTP_HEADER_IF_NONE_MATCH = "If-None-Match";
    static final String HTTP_HEADER_IF_RANGE = "If-Range";
    static final String HTTP_HEADER_KEY_ACCEPT = "Accept";
    static final String HTTP_HEADER_KEY_CONNECTION = "connection";
    static final String HTTP_HEADER_KEY_CONTENT_TYPE = "Content-Type";
    static final String HTTP_HEADER_LAST_MODIFIED = "Last-Modified";
    static final int INVALID_CONNECTION_RESPONSE_CODE = -1;
    static final String LINKAGE_FIELD_NETWORK_HEADER = "X-InApp-Auth";
    static final String LOCAL_ASSET_URI = "file:///android_asset/";
    static final String LOG_TAG = "Campaign";
    static final String MESSAGE_CACHE_DIR = "messages";
    static final String MESSAGE_CONSEQUENCE_MESSAGE_TYPE = "iam";
    static final int MESSAGE_DATA_ID_TOKENS_LEN = 3;
    static final String MESSAGE_DATA_TAG_ID = "id";
    static final int MESSAGE_DATA_TAG_ID_BUTTON_1 = 3;
    static final int MESSAGE_DATA_TAG_ID_BUTTON_2 = 4;
    static final int MESSAGE_DATA_TAG_ID_BUTTON_X = 5;
    static final String MESSAGE_DATA_TAG_ID_DELIMITER = ",";
    static final String MESSAGE_SCHEME = "adbinapp";
    static final String MESSAGE_SCHEME_PATH_CANCEL = "cancel";
    static final String MESSAGE_SCHEME_PATH_CONFIRM = "confirm";
    static final String MESSAGE_TEMPLATE_ALERT = "alert";
    static final String MESSAGE_TEMPLATE_FULLSCREEN = "fullscreen";
    static final String MESSAGE_TEMPLATE_LOCAL_NOTIFICATION = "local";
    static final String MESSAGE_TOKEN_MESSAGE_ID = "messageId";
    static final String MESSAGE_TRIGGERED_ACTION_VALUE = "7";
    static final String METADATA_PATH = "pathToFile";
    static final String RULES_CACHE_FOLDER = "campaignRules";
    static final String RULES_JSON_FILE_NAME = "rules.json";
    static final String RULE_ENGINE_NAME = "com.adobe.module.campaign.rulesengine";
    static final String ZIP_HANDLE = "campaign_rules.zip";
    static final ArrayList<Integer> recoverableNetworkErrorCodes = new ArrayList<>(Arrays.asList(Integer.valueOf(HttpStatus.SC_REQUEST_TIMEOUT), Integer.valueOf(HttpStatus.SC_GATEWAY_TIMEOUT), Integer.valueOf(HttpStatus.SC_SERVICE_UNAVAILABLE)));

    private CampaignConstants() {
    }

    static final class ContextDataKeys {
        static final String MESSAGE_CLICKED = "a.message.clicked";
        static final String MESSAGE_ID = "a.message.id";
        static final String MESSAGE_TRIGGERED = "a.message.triggered";
        static final String MESSAGE_VIEWED = "a.message.viewed";

        private ContextDataKeys() {
        }
    }

    static final class CampaignHit {
        static final String PAYLOAD = "payload";
        static final String TIMEOUT = "timeout";
        static final String URL = "url";

        private CampaignHit() {
        }
    }

    static final class Notification {
        static final String CONTENT_KEY = "NOTIFICATION_CONTENT";
        static final String DEEPLINK_KEY = "NOTIFICATION_DEEPLINK";
        static final String IDENTIFIER_KEY = "NOTIFICATION_IDENTIFIER";
        static final String REQUEST_CODE_KEY = "NOTIFICATION_REQUEST_CODE";
        static final int SENDER_CODE = 750183;
        static final String SENDER_CODE_KEY = "NOTIFICATION_SENDER_CODE";
        static final String SOUND_KEY = "NOTIFICATION_SOUND";
        static final String TITLE = "NOTIFICATION_TITLE";
        static final String USER_INFO_KEY = "NOTIFICATION_USER_INFO";

        private Notification() {
        }
    }

    static final class EventDataKeys {
        static final String STATE_OWNER = "stateowner";

        private EventDataKeys() {
        }

        static final class Campaign {
            static final String LINKAGE_FIELDS = "linkagefields";
            static final String TRACK_INFO_KEY_ACTION = "action";
            static final String TRACK_INFO_KEY_BROADLOG_ID = "broadlogId";
            static final String TRACK_INFO_KEY_DELIVERY_ID = "deliveryId";

            private Campaign() {
            }
        }

        static final class Configuration {
            static final String CAMPAIGN_MCIAS_KEY = "campaign.mcias";
            static final String CAMPAIGN_PKEY_KEY = "campaign.pkey";
            static final String CAMPAIGN_REGISTRATION_DELAY_KEY = "campaign.registrationDelay";
            static final String CAMPAIGN_REGISTRATION_PAUSED_KEY = "campaign.registrationPaused";
            static final String CAMPAIGN_SERVER_KEY = "campaign.server";
            static final String CAMPAIGN_TIMEOUT = "campaign.timeout";
            static final String EXTENSION_NAME = "com.adobe.module.configuration";
            static final String GLOBAL_CONFIG_PRIVACY = "global.privacy";
            static final String PROPERTY_ID = "property.id";

            private Configuration() {
            }
        }

        static final class RuleEngine {
            static final String CONSEQUENCE_TRIGGERED = "triggeredconsequence";
            static final String MESSAGE_CONSEQUENCE_ASSETS_PATH = "assetsPath";
            static final String MESSAGE_CONSEQUENCE_DETAIL = "detail";
            static final String MESSAGE_CONSEQUENCE_DETAIL_KEY_CANCEL = "cancel";
            static final String MESSAGE_CONSEQUENCE_DETAIL_KEY_CONFIRM = "confirm";
            static final String MESSAGE_CONSEQUENCE_DETAIL_KEY_CONTENT = "content";
            static final String MESSAGE_CONSEQUENCE_DETAIL_KEY_DEEPLINK_URL = "adb_deeplink";
            static final String MESSAGE_CONSEQUENCE_DETAIL_KEY_FIRE_DATE = "date";
            static final String MESSAGE_CONSEQUENCE_DETAIL_KEY_HTML = "html";
            static final String MESSAGE_CONSEQUENCE_DETAIL_KEY_REMOTE_ASSETS = "remoteAssets";
            static final String MESSAGE_CONSEQUENCE_DETAIL_KEY_SOUND = "sound";
            static final String MESSAGE_CONSEQUENCE_DETAIL_KEY_TEMPLATE = "template";
            static final String MESSAGE_CONSEQUENCE_DETAIL_KEY_TITLE = "title";
            static final String MESSAGE_CONSEQUENCE_DETAIL_KEY_URL = "url";
            static final String MESSAGE_CONSEQUENCE_DETAIL_KEY_USER_DATA = "userData";
            static final String MESSAGE_CONSEQUENCE_DETAIL_KEY_WAIT = "wait";
            static final String MESSAGE_CONSEQUENCE_ID = "id";
            static final String MESSAGE_CONSEQUENCE_TYPE = "type";

            private RuleEngine() {
            }
        }

        static final class Identity {
            static final String EXTENSION_NAME = "com.adobe.module.identity";
            static final String VISITOR_ID_MID = "mid";

            private Identity() {
            }
        }

        static final class Lifecycle {
            static final String EXTENSION_NAME = "com.adobe.module.lifecycle";
            static final String INSTALL_EVENT = "installevent";
            static final String LAUNCH_EVENT = "launchevent";
            static final String LIFECYCLE_CONTEXT_DATA = "lifecyclecontextdata";

            private Lifecycle() {
            }
        }
    }
}
