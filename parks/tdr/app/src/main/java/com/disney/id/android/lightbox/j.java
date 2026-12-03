package com.disney.id.android.lightbox;

import com.disney.id.android.InterfaceC1117b;
import com.disney.id.android.InterfaceC1126k;

/* JADX INFO: compiled from: LightboxConfig_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class j {
    public static void a(LightboxConfig lightboxConfig, InterfaceC1117b interfaceC1117b) {
        lightboxConfig.biometricSupport = interfaceC1117b;
    }

    public static void b(LightboxConfig lightboxConfig, InterfaceC1126k interfaceC1126k) {
        lightboxConfig.guestHandler = interfaceC1126k;
    }

    public static void c(LightboxConfig lightboxConfig, Y3.a aVar) {
        lightboxConfig.logger = aVar;
    }

    public static void d(LightboxConfig lightboxConfig, X3.c cVar) {
        lightboxConfig.oneIdStorage = cVar;
    }
}
