package com.disney.wdpro.facility.interceptors;

import com.disney.wdpro.commons.i18n.DisneyLocale;
import com.disney.wdpro.httpclient.InterceptException;
import com.disney.wdpro.httpclient.Interceptor;
import com.disney.wdpro.httpclient.Request;
import com.disney.wdpro.httpclient.Response;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class AcceptLanguageInterceptor implements Interceptor {
    private final DisneyLocale locale;

    @Override // com.disney.wdpro.httpclient.ResponseInterceptor
    public void intercept(Response<?> response) throws InterceptException {
    }

    @Override // com.disney.wdpro.httpclient.ResponseInterceptor
    public boolean interceptResponse(int i) {
        return false;
    }

    @Override // com.disney.wdpro.httpclient.ResponseInterceptor
    public boolean shouldRetryRequest() {
        return false;
    }

    public AcceptLanguageInterceptor(DisneyLocale disneyLocale) {
        this.locale = disneyLocale;
    }

    @Override // com.disney.wdpro.httpclient.RequestInterceptor
    public void intercept(Request<?> request) throws InterceptException {
        request.putHeader("Accept-Language", this.locale.getLanguage());
    }
}
