package com.disney.id.android.ui.viewmodel;

import bl0.b;
import com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.dependencyinjection.DIModule;
import com.disney.id.android.storage.LocalStorage;
import com.disney.id.android.telemetry.Telemetry;
import dl0.j;
import javax.inject.Named;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class IdentityViewModel_MembersInjector implements b<IdentityViewModel> {
    private final j<RegisteredDeviceHolder> registeredDeviceProvider;
    private final j<LocalStorage> secureStorageProvider;
    private final j<Stumper> stumperProvider;
    private final j<Telemetry> telemetryProvider;
    private final j<LocalStorage> unsecureStorageProvider;

    private IdentityViewModel_MembersInjector(j<Stumper> jVar, j<Telemetry> jVar2, j<RegisteredDeviceHolder> jVar3, j<LocalStorage> jVar4, j<LocalStorage> jVar5) {
        this.stumperProvider = jVar;
        this.telemetryProvider = jVar2;
        this.registeredDeviceProvider = jVar3;
        this.unsecureStorageProvider = jVar4;
        this.secureStorageProvider = jVar5;
    }

    public static b<IdentityViewModel> create(j<Stumper> jVar, j<Telemetry> jVar2, j<RegisteredDeviceHolder> jVar3, j<LocalStorage> jVar4, j<LocalStorage> jVar5) {
        return new IdentityViewModel_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static void injectRegisteredDevice(IdentityViewModel identityViewModel, RegisteredDeviceHolder registeredDeviceHolder) {
        identityViewModel.registeredDevice = registeredDeviceHolder;
    }

    @Named(DIModule.SECURE_STORAGE)
    public static void injectSecureStorage(IdentityViewModel identityViewModel, LocalStorage localStorage) {
        identityViewModel.secureStorage = localStorage;
    }

    public static void injectStumper(IdentityViewModel identityViewModel, Stumper stumper) {
        identityViewModel.stumper = stumper;
    }

    public static void injectTelemetry(IdentityViewModel identityViewModel, Telemetry telemetry) {
        identityViewModel.telemetry = telemetry;
    }

    @Named(DIModule.UNSECURE_STORAGE)
    public static void injectUnsecureStorage(IdentityViewModel identityViewModel, LocalStorage localStorage) {
        identityViewModel.unsecureStorage = localStorage;
    }

    public void injectMembers(IdentityViewModel identityViewModel) {
        injectStumper(identityViewModel, (Stumper) this.stumperProvider.get());
        injectTelemetry(identityViewModel, (Telemetry) this.telemetryProvider.get());
        injectRegisteredDevice(identityViewModel, (RegisteredDeviceHolder) this.registeredDeviceProvider.get());
        injectUnsecureStorage(identityViewModel, (LocalStorage) this.unsecureStorageProvider.get());
        injectSecureStorage(identityViewModel, (LocalStorage) this.secureStorageProvider.get());
    }
}
