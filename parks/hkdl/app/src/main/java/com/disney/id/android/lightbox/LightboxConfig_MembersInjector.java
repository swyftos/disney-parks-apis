package com.disney.id.android.lightbox;

import com.disney.id.android.BiometricSupport;
import com.disney.id.android.GuestHandler;
import com.disney.id.android.localdata.ExposedStorage;
import com.disney.id.android.logging.Logger;
import javax.inject.Provider;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class LightboxConfig_MembersInjector implements bl0.b<LightboxConfig> {
    private final Provider<BiometricSupport> biometricSupportProvider;
    private final Provider<GuestHandler> guestHandlerProvider;
    private final Provider<Logger> loggerProvider;
    private final Provider<ExposedStorage> oneIdStorageProvider;

    public LightboxConfig_MembersInjector(Provider<ExposedStorage> provider, Provider<Logger> provider2, Provider<GuestHandler> provider3, Provider<BiometricSupport> provider4) {
        this.oneIdStorageProvider = provider;
        this.loggerProvider = provider2;
        this.guestHandlerProvider = provider3;
        this.biometricSupportProvider = provider4;
    }

    public static bl0.b<LightboxConfig> create(Provider<ExposedStorage> provider, Provider<Logger> provider2, Provider<GuestHandler> provider3, Provider<BiometricSupport> provider4) {
        return new LightboxConfig_MembersInjector(provider, provider2, provider3, provider4);
    }

    public static void injectBiometricSupport(LightboxConfig lightboxConfig, BiometricSupport biometricSupport) {
        lightboxConfig.biometricSupport = biometricSupport;
    }

    public static void injectGuestHandler(LightboxConfig lightboxConfig, GuestHandler guestHandler) {
        lightboxConfig.guestHandler = guestHandler;
    }

    public static void injectLogger(LightboxConfig lightboxConfig, Logger logger) {
        lightboxConfig.logger = logger;
    }

    public static void injectOneIdStorage(LightboxConfig lightboxConfig, ExposedStorage exposedStorage) {
        lightboxConfig.oneIdStorage = exposedStorage;
    }

    public void injectMembers(LightboxConfig lightboxConfig) {
        injectOneIdStorage(lightboxConfig, (ExposedStorage) this.oneIdStorageProvider.get());
        injectLogger(lightboxConfig, (Logger) this.loggerProvider.get());
        injectGuestHandler(lightboxConfig, (GuestHandler) this.guestHandlerProvider.get());
        injectBiometricSupport(lightboxConfig, (BiometricSupport) this.biometricSupportProvider.get());
    }
}
