package com.disney.wdpro.httpclient;

import java.io.IOException;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class UnSuccessStatusException extends IOException {
    private static final long serialVersionUID = 1;
    private final Object error;
    private final String message;
    private final int statusCode;

    public UnSuccessStatusException(int i, String str, Object obj) {
        super(String.format(Locale.US, "(%s) %s", Integer.valueOf(i), str));
        this.statusCode = i;
        this.message = str;
        this.error = obj;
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

    public int getStatusCode() {
        return this.statusCode;
    }

    public String getStatusMessage() {
        return this.message;
    }
}
