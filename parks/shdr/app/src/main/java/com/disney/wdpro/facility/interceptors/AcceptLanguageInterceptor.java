package com.disney.wdpro.facility.interceptors;

import com.disney.wdpro.facility.i18n.DisneyLocale;
import com.disney.wdpro.httpclient.InterceptException;
import com.disney.wdpro.httpclient.Request;
import com.disney.wdpro.httpclient.RequestInterceptor;
import com.disney.wdpro.httpclient.Response;
import com.disney.wdpro.httpclient.ResponseInterceptor;
import com.google.common.net.HttpHeaders;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class AcceptLanguageInterceptor implements RequestInterceptor, ResponseInterceptor {
    private final DisneyLocale locale;

    public AcceptLanguageInterceptor(DisneyLocale disneyLocale) {
        this.locale = disneyLocale;
    }

    @Override // com.disney.wdpro.httpclient.RequestInterceptor
    public void intercept(Request request) throws InterceptException {
        request.putHeader(HttpHeaders.ACCEPT_LANGUAGE, this.locale.getLanguage());
    }

    @Override // com.disney.wdpro.httpclient.ResponseInterceptor
    public void intercept(Response response) throws InterceptException {
    }

    @Override // com.disney.wdpro.httpclient.ResponseInterceptor
    public boolean interceptResponse(int i) {
        return false;
    }

    @Override // com.disney.wdpro.httpclient.ResponseInterceptor
    public boolean shouldRetryRequest() {
        return false;
    }
}
