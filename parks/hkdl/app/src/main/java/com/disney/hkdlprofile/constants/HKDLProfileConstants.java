package com.disney.hkdlprofile.constants;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public interface HKDLProfileConstants {
    public static final String A2S_AUTH_CODE_JWT = "a2sAuthCodeJwt";
    public static final String BUNDLE_KEY = "ENTRY";
    public static final String BUNDLE_KEY_PROFILE_WEB_VIEW_ENTRY_POINT = "BUNDLE_KEY_PROFILE_WEB_VIEW_ENTRY_POINT";
    public static final String CARD_TYPE_GOLD = "GOLD";
    public static final String CARD_TYPE_PLATINUM = "PLATINUM";
    public static final String CARD_TYPE_SLIVER = "SILVER";
    public static final String DEEPLINK_PARAM_KEY_PASS_ACCT = "passAcct";
    public static final String DEEPLINK_PARAM_KEY_REQUIRE_LOGIN = "requireLogin";
    public static final String DEEPLINK_PARAM_KEY_SKIP_DEMOGRAPHICS = "skipDemographics";
    public static final String DEEPLINK_PARAM_KEY_TRANSACTION_ID = "transactionId";
    public static final String DEEPLINK_PARAM_VALUE_TRUE = "true";
    public static final String DEEPLINK_SUB_FEATURE_20A_DIGITAL_DOWNLOAD = "20aDigitalDownload";
    public static final String DEEPLINK_SUB_FEATURE_ADMISSION_TICKET_UPGRADE = "adtktupSelectTicket";
    public static final String DEEPLINK_SUB_FEATURE_CREATE_ACCOUNT = "createaccount";
    public static final String DEEPLINK_SUB_FEATURE_DPA_MY_PURCHASE = "dpaMyPurchase";
    public static final String DEEPLINK_SUB_FEATURE_LOGIN = "login";
    public static final String DEEPLINK_SUB_FEATURE_LOGIN_SUCCESS = "login-success";
    public static final String DEEPLINK_SUB_FEATURE_MAGIC_ACCESS_CERT_TO_PASS = "magicAccessCertToPass";
    public static final String DEEPLINK_SUB_FEATURE_MAGIC_ACCESS_REGISTRATION = "magicAccessRegistration";
    public static final String DEEPLINK_SUB_FEATURE_MAGIC_ACCESS_TICKET_UPGRADE = "magicAccessTicketUpgrade";
    public static final String DEEPLINK_SUB_FEATURE_MAGIC_ACCESS_VIEW_CARDS = "magicAccess";
    public static final String DEEPLINK_SUB_FEATURE_MY_TICKET = "myTicket";
    public static final String DEEPLINK_SUB_FEATURE_PROFILE = "profile";
    public static final String EMPTY_STRING = "";
    public static final String ENCRYPTION_KEY = "Debug_TAG";
    public static final String ENCRYPTION_SALT = "Debug_TAG";
    public static final Boolean IsGettingSampleData = Boolean.FALSE;
    public static final String LOGIN_PATH = "/login";
    public static final float MAX_BRIGHTNESS = 1.0f;
    public static final int TIMEOUT_60_SECONDS = 60000;
    public static final String WEB_PATH_20A_DIGITAL_DOWNLOAD = "/pages/20a-campaign";
    public static final String WEB_PATH_CHANGE_VISIT_DATE = "/plan/admission-ticket-change-date/select-ticket";
    public static final String WEB_PATH_DPA_MY_PURCHASE = "/plan/dpa/my-purchase";
    public static final String WEB_PATH_MAGIC_ACCESS_CERT_TO_PASS = "/plan/magic-access/cert-to-pass";
    public static final String WEB_PATH_MAGIC_ACCESS_REGISTRATION = "/plan/magic-access/registration/?transactionId=";
    public static final String WEB_PATH_MAGIC_ACCESS_RENEW_REGISTRATION = "/plan/magic-access/registration/?passAcct=";
    public static final String WEB_PATH_MAGIC_ACCESS_UPGRADE_TICKET = "/plan/magic-access/ticketupgrade-store-list";
    public static final String WEB_PATH_MAGIC_ACCESS_VIEW_CARDS = "/profile/magic-access-cards";
    public static final String WEB_PATH_MY_TICKET_VIEW = "/profile/myticket";

    public interface APIConstants {

        public interface ApiResponse {
            public static final String ERROR_STATUS = "ERROR_STATUS";
            public static final String ERROR_STATUS_205 = "ERROR_STATUS_205";
            public static final String ERROR_STATUS_400 = "ERROR_STATUS_400";
            public static final String ERROR_STATUS_502 = "ERROR_STATUS_502";
            public static final String ERROR_STATUS_GET_AVATAR_FAILED = "ERROR_STATUS_GET_AVATAR_FAILED";
            public static final String ERROR_STATUS_GET_CARD_DETAILS = "ERROR_STATUS_GET_CARD_DETAILS";
            public static final String ERROR_STATUS_UNKNOWN = "ERROR_STATUS_UNKNOWN";
            public static final String SUCCESS_STATUS = "SUCCESS_STATUS";
        }

        public interface Cookie {
            public static final String COOKIES_KEY = "Cookie";
            public static final String COOKIES_KEY_HYBRID_NAV_BAR = "use_hybrid_navigation_bar";
            public static final String COOKIES_KEY__P = "__p";
            public static final String HIDE_HYBRID_NAV_BAR = "0";
            public static final String SHOW_HYBRID_NAV_BAR = "1";
        }

        public interface EntryParams {
            public static final String HKDL_CUSTOM_ENTRY = "CUSTOM_ENTRY";
            public static final String HKDL_FORGOTPASSWORD_ENTRY = "FORGOT_PASSWORD";
            public static final String HKDL_HOWTOPLAY_ENTRY = "HOWTOPLAY_ENTRY";
            public static final String HKDL_LOAD_HTML_WEB_ENTRY = "HKDL_LOAD_HTML_WEB_ENTRY";
            public static final String HKDL_LOGIN_ENTRY = "LOGIN";
            public static final String HKDL_MA_CARD_REGISTRATION_ENTRY = "MA_CARD_REGISTRATION";
            public static final String HKDL_PROFILE_ENTRY = "PROFILE";
            public static final String HKDL_REGISTRATION_ENTRY = "REGISTRATION";
        }

        public interface Language {
            public static final String ENGLISH = "en-US";
            public static final String SIMPLIED_CHINESE = "zh-CN";
            public static final String TRANDITIONAL_CHINESE = "zh-TW";
        }

        public interface ServerResponseKey {
            public static final String CREATE_ACCOUNT_AND_REDIRECT = "createAccountAndRedirect";
            public static final String DISNEY_RA_WEB_VIEW_BRIDGE_CLOSE = "disneyRAWebViewBridgeClose";
            public static final String ENABLE_BIOMETRIC_COMMAND_NAME = "enableBiometric";
            public static final String GET_LOGIN_STATUS = "getLoginStatus";
            public static final String LOGIN_AND_REDIRECT = "loginAndRedirect";
            public static final String NEW_BROWSER_POPUP = "newBrowserPopup";
            public static final String ON_CHANGE_PRIMARY_MA_CARD = "onChangePrimaryMACard";
            public static final String ON_TRIGGER_ADJUST_BRIGHTNESS = "onAdjustBrightness";
            public static final String ON_TRIGGER_SCANNER = "onTriggerScanner";
            public static final String ON_TRIGGER_SELFIE_CAMERA = "onTriggerSelfieCamera";
            public static final String OPEN_QR_CODE = "openQrCode";
            public static final String REQUEST_BIOMETRIC_STATUS_COMMAND_NAME = "requestBiometricStatus";
            public static final String REQUEST_SESSION_DATA = "requestSessionData";
            public static final String RETRIEVE_UPDATED_PROFILE = "retrieveUpdatedProfile";
            public static final String SEND_PAGE_TITLE_KEY = "sendPageTitleKey";
        }

        public interface ServerResponseLoginStatus {
            public static final String TOKEN_UPDATE = "Token update";
        }
    }

    public interface BuildVersion {
        public static final String currentBuildVersion = "20200204 2112";
        public static final String currentBuildVersion_MESSAGE = "update api base endpoint";
    }

    public interface PreferenceKey {
        public static final String PREFERENCE_KEY_HAS_PROFILE_DATA_MIGRATION_COMPLETED = "PREFERENCE_KEY_HAS_PROFILE_DATA_MIGRATION_COMPLETED";
        public static final String PREFERENCE_KEY_PROFILE = "PREFERENCE_KEY_PROFILE";
        public static final String PREFERENCE_KEY_PROFILE_A2S_ACCESS_TOKEN = "PREFERENCE_KEY_PROFILE_A2S_ACCESS_TOKEN";
        public static final String PREFERENCE_KEY_PROFILE_HKDL_AVATAR = "PREFERENCE_KEY_PROFILE_HKDL_AVATAR";
        public static final String PREFERENCE_KEY_PROFILE_PORTAL_TOKEN = "PREFERENCE_KEY_PROFILE_PORTAL_TOKEN";
        public static final String PREFERENCE_KEY_PROFILE_USERPROFILE = "PREFERENCE_KEY_PROFILE_USERPROFILE";
    }
}
