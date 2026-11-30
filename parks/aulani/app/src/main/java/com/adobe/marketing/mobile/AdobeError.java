package com.adobe.marketing.mobile;

import java.io.Serializable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class AdobeError implements Serializable {
    private static final long serialVersionUID = 1;
    private final int errorCode;
    private final String errorName;
    public static final AdobeError UNEXPECTED_ERROR = new AdobeError("general.unexpected", 0);
    public static final AdobeError CALLBACK_TIMEOUT = new AdobeError("general.callback.timeout", 1);
    public static final AdobeError CALLBACK_NULL = new AdobeError("general.callback.null", 2);
    public static final AdobeError SERVER_ERROR = new AdobeError("general.server.error", 4);
    public static final AdobeError NETWORK_ERROR = new AdobeError("general.network.error", 5);
    public static final AdobeError INVALID_REQUEST = new AdobeError("general.request.invalid", 6);
    public static final AdobeError INVALID_RESPONSE = new AdobeError("general.response.invalid", 7);
    public static final AdobeError DATABASE_ERROR = new AdobeError("general.database.error", 8);
    public static final AdobeError EXTENSION_NOT_INITIALIZED = new AdobeError("general.extension.not.initialized", 11);

    protected AdobeError(String str, int i) {
        this.errorName = str;
        this.errorCode = i;
    }

    public String getErrorName() {
        return this.errorName;
    }

    public int getErrorCode() {
        return this.errorCode;
    }
}
