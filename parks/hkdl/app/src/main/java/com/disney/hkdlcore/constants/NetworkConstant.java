package com.disney.hkdlcore.constants;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/hkdlcore/constants/NetworkConstant;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "HEADER_USER_AGENT", C4Constants.LogDomain.DEFAULT, "HEADER_VALUE_USER_AGENT", "HEADER_CONVERSATION_ID", "HEADER_SERVICE_TOKEN", "HEADER_IF_MODIFIED_SINCE", "HEADER_LAST_MODIFIED", "COOKIES_KEY", "SET_COOKIE_HEADER", "COOKIES_KEY__P", "ERROR_AUTHORIZATION_FAILED", "ERROR_DOWNSTREAM_AUTHENTICATION_FAILED", "ERROR_DOWNSTREAM_AUTHORIZATION_FAILED", "HTTP_STATUS_CODE_UNAUTHORIZED", C4Constants.LogDomain.DEFAULT, "HTTP_STATUS_CODE_FORBIDDEN", "HTTP_STATUS_CODE_NOT_FOUND", "HTTP_STATUS_CODE_NOT_MODIFIED", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class NetworkConstant {
    public static final int $stable = 0;
    public static final String COOKIES_KEY = "KEY_HKDL_APP_COOKIES";
    public static final String COOKIES_KEY__P = "__p";
    public static final String ERROR_AUTHORIZATION_FAILED = "AUTHORIZATION_FAILED";
    public static final String ERROR_DOWNSTREAM_AUTHENTICATION_FAILED = "DOWNSTREAM_AUTHENTICATION_FAILED";
    public static final String ERROR_DOWNSTREAM_AUTHORIZATION_FAILED = "DOWNSTREAM_AUTHORIZATION_FAILED";
    public static final String HEADER_CONVERSATION_ID = "x-disney-conversation-id";
    public static final String HEADER_IF_MODIFIED_SINCE = "If-Modified-Since";
    public static final String HEADER_LAST_MODIFIED = "Last-Modified";
    public static final String HEADER_SERVICE_TOKEN = "x-service-token";
    public static final String HEADER_USER_AGENT = "User-Agent";
    public static final String HEADER_VALUE_USER_AGENT = "DisneyRAWebView/Android";
    public static final int HTTP_STATUS_CODE_FORBIDDEN = 403;
    public static final int HTTP_STATUS_CODE_NOT_FOUND = 404;
    public static final int HTTP_STATUS_CODE_NOT_MODIFIED = 304;
    public static final int HTTP_STATUS_CODE_UNAUTHORIZED = 401;
    public static final NetworkConstant INSTANCE = new NetworkConstant();
    public static final String SET_COOKIE_HEADER = "Set-Cookie";

    private NetworkConstant() {
    }
}
