package com.disney.wdpro.httpclient;

import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class UnSuccessStatusException extends IOException {
    private static final long serialVersionUID = 1;
    private final Object error;
    private Map<String, List<String>> headers;
    private final String message;
    private final int statusCode;

    public UnSuccessStatusException(int i, String str, Object obj, Map<String, List<String>> map) {
        super(String.format(Locale.US, "(%s) %s", Integer.valueOf(i), str));
        this.statusCode = i;
        this.message = str;
        this.error = obj;
        this.headers = map;
    }

    public UnSuccessStatusException(int i, String str, Object obj) {
        this(i, str, obj, null);
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public String getStatusMessage() {
        return this.message;
    }

    @Deprecated
    public ServerError getError() {
        Object obj = this.error;
        if (obj instanceof ServerError) {
            return (ServerError) obj;
        }
        return null;
    }

    public <T> T getServiceError() {
        return (T) this.error;
    }

    public Map<String, List<String>> getHeaders() {
        return this.headers;
    }
}
