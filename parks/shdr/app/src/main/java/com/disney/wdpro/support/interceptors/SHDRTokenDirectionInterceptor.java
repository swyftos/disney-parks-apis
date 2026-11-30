package com.disney.wdpro.support.interceptors;

import com.disney.wdpro.httpclient.InterceptException;
import com.disney.wdpro.httpclient.Request;
import com.disney.wdpro.httpclient.RequestInterceptor;
import com.disney.wdpro.httpclient.Response;
import com.disney.wdpro.httpclient.ResponseInterceptor;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class SHDRTokenDirectionInterceptor implements RequestInterceptor, ResponseInterceptor {
    private static final String DISNEY_INTERNAL_SHDR_APIM_KEY = "X-Disney-Internal-SHDR-APIM";

    @Override // com.disney.wdpro.httpclient.RequestInterceptor
    public void intercept(Request request) throws InterceptException {
        request.putHeader(DISNEY_INTERNAL_SHDR_APIM_KEY, "true");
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
