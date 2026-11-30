package com.disney.wdpro.guestphotolib.services;

import android.accounts.AuthenticatorException;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import javax.inject.Inject;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class GuestImageHttpClient extends OkHttpClient {
    private static final String TOKEN_BEARER = "BEARER ";
    private AuthenticationManager authManager;
    private String authenticationType = "com.disney.wdpro.android.mdx.guest";
    public Interceptor imageInterceptor = new ImageInterceptor();
    private String requesterSwid;

    class ImageInterceptor implements Interceptor {
        ImageInterceptor() {
        }

        @Override // okhttp3.Interceptor
        public Response intercept(Interceptor.Chain chain) throws IOException {
            return GuestImageHttpClient.this.processRequestAndResponse(chain);
        }
    }

    @Inject
    public GuestImageHttpClient(AuthenticationManager authenticationManager) {
        this.authManager = authenticationManager;
        this.requesterSwid = authenticationManager.getUserSwid();
    }

    private String getToken() {
        try {
            return this.authManager.getAuthToken(this.authenticationType, this.requesterSwid);
        } catch (AuthenticatorException e) {
            ExceptionHandler.authenticator(e).handleException();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Response processRequestAndResponse(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        return chain.proceed(request.newBuilder().header(HttpHeaders.AUTHORIZATION, TOKEN_BEARER.concat(getToken())).method(request.method(), request.body()).build());
    }
}
