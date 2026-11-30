package com.disney.wdpro.support;

import com.disney.wdpro.support.activityresult.ActivityResultLauncherRegistration;
import com.disney.wdpro.support.permissions.BluetoothSettingsHelper;
import com.disney.wdpro.support.permissions.LocationSettingsHelper;
import com.disney.wdpro.support.permissions.NotificationsSettingsHelper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class FtueModule_ProvideActivityResultLauncherRegistrationWithBackgroundFactory implements Factory<ActivityResultLauncherRegistration> {
    private final Provider<BluetoothSettingsHelper> bluetoothSettingsHelperProvider;
    private final Provider<LocationSettingsHelper> locationSettingsHelperProvider;
    private final FtueModule module;
    private final Provider<NotificationsSettingsHelper> notificationsSettingsHelperProvider;

    public FtueModule_ProvideActivityResultLauncherRegistrationWithBackgroundFactory(FtueModule module, Provider<LocationSettingsHelper> locationSettingsHelperProvider, Provider<BluetoothSettingsHelper> bluetoothSettingsHelperProvider, Provider<NotificationsSettingsHelper> notificationsSettingsHelperProvider) {
        this.module = module;
        this.locationSettingsHelperProvider = locationSettingsHelperProvider;
        this.bluetoothSettingsHelperProvider = bluetoothSettingsHelperProvider;
        this.notificationsSettingsHelperProvider = notificationsSettingsHelperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ActivityResultLauncherRegistration m1get() {
        return provideInstance(this.module, this.locationSettingsHelperProvider, this.bluetoothSettingsHelperProvider, this.notificationsSettingsHelperProvider);
    }

    public static ActivityResultLauncherRegistration provideInstance(FtueModule module, Provider<LocationSettingsHelper> locationSettingsHelperProvider, Provider<BluetoothSettingsHelper> bluetoothSettingsHelperProvider, Provider<NotificationsSettingsHelper> notificationsSettingsHelperProvider) {
        return proxyProvideActivityResultLauncherRegistrationWithBackground(module, (LocationSettingsHelper) locationSettingsHelperProvider.get(), (BluetoothSettingsHelper) bluetoothSettingsHelperProvider.get(), (NotificationsSettingsHelper) notificationsSettingsHelperProvider.get());
    }

    public static FtueModule_ProvideActivityResultLauncherRegistrationWithBackgroundFactory create(FtueModule module, Provider<LocationSettingsHelper> locationSettingsHelperProvider, Provider<BluetoothSettingsHelper> bluetoothSettingsHelperProvider, Provider<NotificationsSettingsHelper> notificationsSettingsHelperProvider) {
        return new FtueModule_ProvideActivityResultLauncherRegistrationWithBackgroundFactory(module, locationSettingsHelperProvider, bluetoothSettingsHelperProvider, notificationsSettingsHelperProvider);
    }

    public static ActivityResultLauncherRegistration proxyProvideActivityResultLauncherRegistrationWithBackground(FtueModule instance, LocationSettingsHelper locationSettingsHelper, BluetoothSettingsHelper bluetoothSettingsHelper, NotificationsSettingsHelper notificationsSettingsHelper) {
        return (ActivityResultLauncherRegistration) Preconditions.checkNotNull(instance.provideActivityResultLauncherRegistrationWithBackground(locationSettingsHelper, bluetoothSettingsHelper, notificationsSettingsHelper), "Cannot return null from a non-@Nullable @Provides method");
    }
}
