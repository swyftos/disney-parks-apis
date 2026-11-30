package com.disney.wdpro.mmdp.api.di;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.mmdp.api.DigitalPass;
import com.disney.wdpro.mmdp.api.DigitalPassImpl;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.R;
import com.disney.wdpro.mmdp.data.di.MmdpPreferences;
import com.disney.wdpro.mmdp.services.MmdpApiClient;
import com.disney.wdpro.mmdp.services.MmdpApiClientImpl;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\bJ\u001d\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0001¢\u0006\u0002\b\u000fJ\u0015\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0001¢\u0006\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/mmdp/api/di/MmdpDigitalPassModule;", "", "<init>", "()V", "provideDigitalPass", "Lcom/disney/wdpro/mmdp/api/DigitalPass;", "digitalPassImpl", "Lcom/disney/wdpro/mmdp/api/DigitalPassImpl;", "provideDigitalPass$mmdp_api_release", "provideMmdpApiClient", "Lcom/disney/wdpro/mmdp/services/MmdpApiClient;", "proxyFactory", "Lcom/disney/wdpro/midichlorian/ProxyFactory;", "apiClient", "Lcom/disney/wdpro/mmdp/services/MmdpApiClientImpl;", "provideMmdpApiClient$mmdp_api_release", "provideMmdpSharedPreferences", "Landroid/content/SharedPreferences;", "context", "Landroid/content/Context;", "provideMmdpSharedPreferences$mmdp_api_release", "mmdp-api_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpDigitalPassModule {
    @Singleton
    @NotNull
    public final DigitalPass provideDigitalPass$mmdp_api_release(@NotNull DigitalPassImpl digitalPassImpl) {
        Intrinsics.checkNotNullParameter(digitalPassImpl, "digitalPassImpl");
        return digitalPassImpl;
    }

    @Singleton
    @NotNull
    public final MmdpApiClient provideMmdpApiClient$mmdp_api_release(@NotNull ProxyFactory proxyFactory, @NotNull MmdpApiClientImpl apiClient) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(apiClient, "apiClient");
        Object objCreateProxy = proxyFactory.createProxy(apiClient);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (MmdpApiClient) objCreateProxy;
    }

    @Singleton
    @MmdpPreferences
    @NotNull
    public final SharedPreferences provideMmdpSharedPreferences$mmdp_api_release(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences(context.getString(R.string.mmdp_shared_preferences), 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }
}
