package com.disney.wdpro.httpclient;

import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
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

    public int getStatusCode() {
        return this.statusCode;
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
}
