package com.disney.wdpro.ma.das.services.di;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.httpclient.OptionalTypeAdapterFactory;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.j;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.ma.das.services.adapters.LocalDateTimeTypeAdapter;
import com.disney.wdpro.ma.das.services.adapters.LocalDateTypeAdapter;
import com.disney.wdpro.ma.das.services.adapters.LocalTimeTypeAdapter;
import com.disney.wdpro.ma.das.services.client.DasVasApiClient;
import com.disney.wdpro.ma.das.services.client.DasVasApiClientImpl;
import com.disney.wdpro.ma.das.services.environments.FdsEnvironment;
import com.disney.wdpro.ma.das.services.environments.FdsEnvironmentKt;
import com.disney.wdpro.ma.services.commons.DeviceTime;
import com.disney.wdpro.ma.services.di.AuthInterceptorProvider;
import com.disney.wdpro.ma.services.di.MAHeaderProvider;
import com.disney.wdpro.ma.services.di.MAVASSimpleHeaderProvider;
import com.disney.wdpro.ma_auth.DisneyMagicAccessAuthProvider;
import com.google.gson.GsonBuilder;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0017\u001a\u00020\f2\b\b\u0001\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/das/services/di/FdsServicesModule;", "", "<init>", "()V", "Lcom/disney/wdpro/httpclient/l;", "httpApiClient", "Lcom/disney/wdpro/ma/das/services/environments/FdsEnvironment;", "environment", "Lcom/disney/wdpro/ma/services/commons/DeviceTime;", "deviceTime", "Lcom/disney/wdpro/ma/services/di/AuthInterceptorProvider;", "authInterceptorProvider", "Lcom/disney/wdpro/ma/services/di/MAHeaderProvider;", "headerProvider", "Lcom/disney/wdpro/ma/das/services/client/DasVasApiClient;", "providesFdsVasApiClient", "(Lcom/disney/wdpro/httpclient/l;Lcom/disney/wdpro/ma/das/services/environments/FdsEnvironment;Lcom/disney/wdpro/ma/services/commons/DeviceTime;Lcom/disney/wdpro/ma/services/di/AuthInterceptorProvider;Lcom/disney/wdpro/ma/services/di/MAHeaderProvider;)Lcom/disney/wdpro/ma/das/services/client/DasVasApiClient;", "Lcom/disney/wdpro/ma_auth/DisneyMagicAccessAuthProvider;", "guestSwidProvider", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "provideMAHeaderProvider$ma_das_services_release", "(Lcom/disney/wdpro/ma_auth/DisneyMagicAccessAuthProvider;Lcom/disney/wdpro/commons/n;)Lcom/disney/wdpro/ma/services/di/MAHeaderProvider;", "provideMAHeaderProvider", "ma-das-services_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public final class FdsServicesModule {
    @DasServiceHeaderProvider
    @NotNull
    public final MAHeaderProvider provideMAHeaderProvider$ma_das_services_release(@DasGuestAuth @NotNull final DisneyMagicAccessAuthProvider guestSwidProvider, @NotNull n parkAppConfiguration) {
        Intrinsics.checkNotNullParameter(guestSwidProvider, "guestSwidProvider");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        String strF = parkAppConfiguration.f();
        Intrinsics.checkNotNullExpressionValue(strF, "getAppVersionName(...)");
        return new MAVASSimpleHeaderProvider("EA_ANDROID_UI", strF, new Function0() { // from class: xy.a
            public final Object invoke() {
                return guestSwidProvider.getGuestSwid();
            }
        });
    }

    @Singleton
    @NotNull
    public final DasVasApiClient providesFdsVasApiClient(@NotNull l httpApiClient, @NotNull FdsEnvironment environment, @NotNull DeviceTime deviceTime, @NotNull AuthInterceptorProvider authInterceptorProvider, @DasServiceHeaderProvider @NotNull MAHeaderProvider headerProvider) {
        Intrinsics.checkNotNullParameter(httpApiClient, "httpApiClient");
        Intrinsics.checkNotNullParameter(environment, "environment");
        Intrinsics.checkNotNullParameter(deviceTime, "deviceTime");
        Intrinsics.checkNotNullParameter(authInterceptorProvider, "authInterceptorProvider");
        Intrinsics.checkNotNullParameter(headerProvider, "headerProvider");
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapterFactory(new OptionalTypeAdapterFactory());
        gsonBuilder.registerTypeAdapter(LocalDateTime.class, new LocalDateTimeTypeAdapter().nullSafe());
        gsonBuilder.registerTypeAdapter(LocalDate.class, new LocalDateTypeAdapter().nullSafe());
        gsonBuilder.registerTypeAdapter(LocalTime.class, new LocalTimeTypeAdapter().nullSafe());
        j.b bVar = new j.b(gsonBuilder);
        return new DasVasApiClientImpl(httpApiClient, FdsEnvironmentKt.toMAServiceEnvironment(environment), new h.a(gsonBuilder), bVar, deviceTime, authInterceptorProvider, headerProvider, null, 128, null);
    }
}
