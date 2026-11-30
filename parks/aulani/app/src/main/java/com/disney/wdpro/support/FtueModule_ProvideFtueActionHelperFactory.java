package com.disney.wdpro.support;

import android.content.Context;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.support.ftue.FtueActionHelper;
import com.disney.wdpro.support.permissions.BluetoothSettingsHelper;
import com.disney.wdpro.support.permissions.LocationSettingsHelper;
import com.disney.wdpro.support.permissions.NotificationsSettingsHelper;
import com.disney.wdpro.support.permissions.PermissionsUtil;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class FtueModule_ProvideFtueActionHelperFactory implements Factory<FtueActionHelper> {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<BluetoothSettingsHelper> bluetoothSettingsHelperProvider;
    private final Provider<Context> contextProvider;
    private final Provider<LocationSettingsHelper> locationSettingsHelperProvider;
    private final FtueModule module;
    private final Provider<NotificationsSettingsHelper> notificationsSettingsHelperProvider;
    private final Provider<PermissionsUtil> permissionsUtilProvider;

    public FtueModule_ProvideFtueActionHelperFactory(FtueModule module, Provider<Context> contextProvider, Provider<PermissionsUtil> permissionsUtilProvider, Provider<LocationSettingsHelper> locationSettingsHelperProvider, Provider<BluetoothSettingsHelper> bluetoothSettingsHelperProvider, Provider<NotificationsSettingsHelper> notificationsSettingsHelperProvider, Provider<AnalyticsHelper> analyticsHelperProvider) {
        this.module = module;
        this.contextProvider = contextProvider;
        this.permissionsUtilProvider = permissionsUtilProvider;
        this.locationSettingsHelperProvider = locationSettingsHelperProvider;
        this.bluetoothSettingsHelperProvider = bluetoothSettingsHelperProvider;
        this.notificationsSettingsHelperProvider = notificationsSettingsHelperProvider;
        this.analyticsHelperProvider = analyticsHelperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FtueActionHelper m2get() {
        return provideInstance(this.module, this.contextProvider, this.permissionsUtilProvider, this.locationSettingsHelperProvider, this.bluetoothSettingsHelperProvider, this.notificationsSettingsHelperProvider, this.analyticsHelperProvider);
    }

    public static FtueActionHelper provideInstance(FtueModule module, Provider<Context> contextProvider, Provider<PermissionsUtil> permissionsUtilProvider, Provider<LocationSettingsHelper> locationSettingsHelperProvider, Provider<BluetoothSettingsHelper> bluetoothSettingsHelperProvider, Provider<NotificationsSettingsHelper> notificationsSettingsHelperProvider, Provider<AnalyticsHelper> analyticsHelperProvider) {
        return proxyProvideFtueActionHelper(module, (Context) contextProvider.get(), (PermissionsUtil) permissionsUtilProvider.get(), (LocationSettingsHelper) locationSettingsHelperProvider.get(), (BluetoothSettingsHelper) bluetoothSettingsHelperProvider.get(), (NotificationsSettingsHelper) notificationsSettingsHelperProvider.get(), (AnalyticsHelper) analyticsHelperProvider.get());
    }

    public static FtueModule_ProvideFtueActionHelperFactory create(FtueModule module, Provider<Context> contextProvider, Provider<PermissionsUtil> permissionsUtilProvider, Provider<LocationSettingsHelper> locationSettingsHelperProvider, Provider<BluetoothSettingsHelper> bluetoothSettingsHelperProvider, Provider<NotificationsSettingsHelper> notificationsSettingsHelperProvider, Provider<AnalyticsHelper> analyticsHelperProvider) {
        return new FtueModule_ProvideFtueActionHelperFactory(module, contextProvider, permissionsUtilProvider, locationSettingsHelperProvider, bluetoothSettingsHelperProvider, notificationsSettingsHelperProvider, analyticsHelperProvider);
    }

    public static FtueActionHelper proxyProvideFtueActionHelper(FtueModule instance, Context context, PermissionsUtil permissionsUtil, LocationSettingsHelper locationSettingsHelper, BluetoothSettingsHelper bluetoothSettingsHelper, NotificationsSettingsHelper notificationsSettingsHelper, AnalyticsHelper analyticsHelper) {
        return (FtueActionHelper) Preconditions.checkNotNull(instance.provideFtueActionHelper(context, permissionsUtil, locationSettingsHelper, bluetoothSettingsHelper, notificationsSettingsHelper, analyticsHelper), "Cannot return null from a non-@Nullable @Provides method");
    }
}
