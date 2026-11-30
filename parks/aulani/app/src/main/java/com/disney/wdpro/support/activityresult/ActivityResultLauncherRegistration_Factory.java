package com.disney.wdpro.support.activityresult;

import com.disney.wdpro.support.permissions.BluetoothSettingsHelper;
import com.disney.wdpro.support.permissions.LocationSettingsHelper;
import com.disney.wdpro.support.permissions.NotificationsSettingsHelper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class ActivityResultLauncherRegistration_Factory implements Factory<ActivityResultLauncherRegistration> {
    private final Provider<BluetoothSettingsHelper> bluetoothSettingsHelperProvider;
    private final Provider<LocationSettingsHelper> locationSettingsHelperProvider;
    private final Provider<NotificationsSettingsHelper> notificationsSettingsHelperProvider;

    public ActivityResultLauncherRegistration_Factory(Provider<LocationSettingsHelper> locationSettingsHelperProvider, Provider<BluetoothSettingsHelper> bluetoothSettingsHelperProvider, Provider<NotificationsSettingsHelper> notificationsSettingsHelperProvider) {
        this.locationSettingsHelperProvider = locationSettingsHelperProvider;
        this.bluetoothSettingsHelperProvider = bluetoothSettingsHelperProvider;
        this.notificationsSettingsHelperProvider = notificationsSettingsHelperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ActivityResultLauncherRegistration m25get() {
        return provideInstance(this.locationSettingsHelperProvider, this.bluetoothSettingsHelperProvider, this.notificationsSettingsHelperProvider);
    }

    public static ActivityResultLauncherRegistration provideInstance(Provider<LocationSettingsHelper> locationSettingsHelperProvider, Provider<BluetoothSettingsHelper> bluetoothSettingsHelperProvider, Provider<NotificationsSettingsHelper> notificationsSettingsHelperProvider) {
        return new ActivityResultLauncherRegistration((LocationSettingsHelper) locationSettingsHelperProvider.get(), (BluetoothSettingsHelper) bluetoothSettingsHelperProvider.get(), (NotificationsSettingsHelper) notificationsSettingsHelperProvider.get());
    }

    public static ActivityResultLauncherRegistration_Factory create(Provider<LocationSettingsHelper> locationSettingsHelperProvider, Provider<BluetoothSettingsHelper> bluetoothSettingsHelperProvider, Provider<NotificationsSettingsHelper> notificationsSettingsHelperProvider) {
        return new ActivityResultLauncherRegistration_Factory(locationSettingsHelperProvider, bluetoothSettingsHelperProvider, notificationsSettingsHelperProvider);
    }

    public static ActivityResultLauncherRegistration newActivityResultLauncherRegistration(LocationSettingsHelper locationSettingsHelper, BluetoothSettingsHelper bluetoothSettingsHelper, NotificationsSettingsHelper notificationsSettingsHelper) {
        return new ActivityResultLauncherRegistration(locationSettingsHelper, bluetoothSettingsHelper, notificationsSettingsHelper);
    }
}
