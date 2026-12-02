package com.disney.messaging.mobile.android.lib.webService.authz;

import com.disney.messaging.mobile.android.lib.config.SettingsProvider;
import com.google.gson.GsonBuilder;
import java.util.Collections;
import okhttp3.ConnectionSpec;
import okhttp3.OkHttpClient;
import okhttp3.TlsVersion;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class AuthZWebServiceFactory {
    private AuthZWebService authZWebService;
    private final Retrofit retrofit;

    public AuthZWebServiceFactory(SettingsProvider settingsProvider) {
        this.retrofit = new Retrofit.Builder().baseUrl(settingsProvider.getAuthzEndpoint()).addConverterFactory(GsonConverterFactory.create(new GsonBuilder().create())).client(new OkHttpClient.Builder().connectionSpecs(Collections.singletonList(new ConnectionSpec.Builder(ConnectionSpec.MODERN_TLS).tlsVersions(new TlsVersion[]{TlsVersion.TLS_1_2}).build())).build()).build();
    }

    public AuthZWebService getAuthZWebService() {
        if (this.authZWebService == null) {
            this.authZWebService = (AuthZWebService) this.retrofit.create(AuthZWebService.class);
        }
        return this.authZWebService;
    }
}
