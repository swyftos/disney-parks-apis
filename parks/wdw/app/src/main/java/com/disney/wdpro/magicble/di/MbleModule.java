package com.disney.wdpro.magicble.di;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.geofence.handler.GeofenceHandler;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.c;
import com.disney.wdpro.httpclient.v;
import com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconMonitor;
import com.disney.wdpro.magicble.beacon.MbleBeaconManager;
import com.disney.wdpro.magicble.beacon.MbleBeaconManagerImpl;
import com.disney.wdpro.magicble.beacon.MbleBeaconNotifierImpl;
import com.disney.wdpro.magicble.common.MbleFeatureConfig;
import com.disney.wdpro.magicble.common.config.MbleConfigProvider;
import com.disney.wdpro.magicble.common.config.MbleConfigProviderImpl;
import com.disney.wdpro.magicble.geofence.MbleGenericGeofenceHandler;
import com.disney.wdpro.magicble.geofence.MbleGeofenceHandler;
import com.disney.wdpro.magicble.geofence.MbleGeofenceManager;
import com.disney.wdpro.magicble.geofence.MbleGeofenceManagerImpl;
import com.disney.wdpro.magicble.manager.MbleLocalStorageManager;
import com.disney.wdpro.magicble.manager.MbleLocalStorageManagerImpl;
import com.disney.wdpro.magicble.manager.MbleManager;
import com.disney.wdpro.magicble.manager.MbleManagerImpl;
import com.disney.wdpro.magicble.settings.LocationRegionsSecretConfig;
import com.disney.wdpro.magicble.settings.MbleSecretConfig;
import com.disney.wdpro.mblecore.common.MbleCoreFeatureConfig;
import com.disney.wdpro.mblecore.common.MbleCoreLogger;
import com.disney.wdpro.mblecore.common.MbleCoreToggles;
import com.disney.wdpro.mblecore.common.MbleUserInfo;
import com.disney.wdpro.midichlorian.ProxyFactory;
import java.util.List;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010!\u001a\u00020 2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u001fH\u0007¢\u0006\u0004\b!\u0010\"J'\u0010*\u001a\u00020)2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'H\u0007¢\u0006\u0004\b*\u0010+J7\u00106\u001a\u00020%2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u000204H\u0007¢\u0006\u0004\b6\u00107¨\u00068"}, d2 = {"Lcom/disney/wdpro/magicble/di/MbleModule;", "", "<init>", "()V", "Lcom/disney/wdpro/magicble/beacon/MbleBeaconManagerImpl;", "impl", "Lcom/disney/wdpro/magicble/beacon/MbleBeaconManager;", "bindsMagicBleBeaconManager", "(Lcom/disney/wdpro/magicble/beacon/MbleBeaconManagerImpl;)Lcom/disney/wdpro/magicble/beacon/MbleBeaconManager;", "Lcom/disney/wdpro/magicble/beacon/MbleBeaconNotifierImpl;", "Lcom/disney/wdpro/locationservices/ma_beacons/manager/definitions/MaBeaconMonitor$BeaconMonitorNotifier;", "provideMbleBeaconNotifier", "(Lcom/disney/wdpro/magicble/beacon/MbleBeaconNotifierImpl;)Lcom/disney/wdpro/locationservices/ma_beacons/manager/definitions/MaBeaconMonitor$BeaconMonitorNotifier;", "Lcom/disney/wdpro/magicble/manager/MbleManagerImpl;", "Lcom/disney/wdpro/magicble/manager/MbleManager;", "providesMbleManager", "(Lcom/disney/wdpro/magicble/manager/MbleManagerImpl;)Lcom/disney/wdpro/magicble/manager/MbleManager;", "Lcom/disney/wdpro/magicble/geofence/MbleGeofenceManagerImpl;", "Lcom/disney/wdpro/magicble/geofence/MbleGeofenceManager;", "providesMbleGeofenceManager", "(Lcom/disney/wdpro/magicble/geofence/MbleGeofenceManagerImpl;)Lcom/disney/wdpro/magicble/geofence/MbleGeofenceManager;", "Lcom/disney/wdpro/magicble/geofence/MbleGeofenceHandler;", "handler", "Lcom/disney/wdpro/geofence/handler/GeofenceHandler;", "provideMbleGeofenceHandler", "(Lcom/disney/wdpro/magicble/geofence/MbleGeofenceHandler;)Lcom/disney/wdpro/geofence/handler/GeofenceHandler;", "Lcom/disney/wdpro/magicble/geofence/MbleGenericGeofenceHandler;", "provideMbleGenericGeofenceHandler", "(Lcom/disney/wdpro/magicble/geofence/MbleGenericGeofenceHandler;)Lcom/disney/wdpro/geofence/handler/GeofenceHandler;", "Lcom/disney/wdpro/midichlorian/ProxyFactory;", "proxyFactory", "Lcom/disney/wdpro/magicble/manager/MbleLocalStorageManagerImpl;", "Lcom/disney/wdpro/magicble/manager/MbleLocalStorageManager;", "provideMbleLocalStorageManager", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/magicble/manager/MbleLocalStorageManagerImpl;)Lcom/disney/wdpro/magicble/manager/MbleLocalStorageManager;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/magicble/common/config/MbleConfigProvider;", "configProvider", "Lcom/disney/wdpro/magicble/common/MbleFeatureConfig;", "mbleFeatureConfig", "Lcom/disney/wdpro/mblecore/common/MbleCoreFeatureConfig;", "provideMbleFeatureConfig", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/magicble/common/config/MbleConfigProvider;Lcom/disney/wdpro/magicble/common/MbleFeatureConfig;)Lcom/disney/wdpro/mblecore/common/MbleCoreFeatureConfig;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfig", "Lcom/disney/wdpro/magicble/settings/MbleSecretConfig;", "secretConfig", "Lcom/disney/wdpro/magicble/settings/LocationRegionsSecretConfig;", "lsSectionConfig", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/commons/n;", "parkAppConfig", "provideMbleConfigProvider", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/magicble/settings/MbleSecretConfig;Lcom/disney/wdpro/magicble/settings/LocationRegionsSecretConfig;Lcom/disney/wdpro/commons/utils/a;Lcom/disney/wdpro/commons/n;)Lcom/disney/wdpro/magicble/common/config/MbleConfigProvider;", "magic-ble-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MbleModule {
    @Singleton
    @NotNull
    public final MbleBeaconManager bindsMagicBleBeaconManager(@NotNull MbleBeaconManagerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Singleton
    @NotNull
    public final MaBeaconMonitor.BeaconMonitorNotifier provideMbleBeaconNotifier(@NotNull MbleBeaconNotifierImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Singleton
    @NotNull
    public final MbleConfigProvider provideMbleConfigProvider(@NotNull RemoteConfiguration remoteConfig, @NotNull MbleSecretConfig secretConfig, @NotNull LocationRegionsSecretConfig lsSectionConfig, @NotNull a appVersionUtils, @NotNull n parkAppConfig) {
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        Intrinsics.checkNotNullParameter(secretConfig, "secretConfig");
        Intrinsics.checkNotNullParameter(lsSectionConfig, "lsSectionConfig");
        Intrinsics.checkNotNullParameter(appVersionUtils, "appVersionUtils");
        Intrinsics.checkNotNullParameter(parkAppConfig, "parkAppConfig");
        return new MbleConfigProviderImpl(remoteConfig, secretConfig, lsSectionConfig, appVersionUtils, parkAppConfig);
    }

    @Singleton
    @NotNull
    public final MbleCoreFeatureConfig provideMbleFeatureConfig(@NotNull final AuthenticationManager authenticationManager, @NotNull MbleConfigProvider configProvider, @NotNull MbleFeatureConfig mbleFeatureConfig) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(configProvider, "configProvider");
        Intrinsics.checkNotNullParameter(mbleFeatureConfig, "mbleFeatureConfig");
        MbleUserInfo mbleUserInfo = new MbleUserInfo() { // from class: com.disney.wdpro.magicble.di.MbleModule$provideMbleFeatureConfig$userInfo$1
            @Override // com.disney.wdpro.mblecore.common.MbleUserInfo
            public v getMbleAuthInterceptor() {
                AuthenticationManager authenticationManager2 = authenticationManager;
                return new c(authenticationManager2, "com.disney.android.guest", authenticationManager2.getUserSwid(), (List) null, 8, (DefaultConstructorMarker) null);
            }

            @Override // com.disney.wdpro.mblecore.common.MbleUserInfo
            public String getUserSwid() {
                return authenticationManager.getUserSwid();
            }
        };
        return new MbleCoreFeatureConfig.Builder().setMbleEnvironment(mbleFeatureConfig.getMbleCoreEnvironment()).setMbleUserInfo(mbleUserInfo).setMbleCoreToggles((MbleCoreToggles) configProvider).setMbleCoreLogger(new MbleCoreLogger() { // from class: com.disney.wdpro.magicble.di.MbleModule$provideMbleFeatureConfig$mbleCoreLogger$1
            @Override // com.disney.wdpro.mblecore.common.MbleCoreLogger
            public void logD(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
            }
        }).build();
    }

    @NotNull
    public final GeofenceHandler provideMbleGenericGeofenceHandler(@NotNull MbleGenericGeofenceHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        return handler;
    }

    @NotNull
    public final GeofenceHandler provideMbleGeofenceHandler(@NotNull MbleGeofenceHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        return handler;
    }

    @Singleton
    @NotNull
    public final MbleLocalStorageManager provideMbleLocalStorageManager(@NotNull ProxyFactory proxyFactory, @NotNull MbleLocalStorageManagerImpl impl) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(impl, "impl");
        Object objCreateProxy = proxyFactory.createProxy(impl);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (MbleLocalStorageManager) objCreateProxy;
    }

    @Singleton
    @NotNull
    public final MbleGeofenceManager providesMbleGeofenceManager(@NotNull MbleGeofenceManagerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Singleton
    @NotNull
    public final MbleManager providesMbleManager(@NotNull MbleManagerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
