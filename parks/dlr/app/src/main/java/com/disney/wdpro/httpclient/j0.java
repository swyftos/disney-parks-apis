package com.disney.wdpro.httpclient;

import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class j0 extends IOException {
    private static final long serialVersionUID = 1;
    private final Object error;
    private Map<String, List<String>> headers;
    private final String message;
    private final int statusCode;

    public j0(int i, String str, Object obj, Map<String, List<String>> map) {
        super(String.format(Locale.US, "(%s) %s", Integer.valueOf(i), str));
        this.statusCode = i;
        this.message = str;
        this.error = obj;
        this.headers = map;
    }

    @Deprecated
    public i0 getError() {
        Object obj = this.error;
        if (obj instanceof i0) {
            return (i0) obj;
        }
        return null;
    }

    public Map<String, List<String>> getHeaders() {
        return this.headers;
    }

    public <T> T getServiceError() {
        return (T) this.error;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public String getStatusMessage() {
        return this.message;
    }

    public j0(int i, String str, Object obj) {
        this(i, str, obj, null);
    }
}
