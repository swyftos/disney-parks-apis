package com.disney.wdpro.httpclient;

import com.google.common.collect.v0;
import java.net.URL;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class d0<T> {
    private final Integer connectTimeout;
    private final Class<?> errorPayloadClass;
    private final Map<String, String> httpHeaders;
    private final a method;
    private final Integer readTimeout;
    private final Object requestBody;
    private final Class<T> responsePayloadClass;
    private int retryCount;
    private final URL url;

    public enum a {
        GET,
        POST,
        PUT,
        DELETE
    }

    d0(URL url, a aVar, Map<String, String> map, Class<T> cls, Class<?> cls2, Object obj, Integer num, Integer num2) {
        com.google.common.base.p.t(url, "The url cannot be null.");
        com.google.common.base.p.t(aVar, "The method cannot be null.");
        com.google.common.base.p.t(map, "The http headers map cannot be null.");
        com.google.common.base.p.t(cls, "The response payload class cannot be null.");
        this.url = url;
        this.method = aVar;
        this.httpHeaders = v0.o(map);
        this.responsePayloadClass = cls;
        this.errorPayloadClass = cls2;
        this.requestBody = obj;
        this.connectTimeout = num;
        this.readTimeout = num2;
    }

    public Integer a() {
        return this.connectTimeout;
    }

    public Class<?> b() {
        return this.errorPayloadClass;
    }

    public Map<String, String> c() {
        return Collections.unmodifiableMap(this.httpHeaders);
    }

    public a d() {
        return this.method;
    }

    public Integer e() {
        return this.readTimeout;
    }

    Object f() {
        return this.requestBody;
    }

    public Class<T> g() {
        return this.responsePayloadClass;
    }

    public int h() {
        return this.retryCount;
    }

    public URL i() {
        return this.url;
    }

    void j() {
        this.retryCount++;
    }

    public void k(String str, String str2) {
        this.httpHeaders.put(str, str2);
    }
}
