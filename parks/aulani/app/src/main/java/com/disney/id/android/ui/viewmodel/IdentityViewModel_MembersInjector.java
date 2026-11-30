package com.disney.id.android.ui.viewmodel;

import com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.dependencyinjection.DIModule;
import com.disney.id.android.storage.LocalStorage;
import com.disney.id.android.telemetry.Telemetry;
import dagger.MembersInjector;
import dagger.internal.Provider;
import javax.inject.Named;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class IdentityViewModel_MembersInjector implements MembersInjector<IdentityViewModel> {
    private final Provider<RegisteredDeviceHolder> registeredDeviceProvider;
    private final Provider<Stumper> stumperProvider;
    private final Provider<Telemetry> telemetryProvider;
    private final Provider<LocalStorage> unsecureStorageProvider;

    private IdentityViewModel_MembersInjector(Provider<Stumper> stumperProvider, Provider<Telemetry> telemetryProvider, Provider<RegisteredDeviceHolder> registeredDeviceProvider, Provider<LocalStorage> unsecureStorageProvider) {
        this.stumperProvider = stumperProvider;
        this.telemetryProvider = telemetryProvider;
        this.registeredDeviceProvider = registeredDeviceProvider;
        this.unsecureStorageProvider = unsecureStorageProvider;
    }

    public static MembersInjector<IdentityViewModel> create(Provider<Stumper> stumperProvider, Provider<Telemetry> telemetryProvider, Provider<RegisteredDeviceHolder> registeredDeviceProvider, Provider<LocalStorage> unsecureStorageProvider) {
        return new IdentityViewModel_MembersInjector(stumperProvider, telemetryProvider, registeredDeviceProvider, unsecureStorageProvider);
    }

    public void injectMembers(IdentityViewModel instance) {
        injectStumper(instance, (Stumper) this.stumperProvider.get());
        injectTelemetry(instance, (Telemetry) this.telemetryProvider.get());
        injectRegisteredDevice(instance, (RegisteredDeviceHolder) this.registeredDeviceProvider.get());
        injectUnsecureStorage(instance, (LocalStorage) this.unsecureStorageProvider.get());
    }

    public static void injectStumper(IdentityViewModel instance, Stumper stumper) {
        instance.stumper = stumper;
    }

    public static void injectTelemetry(IdentityViewModel instance, Telemetry telemetry) {
        instance.telemetry = telemetry;
    }

    public static void injectRegisteredDevice(IdentityViewModel instance, RegisteredDeviceHolder registeredDevice) {
        instance.registeredDevice = registeredDevice;
    }

    @Named(DIModule.UNSECURE_STORAGE)
    public static void injectUnsecureStorage(IdentityViewModel instance, LocalStorage unsecureStorage) {
        instance.unsecureStorage = unsecureStorage;
    }
}
