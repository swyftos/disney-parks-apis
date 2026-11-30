package com.disney.wdpro.httpclient;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class Response<T> {
    private final Map<String, List<String>> headers;
    private final T payload;
    private final int statusCode;

    Response(T t, int i, Map<String, List<String>> map) {
        this.payload = t;
        this.statusCode = i;
        this.headers = map;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public T getPayload() {
        return this.payload;
    }

    public List<String> getHeader(String str) {
        return this.headers.get(str);
    }

    public Map<String, List<String>> getHeaders() {
        return this.headers;
    }
}
