package com.disney.wdpro.httpclient;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class Response {
    private final Map<String, List<String>> headers;
    private final Object payload;
    private final int statusCode;

    Response(Object obj, int i, Map map) {
        this.payload = obj;
        this.statusCode = i;
        this.headers = map;
    }

    public List getHeader(String str) {
        return this.headers.get(str);
    }

    public Map getHeaders() {
        return this.headers;
    }

    public Object getPayload() {
        return this.payload;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }
}
