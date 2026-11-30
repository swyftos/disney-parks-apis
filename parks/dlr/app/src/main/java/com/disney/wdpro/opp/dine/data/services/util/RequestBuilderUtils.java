package com.disney.wdpro.opp.dine.data.services.util;

import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.l;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class RequestBuilderUtils {
    private RequestBuilderUtils() {
    }

    public static <T> l.d<T> setupMooRequestBuilder(l.d<T> dVar, h.a aVar, String str) {
        return setupRequestBuilder(dVar, aVar).x(new OppMooRequestInterceptor(str));
    }

    public static <T> l.d<T> setupRequestBuilder(l.d<T> dVar, h.a aVar) {
        return dVar.m().y(aVar).d();
    }

    public static <T> l.d<T> setupRequestBuilderWithRequestIDInterceptor(l.d<T> dVar, h.a aVar) {
        return setupRequestBuilder(dVar, aVar).x(new OppDineRequestIDInterceptor());
    }
}
