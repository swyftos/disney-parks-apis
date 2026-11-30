package com.disney.wdpro.httpclient;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface RequestInterceptor {
    void intercept(Request<?> request) throws InterceptException;
}
