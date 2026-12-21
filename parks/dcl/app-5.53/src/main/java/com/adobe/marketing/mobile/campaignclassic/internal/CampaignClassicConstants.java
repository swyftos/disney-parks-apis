package com.adobe.marketing.mobile.campaignclassic.internal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
final class CampaignClassicConstants {
    static final String DATASTORE_KEY = "ADOBEMOBILE_CAMPAIGNCLASSIC";
    static final int DEFAULT_TIMEOUT = 30;
    static final String EXTENSION_NAME = "com.adobe.module.campaignclassic";
    static final String FRIENDLY_NAME = "CampaignClassic";
    static final String HEX_CONVERSION_FORMAT_STRING = "%02x";
    static final String LOG_TAG = "CampaignClassicExtension";
    static final String MESSAGE_CLICKED_TAGID = "2";
    static final String MESSAGE_RECEIVED_TAGID = "1";
    static final String REGISTER_API_URL_BASE = "https://%s/nms/mobile/1/registerAndroid.jssp";
    static final String REGISTER_PARAMS_FORMAT = "registrationToken=%s&mobileAppUuid=%s&userKey=%s&deviceImei=%s&deviceName=%s&deviceModel=%s&deviceBrand=%s&deviceManufacturer=%s&osName=%s&osVersion=%s&osLanguage=%s&additionalParams=%s";
    static final String REGISTER_PARAM_DEVICE_OS_NAME = "android";
    static final String TRACKING_API_URL_BASE = "https://%s/r/?id=h%s,%s,%s";

    private CampaignClassicConstants() {
    }

    static class DataStoreKeys {
        static final String REGISTER_STATUS = "ADOBEMOBILE_STOREDDEFAULTS_REGISTERSTATUS";
        static final String TOKEN_HASH = "ADOBEMOBILE_STOREDDEFAULTS_TOKENHASH";

        private DataStoreKeys() {
        }
    }

    static final class EventDataKeys {
        private EventDataKeys() {
        }

        static final class Configuration {
            static final String CAMPAIGNCLASSIC_APP_INTEGRATION_KEY = "campaignclassic.android.integrationKey";
            static final String CAMPAIGNCLASSIC_MARKETING_SERVER = "campaignclassic.marketingServer";
            static final String CAMPAIGNCLASSIC_TIMEOUT = "campaignclassic.timeout";
            static final String CAMPAIGNCLASSIC_TRACKING_SERVER = "campaignclassic.trackingServer";
            static final String EXTENSION_NAME = "com.adobe.module.configuration";
            static final String GLOBAL_CONFIG_PRIVACY = "global.privacy";

            private Configuration() {
            }
        }

        static final class CampaignClassic {
            static final String ADDITIONAL_PARAMETERS = "additionalparameters";
            static final String DEVICE_TOKEN = "devicetoken";
            static final String HTTP_HEADER_CONTENT_TYPE_UTF8_CHARSET = "charset=UTF-8";
            static final String HTTP_HEADER_CONTENT_TYPE_WWW_FORM_URLENCODED = "application/x-www-form-urlencoded";
            static final String HTTP_HEADER_KEY_CONTENT_LENGTH = "Content-Length";
            static final String HTTP_HEADER_KEY_CONTENT_TYPE = "Content-Type";
            static final String REGISTER_DEVICE = "registerdevice";
            static final String REGISTRATION_STATUS = "registrationstatus";
            static final String TRACK_CLICK = "trackclick";
            static final String TRACK_INFO = "trackinfo";
            static final String TRACK_INFO_KEY_DELIVERY_ID = "_dId";
            static final String TRACK_INFO_KEY_MESSAGE_ID = "_mId";
            static final String TRACK_RECEIVE = "trackreceive";
            static final String USER_KEY = "userkey";

            private CampaignClassic() {
            }
        }
    }
}
