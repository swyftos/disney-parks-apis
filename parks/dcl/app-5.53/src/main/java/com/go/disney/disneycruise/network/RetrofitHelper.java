package com.go.disney.disneycruise.network;

import android.content.Context;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.network.interceptors.AppVersionHeaderRequestInterceptor;
import com.go.disney.disneycruise.network.interceptors.CacheControlInterceptor;
import com.go.disney.disneycruise.network.interceptors.DeviceTypeHeaderRequestInterceptor;
import com.go.disney.disneycruise.network.interceptors.FailureInterceptor;
import com.go.disney.disneycruise.network.interceptors.IfNoneMatchStrippingInterceptor;
import com.go.disney.disneycruise.network.interceptors.ResponseErrorInterceptor;
import com.go.disney.disneycruise.network.interceptors.RetryInterceptor;
import com.go.disney.disneycruise.network.interceptors.ShipValidationInterceptor;
import com.go.disney.disneycruise.network.interceptors.SystemDateOverrideInterceptor;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.google.gson.GsonBuilder;
import com.google.gson.ToNumberPolicy;
import java.io.File;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import okhttp3.Cache;
import okhttp3.ConnectionPool;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Singleton
public class RetrofitHelper {
    private final NetworkConnectionHelper connectionHelper;
    private final GtmConfig gtmConfig;
    private final IfNoneMatchStrippingInterceptor ifNoneMatchStrippingInterceptor = new IfNoneMatchStrippingInterceptor();
    private final NetworkPreferences networkPreferences;
    private final Cache okHttpCache;
    private final ParkAppConfiguration parkAppConfiguration;
    private final ProxyConfigurations proxyConfigurations;
    private final List<Interceptor> requestIdentifiersInterceptors;
    private final ResponseErrorInterceptor responseErrorInterceptor;
    private final ShipValidationInterceptor shipValidationInterceptor;

    @Inject
    public RetrofitHelper(ParkAppConfiguration parkAppConfiguration, GtmConfig gtmConfig, @Named("retrofitCache") Cache cache, NetworkConnectionHelper networkConnectionHelper, ProxyConfigurations proxyConfigurations, NetworkPreferences networkPreferences, @Named("dclRequestInterceptors") List<Interceptor> list, ResponseErrorInterceptor responseErrorInterceptor, ShipValidationInterceptor shipValidationInterceptor) {
        this.parkAppConfiguration = parkAppConfiguration;
        this.gtmConfig = gtmConfig;
        this.okHttpCache = cache;
        this.connectionHelper = networkConnectionHelper;
        this.proxyConfigurations = proxyConfigurations;
        this.networkPreferences = networkPreferences;
        this.requestIdentifiersInterceptors = list;
        this.responseErrorInterceptor = responseErrorInterceptor;
        this.shipValidationInterceptor = shipValidationInterceptor;
    }

    public <T> T createService(Class<T> cls) {
        return (T) createService(cls, false, true, true);
    }

    public <T> T createService(Class<T> cls, boolean z, boolean z2, boolean z3) {
        return (T) createService(this.gtmConfig.getBaseUrl(), cls, z, z2, z3);
    }

    public <T> T createService(String str, Class<T> cls) {
        return (T) createService(str, cls, false, true, true);
    }

    public <T> T createService(String str, Class<T> cls, boolean z) {
        return (T) createService(str, cls, false, true, z);
    }

    public <T> T createService(String str, Class<T> cls, boolean z, boolean z2, boolean z3) {
        return (T) buildRetrofit(str, buildOkHttpClient(this.parkAppConfiguration, this.gtmConfig, this.okHttpCache, this.connectionHelper, this.proxyConfigurations, this.networkPreferences, z2 ? this.requestIdentifiersInterceptors : null, z, this.responseErrorInterceptor, z3 ? this.shipValidationInterceptor : null, this.ifNoneMatchStrippingInterceptor)).create(cls);
    }

    public static <T> T createBasicService(String str, Class<T> cls) {
        return (T) new Retrofit.Builder().addConverterFactory(GsonConverterFactory.create()).baseUrl(str).build().create(cls);
    }

    public static Cache getCache(Context context) {
        return new Cache(new File(context.getCacheDir(), "http-cache"), 10485760L);
    }

    public void enableIfNoneMatchStrippingInterceptor() {
        this.ifNoneMatchStrippingInterceptor.enable();
    }

    public void disableIfNoneMatchStrippingInterceptor() {
        this.ifNoneMatchStrippingInterceptor.disable();
    }

    public boolean isIfNoneMatchSuppressed() {
        return this.ifNoneMatchStrippingInterceptor.getIsEnabled();
    }

