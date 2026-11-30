package com.disney.wdpro.httpclient;

import com.google.common.base.Preconditions;
import com.google.common.collect.Maps;
import java.net.URL;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class Request {
    private final Integer connectTimeout;
    private final Class<?> errorPayloadClass;
    private final Map<String, String> httpHeaders;
    private final Method method;
    private final Integer readTimeout;
    private final Object requestBody;
    private final Class<Object> responsePayloadClass;
    private int retryCount;
    private final URL url;

    public enum Method {
        GET,
        POST,
        PUT,
        DELETE
    }

    Request(URL url, Method method, Map map, Class cls, Class cls2, Object obj, Integer num, Integer num2) {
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

    public Integer getConnectTimeout() {
        return this.connectTimeout;
    }

    public Class getErrorPayloadClass() {
        return this.errorPayloadClass;
    }

    public Map getHttpHeaders() {
        return Collections.unmodifiableMap(this.httpHeaders);
    }

    public Method getMethod() {
        return this.method;
    }

    public Integer getReadTimeout() {
        return this.readTimeout;
    }

    Object getRequestBody() {
        return this.requestBody;
    }

    public Class getResponsePayloadClass() {
        return this.responsePayloadClass;
    }

    public int getRetryCount() {
        return this.retryCount;
    }

    public URL getUrl() {
        return this.url;
    }

    void incrementRetryCount() {
        this.retryCount++;
    }

    public void putHeader(String str, String str2) {
        this.httpHeaders.put(str, str2);
    }
}
