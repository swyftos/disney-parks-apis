package com.disney.wdpro.mblecore.di;

import android.bluetooth.BluetoothManager;
import android.content.Context;
import com.disney.wdpro.mblecore.api.UrlBuilder;
import com.disney.wdpro.mblecore.api.UrlBuilderImpl;
import com.disney.wdpro.mblecore.api.VmmsApiClient;
import com.disney.wdpro.mblecore.api.VmmsApiClientImpl;
import com.disney.wdpro.mblecore.api.VmmsManager;
import com.disney.wdpro.mblecore.api.VmmsManagerImpl;
import com.disney.wdpro.mblecore.common.MbleCoreEnvironment;
import com.disney.wdpro.mblecore.common.MbleCoreFeatureConfig;
import com.disney.wdpro.mblecore.common.MbleCoreLogger;
import com.disney.wdpro.mblecore.common.MbleCoreToggles;
import com.disney.wdpro.mblecore.common.MbleUserInfo;
import com.disney.wdpro.mblecore.data.MbleTokenManager;
import com.disney.wdpro.mblecore.data.MbleTokenManagerImpl;
import com.disney.wdpro.mblecore.data.manager.MbleDataManager;
import com.disney.wdpro.mblecore.data.manager.MbleDataManagerImpl;
import com.disney.wdpro.mblecore.events.MbleEventPoster;
import com.disney.wdpro.mblecore.events.MbleEventPosterImpl;
import com.disney.wdpro.mblecore.manager.MbleAdvertisingManager;
import com.disney.wdpro.mblecore.manager.MbleAdvertisingManagerImpl;
import com.disney.wdpro.mblecore.manager.MbleCoreManager;
import com.disney.wdpro.mblecore.manager.MbleCoreManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MbleCoreModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u000fH\u0007J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u0012H\u0007J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\u0017H\u0007J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\u001aH\u0007J\u0015\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u000b\u001a\u00020\u001dH\u0001¢\u0006\u0002\b\u001eJ\u001d\u0010\u001f\u001a\u00020 2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020!H\u0001¢\u0006\u0002\b\"J\u001d\u0010#\u001a\u00020$2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020%H\u0001¢\u0006\u0002\b&J\u0010\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0007J\u0010\u0010+\u001a\u00020,2\u0006\u0010)\u001a\u00020*H\u0007J\u0010\u0010-\u001a\u00020.2\u0006\u0010)\u001a\u00020*H\u0007J\u0010\u0010/\u001a\u0002002\u0006\u0010)\u001a\u00020*H\u0007¨\u00061"}, d2 = {"Lcom/disney/wdpro/mblecore/di/MbleCoreModule;", "", "<init>", "()V", "providesBluetoothManager", "Landroid/bluetooth/BluetoothManager;", "context", "Landroid/content/Context;", "providesBluetoothManager$magic_ble_core_lib_release", "providesMbleEventPoster", "Lcom/disney/wdpro/mblecore/events/MbleEventPoster;", "impl", "Lcom/disney/wdpro/mblecore/events/MbleEventPosterImpl;", "provideUrlBuilder", "Lcom/disney/wdpro/mblecore/api/UrlBuilder;", "Lcom/disney/wdpro/mblecore/api/UrlBuilderImpl;", "provideVmmsApiClient", "Lcom/disney/wdpro/mblecore/api/VmmsApiClient;", "Lcom/disney/wdpro/mblecore/api/VmmsApiClientImpl;", "provideMbleDataManagerImpl", "Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager;", "proxyFactory", "Lcom/disney/wdpro/midichlorian/ProxyFactory;", "Lcom/disney/wdpro/mblecore/data/manager/MbleDataManagerImpl;", "provideVmmsManager", "Lcom/disney/wdpro/mblecore/api/VmmsManager;", "Lcom/disney/wdpro/mblecore/api/VmmsManagerImpl;", "providesMbleCoreManager", "Lcom/disney/wdpro/mblecore/manager/MbleCoreManager;", "Lcom/disney/wdpro/mblecore/manager/MbleCoreManagerImpl;", "providesMbleCoreManager$magic_ble_core_lib_release", "providesMbleAdvertisingManager", "Lcom/disney/wdpro/mblecore/manager/MbleAdvertisingManager;", "Lcom/disney/wdpro/mblecore/manager/MbleAdvertisingManagerImpl;", "providesMbleAdvertisingManager$magic_ble_core_lib_release", "providesMbleTokenManager", "Lcom/disney/wdpro/mblecore/data/MbleTokenManager;", "Lcom/disney/wdpro/mblecore/data/MbleTokenManagerImpl;", "providesMbleTokenManager$magic_ble_core_lib_release", "provideMbleEnvironment", "Lcom/disney/wdpro/mblecore/common/MbleCoreEnvironment;", "mbleFeatureConfig", "Lcom/disney/wdpro/mblecore/common/MbleCoreFeatureConfig;", "provideMbleUserInfo", "Lcom/disney/wdpro/mblecore/common/MbleUserInfo;", "provideMbleCoreToggles", "Lcom/disney/wdpro/mblecore/common/MbleCoreToggles;", "provideMbleCoreLogger", "Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Module
public final class MbleCoreModule {
    @Provides
    @Singleton
    public final UrlBuilder provideUrlBuilder(UrlBuilderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Provides
    @Singleton
    public final VmmsApiClient provideVmmsApiClient(VmmsApiClientImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Provides
    @Singleton
    public final MbleCoreManager providesMbleCoreManager$magic_ble_core_lib_release(MbleCoreManagerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Provides
    @Singleton
    public final MbleEventPoster providesMbleEventPoster(MbleEventPosterImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Provides
    @Singleton
    public final BluetoothManager providesBluetoothManager$magic_ble_core_lib_release(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("bluetooth");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.bluetooth.BluetoothManager");
        return (BluetoothManager) systemService;
    }

    @Provides
    @Singleton
    public final MbleDataManager provideMbleDataManagerImpl(ProxyFactory proxyFactory, MbleDataManagerImpl impl) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(impl, "impl");
        Object objCreateProxy = proxyFactory.createProxy(impl);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (MbleDataManager) objCreateProxy;
    }

    @Provides
    @Singleton
    public final VmmsManager provideVmmsManager(ProxyFactory proxyFactory, VmmsManagerImpl impl) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(impl, "impl");
        Object objCreateProxy = proxyFactory.createProxy(impl);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (VmmsManager) objCreateProxy;
    }

    @Provides
    @Singleton
    public final MbleAdvertisingManager providesMbleAdvertisingManager$magic_ble_core_lib_release(ProxyFactory proxyFactory, MbleAdvertisingManagerImpl impl) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(impl, "impl");
        Object objCreateProxy = proxyFactory.createProxy(impl);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (MbleAdvertisingManager) objCreateProxy;
    }

    @Provides
    @Singleton
    public final MbleTokenManager providesMbleTokenManager$magic_ble_core_lib_release(ProxyFactory proxyFactory, MbleTokenManagerImpl impl) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(impl, "impl");
        Object objCreateProxy = proxyFactory.createProxy(impl);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (MbleTokenManager) objCreateProxy;
    }

    @Provides
    @Singleton
    public final MbleCoreEnvironment provideMbleEnvironment(MbleCoreFeatureConfig mbleFeatureConfig) {
        Intrinsics.checkNotNullParameter(mbleFeatureConfig, "mbleFeatureConfig");
        return mbleFeatureConfig.getMbleEnvironment();
    }

    @Provides
    @Singleton
    public final MbleUserInfo provideMbleUserInfo(MbleCoreFeatureConfig mbleFeatureConfig) {
        Intrinsics.checkNotNullParameter(mbleFeatureConfig, "mbleFeatureConfig");
        return mbleFeatureConfig.getMbleUserInfo();
    }

    @Provides
    @Singleton
    public final MbleCoreToggles provideMbleCoreToggles(MbleCoreFeatureConfig mbleFeatureConfig) {
        Intrinsics.checkNotNullParameter(mbleFeatureConfig, "mbleFeatureConfig");
        return mbleFeatureConfig.getMbleCoreToggles();
    }

    @Provides
    @Singleton
    public final MbleCoreLogger provideMbleCoreLogger(MbleCoreFeatureConfig mbleFeatureConfig) {
        Intrinsics.checkNotNullParameter(mbleFeatureConfig, "mbleFeatureConfig");
        return mbleFeatureConfig.getMbleCoreLogger();
    }
}
