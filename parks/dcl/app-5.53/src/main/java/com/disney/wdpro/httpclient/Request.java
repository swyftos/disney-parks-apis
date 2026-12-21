package com.disney.wdpro.httpclient;

import com.google.common.base.Preconditions;
import com.google.common.collect.Maps;
import java.net.URL;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public class Request<T> {
    private final Integer connectTimeout;
    private final Class<?> errorPayloadClass;
    private final Map<String, String> httpHeaders;
    private final Method method;
    private final Integer readTimeout;
    private final Object requestBody;
    private final Class<T> responsePayloadClass;
    private int retryCount;
    private final URL url;

    public enum Method {
        GET,
        POST,
        PUT,
        DELETE
    }

    Request(URL url, Method method, Map<String, String> map, Class<T> cls, Class<?> cls2, Object obj, Integer num, Integer num2) {
        Preconditions.checkNotNull(url, "The url cannot be null.");
        Preconditions.checkNotNull(method, "The method cannot be null.");
        Preconditions.checkNotNull(map, "The http headers map cannot be null.");
        Preconditions.checkNotNull(cls, "The response payload class cannot be null.");
        this.url = url;
        this.method = method;
        this.httpHeaders = Maps.newHashMap(map);
        this.responsePayloadClass = cls;
        this.errorPayloadClass = cls2;
        this.requestBody = obj;
        this.connectTimeout = num;
        this.readTimeout = num2;
    }

    Object getRequestBody() {
        return this.requestBody;
    }

    public URL getUrl() {
        return this.url;
    }

    public Method getMethod() {
        return this.method;
    }

    public Map<String, String> getHttpHeaders() {
        return Collections.unmodifiableMap(this.httpHeaders);
    }

    public void putHeader(String str, String str2) {
        this.httpHeaders.put(str, str2);
    }

    public Class<T> getResponsePayloadClass() {
        return this.responsePayloadClass;
    }

    public Class<?> getErrorPayloadClass() {
        return this.errorPayloadClass;
    }

    public int getRetryCount() {
        return this.retryCount;
    }

    public Integer getConnectTimeout() {
        return this.connectTimeout;
    }

    public Integer getReadTimeout() {
        return this.readTimeout;
    }

    void incrementRetryCount() {
        this.retryCount++;
    }
}
