package com.disney.hkdlprofile.constants;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public interface APIConstants {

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
        public static final String DISNEY_RA_WEB_VIEW_BRIDGE_CLOSE = "disneyRAWebViewBridgeClose";
        public static final String GET_LOGIN_STATUS = "getLoginStatus";
        public static final String NEW_BROWSER_POPUP = "newBrowserPopup";
        public static final String RETRIEVE_UPDATED_PROFILE = "retrieveUpdatedProfile";
        public static final String SHOW_SHARE_SHEET = "showShareSheet";
    }

    public interface URLPath {
        public static final String COOKIES_KEY__P = "__p";
    }

    public interface apiResponse {
        public static final String ERROR_STATUS = "ERROR_STATUS";
        public static final String ERROR_STATUS_205 = "ERROR_STATUS_205";
        public static final String ERROR_STATUS_400 = "ERROR_STATUS_400";
        public static final String ERROR_STATUS_502 = "ERROR_STATUS_502";
        public static final String ERROR_STATUS_GET_AVATAR_FAILED = "ERROR_STATUS_GET_AVATAR_FAILED";
        public static final String ERROR_STATUS_GET_CARD_DETAILS = "ERROR_STATUS_GET_CARD_DETAILS";
        public static final String ERROR_STATUS_UNKNOWN = "ERROR_STATUS_UNKNOWN";
        public static final String SUCCESS_STATUS = "SUCCESS_STATUS";
    }

    public interface preferenceKey {
        public static final String PREFERENCE_KEY_PROFILE = "PREFERENCE_KEY_PROFILE";
        public static final String PREFERENCE_KEY_PROFILE_HKDL_AVATAR = "PREFERENCE_KEY_PROFILE_HKDL_AVATAR";
        public static final String PREFERENCE_KEY_PROFILE_IS_LOGIN = "PREFERENCE_KEY_PROFILE_IS_LOGIN";
        public static final String PREFERENCE_KEY_PROFILE_PORTAL_TOKEN = "PREFERENCE_KEY_PROFILE_PORTAL_TOKEN";
        public static final String PREFERENCE_KEY_PROFILE_TOKEN = "PREFERENCE_KEY_PROFILE_TOKEN";
        public static final String PREFERENCE_KEY_PROFILE_USERPROFILE = "PREFERENCE_KEY_PROFILE_USERPROFILE";
    }

    public interface preferenceObjectKey {
    }
}
