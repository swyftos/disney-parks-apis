package com.disney.id.android.lightbox;

import com.disney.id.android.BiometricSupport;
import com.disney.id.android.GuestHandler;
import com.disney.id.android.localdata.ExposedStorage;
import com.disney.id.android.logging.Logger;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
@DaggerGenerated
@QualifierMetadata
public final class LightboxConfig_MembersInjector implements MembersInjector<LightboxConfig> {
    private final Provider biometricSupportProvider;
    private final Provider guestHandlerProvider;
    private final Provider loggerProvider;
    private final Provider oneIdStorageProvider;

    public LightboxConfig_MembersInjector(Provider<ExposedStorage> provider, Provider<Logger> provider2, Provider<GuestHandler> provider3, Provider<BiometricSupport> provider4) {
        this.oneIdStorageProvider = provider;
        this.loggerProvider = provider2;
        this.guestHandlerProvider = provider3;
        this.biometricSupportProvider = provider4;
    }

    public static MembersInjector<LightboxConfig> create(Provider<ExposedStorage> provider, Provider<Logger> provider2, Provider<GuestHandler> provider3, Provider<BiometricSupport> provider4) {
        return new LightboxConfig_MembersInjector(provider, provider2, provider3, provider4);
    }

    public void injectMembers(LightboxConfig lightboxConfig) {
        injectOneIdStorage(lightboxConfig, (ExposedStorage) this.oneIdStorageProvider.get());
        injectLogger(lightboxConfig, (Logger) this.loggerProvider.get());
        injectGuestHandler(lightboxConfig, (GuestHandler) this.guestHandlerProvider.get());
        injectBiometricSupport(lightboxConfig, (BiometricSupport) this.biometricSupportProvider.get());
    }

    @InjectedFieldSignature("com.disney.id.android.lightbox.LightboxConfig.oneIdStorage")
    public static void injectOneIdStorage(LightboxConfig lightboxConfig, ExposedStorage exposedStorage) {
        lightboxConfig.oneIdStorage = exposedStorage;
    }

    @InjectedFieldSignature("com.disney.id.android.lightbox.LightboxConfig.logger")
    public static void injectLogger(LightboxConfig lightboxConfig, Logger logger) {
        lightboxConfig.logger = logger;
    }

    @InjectedFieldSignature("com.disney.id.android.lightbox.LightboxConfig.guestHandler")
    public static void injectGuestHandler(LightboxConfig lightboxConfig, GuestHandler guestHandler) {
        lightboxConfig.guestHandler = guestHandler;
    }

    @InjectedFieldSignature("com.disney.id.android.lightbox.LightboxConfig.biometricSupport")
    public static void injectBiometricSupport(LightboxConfig lightboxConfig, BiometricSupport biometricSupport) {
        lightboxConfig.biometricSupport = biometricSupport;
    }
}
