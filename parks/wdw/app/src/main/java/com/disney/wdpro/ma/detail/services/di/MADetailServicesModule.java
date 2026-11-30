package com.disney.wdpro.ma.detail.services.di;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.httpclient.OptionalTypeAdapterFactory;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.j;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.ma.detail.services.client.MADetailVASApiClient;
import com.disney.wdpro.ma.detail.services.client.MADetailVASApiClientImpl;
import com.disney.wdpro.ma.detail.services.environment.MADetailEnvironment;
import com.disney.wdpro.ma.services.commons.DeviceTime;
import com.disney.wdpro.ma.services.di.AuthInterceptorProvider;
import com.disney.wdpro.ma.services.di.MAHeaderProvider;
import com.disney.wdpro.ma.services.di.MAVASSimpleHeaderProvider;
import com.disney.wdpro.ma.services.environment.MAServicesEnvironment;
import com.google.gson.GsonBuilder;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ?\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/detail/services/di/MADetailServicesModule;", "", "<init>", "()V", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/ma/services/di/MAHeaderProvider;", "getMAHeaderProvider", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/commons/n;)Lcom/disney/wdpro/ma/services/di/MAHeaderProvider;", "Lcom/disney/wdpro/httpclient/l;", "httpApiClient", "Lcom/disney/wdpro/ma/detail/services/environment/MADetailEnvironment;", "environment", "Lcom/disney/wdpro/ma/services/commons/DeviceTime;", "deviceTime", "Lcom/disney/wdpro/ma/services/di/AuthInterceptorProvider;", "interceptorProvider", "Lcom/disney/wdpro/ma/detail/services/client/MADetailVASApiClient;", "providesDetailServicesApiClient", "(Lcom/disney/wdpro/httpclient/l;Lcom/disney/wdpro/ma/detail/services/environment/MADetailEnvironment;Lcom/disney/wdpro/ma/services/commons/DeviceTime;Lcom/disney/wdpro/ma/services/di/AuthInterceptorProvider;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/commons/n;)Lcom/disney/wdpro/ma/detail/services/client/MADetailVASApiClient;", "ma-detail-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MADetailServicesModule {
    private final MAHeaderProvider getMAHeaderProvider(final AuthenticationManager authenticationManager, n parkAppConfiguration) {
        String strF = parkAppConfiguration.f();
        Intrinsics.checkNotNullExpressionValue(strF, "getAppVersionName(...)");
        return new MAVASSimpleHeaderProvider("EA_ANDROID_UI", strF, new Function0() { // from class: com.disney.wdpro.ma.detail.services.di.a
            public final Object invoke() {
                return authenticationManager.getUserSwid();
            }
        });
    }

    @Singleton
    @NotNull
    public final MADetailVASApiClient providesDetailServicesApiClient(@NotNull l httpApiClient, @NotNull final MADetailEnvironment environment, @NotNull DeviceTime deviceTime, @NotNull AuthInterceptorProvider interceptorProvider, @NotNull AuthenticationManager authenticationManager, @NotNull n parkAppConfiguration) {
        Intrinsics.checkNotNullParameter(httpApiClient, "httpApiClient");
        Intrinsics.checkNotNullParameter(environment, "environment");
        Intrinsics.checkNotNullParameter(deviceTime, "deviceTime");
        Intrinsics.checkNotNullParameter(interceptorProvider, "interceptorProvider");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapterFactory(new OptionalTypeAdapterFactory());
        j.b bVar = new j.b(gsonBuilder);
        return new MADetailVASApiClientImpl(httpApiClient, new MAServicesEnvironment() { // from class: com.disney.wdpro.ma.detail.services.di.MADetailServicesModule.providesDetailServicesApiClient.1
            public String getMAServicesBaseUrl() {
                return environment.getMagicAccessDetailBaseUrl();
            }
        }, new h.a(gsonBuilder), bVar, deviceTime, interceptorProvider, getMAHeaderProvider(authenticationManager, parkAppConfiguration), null, 128, null);
    }
}