    private static void configureProxy(final OkHttpClient.Builder builder, final ProxyConfigurations proxyConfigurations) {
        if (proxyConfigurations == null || !proxyConfigurations.isProxyEnable()) {
            return;
        }
        new Thread(new Runnable() { // from class: com.go.disney.disneycruise.network.RetrofitHelper$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                OkHttpClient.Builder builder2 = builder;
                ProxyConfigurations proxyConfigurations2 = proxyConfigurations;
                builder2.proxy(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(proxyConfigurations2.getProxyIP(), proxyConfigurations2.getProxyPort())));
            }
        }).start();
    }

    private static void addAllTrustingSSLCertificate(OkHttpClient.Builder builder) {
        try {
            TrustManager[] trustManagerArr = {new X509TrustManager() { // from class: com.go.disney.disneycruise.network.RetrofitHelper.1
                @Override // javax.net.ssl.X509TrustManager
                public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
                }

                @Override // javax.net.ssl.X509TrustManager
                public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
                }

                @Override // javax.net.ssl.X509TrustManager
                public X509Certificate[] getAcceptedIssuers() {
                    return new X509Certificate[0];
                }
            }};
            SSLContext sSLContext = SSLContext.getInstance("SSL");
            sSLContext.init(null, trustManagerArr, new SecureRandom());
            builder.sslSocketFactory(sSLContext.getSocketFactory(), (X509TrustManager) trustManagerArr[0]);
            builder.hostnameVerifier(new HostnameVerifier() { // from class: com.go.disney.disneycruise.network.RetrofitHelper$$ExternalSyntheticLambda0
                @Override // javax.net.ssl.HostnameVerifier
                public final boolean verify(String str, SSLSession sSLSession) {
                    return RetrofitHelper.$r8$lambda$XDqFzuz0Lt_BRRsE1vg4BkCkqF4(str, sSLSession);
                }
            });
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static /* synthetic */ boolean $r8$lambda$XDqFzuz0Lt_BRRsE1vg4BkCkqF4(String str, SSLSession sSLSession) {
        return true;
    }

    private static OkHttpClient buildOkHttpClient(ParkAppConfiguration parkAppConfiguration, GtmConfig gtmConfig, Cache cache, NetworkConnectionHelper networkConnectionHelper, ProxyConfigurations proxyConfigurations, NetworkPreferences networkPreferences, List<Interceptor> list, boolean z, ResponseErrorInterceptor responseErrorInterceptor, ShipValidationInterceptor shipValidationInterceptor, IfNoneMatchStrippingInterceptor ifNoneMatchStrippingInterceptor) {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        long httpRequestConnectionTimeout = gtmConfig.getHttpRequestConnectionTimeout();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        OkHttpClient.Builder builderAddNetworkInterceptor = builder.connectTimeout(httpRequestConnectionTimeout, timeUnit).readTimeout(gtmConfig.getHttpRequestConnectionTimeout(), timeUnit).writeTimeout(gtmConfig.getHttpRequestConnectionTimeout(), timeUnit).connectionPool(new ConnectionPool(0, 1L, TimeUnit.NANOSECONDS)).cache(cache).followRedirects(false).followSslRedirects(false).addInterceptor(new CacheControlInterceptor(networkConnectionHelper)).addInterceptor(responseErrorInterceptor).addInterceptor(new RetryInterceptor((int) gtmConfig.getHttpRequestRetryAttempts(), gtmConfig.getHttpRequestRetryDelay())).addInterceptor(new FailureInterceptor(networkPreferences)).addInterceptor(new DeviceTypeHeaderRequestInterceptor()).addNetworkInterceptor(ifNoneMatchStrippingInterceptor);
        if (gtmConfig.isSystemDateOverride() && !z) {
            builderAddNetworkInterceptor.addInterceptor(new SystemDateOverrideInterceptor(gtmConfig.getOverriddenSystemDate()));
        }
        if (list != null) {
            Iterator<Interceptor> it = list.iterator();
            while (it.hasNext()) {
                builderAddNetworkInterceptor.addInterceptor(it.next());
            }
        }
        if (shipValidationInterceptor != null) {
            builderAddNetworkInterceptor.addInterceptor(shipValidationInterceptor);
        }
        configureProxy(builderAddNetworkInterceptor, proxyConfigurations);
        if (parkAppConfiguration != null) {
            builderAddNetworkInterceptor.addInterceptor(new AppVersionHeaderRequestInterceptor(parkAppConfiguration.getAppVersionName()));
            if (!parkAppConfiguration.isRelease()) {
                addAllTrustingSSLCertificate(builderAddNetworkInterceptor);
            }
        }
        return builderAddNetworkInterceptor.build();
    }

    private static Retrofit buildRetrofit(String str, OkHttpClient okHttpClient) {
        return new Retrofit.Builder().baseUrl(str).addConverterFactory(GsonConverterFactory.create(new GsonBuilder().setLenient().setDateFormat("yyyy-MM-dd'T'HH:mm:ss").setObjectToNumberStrategy(ToNumberPolicy.LONG_OR_DOUBLE).create())).client(okHttpClient).build();
    }
}
