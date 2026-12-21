package com.disney.id.android.lightbox;

import com.disney.id.android.InterfaceC2533b;
import com.disney.id.android.InterfaceC2542k;

/* JADX INFO: compiled from: LightboxConfig_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class j {
    public static void a(LightboxConfig lightboxConfig, InterfaceC2533b interfaceC2533b) {
        lightboxConfig.biometricSupport = interfaceC2533b;
    }

    public static void b(LightboxConfig lightboxConfig, InterfaceC2542k interfaceC2542k) {
        lightboxConfig.guestHandler = interfaceC2542k;
    }

    public static void c(LightboxConfig lightboxConfig, X3.a aVar) {
        lightboxConfig.logger = aVar;
    }

    public static void d(LightboxConfig lightboxConfig, W3.c cVar) {
        lightboxConfig.oneIdStorage = cVar;
    }
}
