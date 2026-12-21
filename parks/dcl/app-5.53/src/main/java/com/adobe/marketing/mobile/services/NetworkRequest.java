package com.adobe.marketing.mobile.services;

import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class NetworkRequest {
    private final byte[] body;
    private final int connectTimeout;
    private final Map<String, String> headers;
    private final HttpMethod method;
    private final int readTimeout;
    private final String url;

    public NetworkRequest(String str, HttpMethod httpMethod, byte[] bArr, Map<String, String> map, int i, int i2) {
        this.method = httpMethod;
        this.body = bArr;
        this.url = str;
        this.headers = map;
        this.connectTimeout = i;
        this.readTimeout = i2;
    }

    public String getUrl() {
        return this.url;
    }

    public HttpMethod getMethod() {
        return this.method;
    }

    public byte[] getBody() {
        return this.body;
    }

    public Map<String, String> getHeaders() {
        return this.headers;
    }

    public int getConnectTimeout() {
        return this.connectTimeout;
    }

    public int getReadTimeout() {
        return this.readTimeout;
    }
}
