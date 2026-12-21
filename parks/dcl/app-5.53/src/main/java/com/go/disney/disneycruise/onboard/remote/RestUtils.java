package com.go.disney.disneycruise.onboard.remote;

import com.go.disney.disneycruise.cache.GuestData;
import com.google.common.base.Strings;
import com.squareup.okhttp.HttpUrl;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class RestUtils {
    private static final String AUTH_TOKEN_PREFIX = "BEARER ";
    private static final String GUEST_ID_PATH_PLACEHOLDER = "{guest-id}";

    private RestUtils() {
    }

    @Deprecated
    public static String getAuthenticatedGuestToken() {
        return getAuthorizationHeaderValue(GuestData.getInstance().getToken());
    }

    public static String getAuthorizationHeaderValue(String guestToken) {
        return AUTH_TOKEN_PREFIX + guestToken;
    }

    @Deprecated
    public static String replaceGuestIdPlaceholderWithActualId(String path) {
        return replaceGuestIdPlaceholderWithActualId(path, String.valueOf(GuestData.getInstance().getGuestId()));
    }

    public static String replaceGuestIdPlaceholderWithActualId(String path, String guestId) {
        if (Strings.isNullOrEmpty(path) || Strings.isNullOrEmpty(guestId)) {
            return null;
        }
        return path.replace(GUEST_ID_PATH_PLACEHOLDER, guestId);
    }

    public static String replaceUrlPlaceholderWithActualValue(String path, String queryParam, String actualValue) {
        if (!Strings.isNullOrEmpty(path) && !Strings.isNullOrEmpty(queryParam)) {
            return path.replace(queryParam, actualValue);
        }
        return "";
    }

    public static String getQueryParamValueFromUrl(String url, String param) {
        HttpUrl httpUrl;
        if (Strings.isNullOrEmpty(url) || (httpUrl = HttpUrl.parse(url)) == null) {
            return null;
        }
        return httpUrl.queryParameter(param);
    }
}
