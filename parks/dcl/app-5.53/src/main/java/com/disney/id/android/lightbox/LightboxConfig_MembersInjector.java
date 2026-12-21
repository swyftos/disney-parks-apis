package com.disney.id.android.lightbox;

import com.disney.id.android.BiometricSupport;
import com.disney.id.android.GuestHandler;
import com.disney.id.android.localdata.ExposedStorage;
import com.disney.id.android.logging.Logger;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class LightboxConfig_MembersInjector implements MembersInjector<LightboxConfig> {
    public static void injectOneIdStorage(LightboxConfig lightboxConfig, ExposedStorage exposedStorage) {
        lightboxConfig.oneIdStorage = exposedStorage;
    }

    public static void injectLogger(LightboxConfig lightboxConfig, Logger logger) {
        lightboxConfig.logger = logger;
    }

    public static void injectGuestHandler(LightboxConfig lightboxConfig, GuestHandler guestHandler) {
        lightboxConfig.guestHandler = guestHandler;
    }

    public static void injectBiometricSupport(LightboxConfig lightboxConfig, BiometricSupport biometricSupport) {
        lightboxConfig.biometricSupport = biometricSupport;
    }
}
