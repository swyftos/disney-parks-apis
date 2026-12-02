package com.disney.wdpro.httpclient;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes4.dex */
public interface RequestInterceptor {
    void intercept(Request<?> request) throws InterceptException;
}
