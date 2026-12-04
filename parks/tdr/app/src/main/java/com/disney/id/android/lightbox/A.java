package com.disney.id.android.lightbox;

import android.content.Context;
import com.disney.id.android.InterfaceC1117b;
import com.disney.id.android.Y;
import com.disney.id.android.Z;

/* JADX INFO: compiled from: WebToNativeBridgeBase_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class A {
    public static void a(WebToNativeBridgeBase webToNativeBridgeBase, Context context) {
        webToNativeBridgeBase.appContext = context;
    }

    public static void b(WebToNativeBridgeBase webToNativeBridgeBase, InterfaceC1117b interfaceC1117b) {
        webToNativeBridgeBase.biometrics = interfaceC1117b;
    }

    public static void c(WebToNativeBridgeBase webToNativeBridgeBase, Y3.a aVar) {
        webToNativeBridgeBase.logger = aVar;
    }

    public static void d(WebToNativeBridgeBase webToNativeBridgeBase, Y y4) {
        webToNativeBridgeBase.scalpController = y4;
    }

    public static void e(WebToNativeBridgeBase webToNativeBridgeBase, X3.d dVar) {
        webToNativeBridgeBase.storage = dVar;
    }

    public static void f(WebToNativeBridgeBase webToNativeBridgeBase, Z z4) {
        webToNativeBridgeBase.swid = z4;
    }

    public static void g(WebToNativeBridgeBase webToNativeBridgeBase, b4.n nVar) {
        webToNativeBridgeBase.tracker = nVar;
    }
}
