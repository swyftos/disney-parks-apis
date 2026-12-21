package com.disney.id.android;

import android.content.Context;
import com.disney.id.android.services.GCService;

/* JADX INFO: compiled from: OneIDSession_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class O {
    public static void a(OneIDSession oneIDSession, Context context) {
        oneIDSession.appContext = context;
    }

    public static void b(OneIDSession oneIDSession, InterfaceC2537f interfaceC2537f) {
        oneIDSession.configHandler = interfaceC2537f;
    }

    public static void c(OneIDSession oneIDSession, InterfaceC2539h interfaceC2539h) {
        oneIDSession.connectivity = interfaceC2539h;
    }

    public static void d(OneIDSession oneIDSession, GCService gCService) {
        oneIDSession.gcService = gCService;
    }

    public static void e(OneIDSession oneIDSession, InterfaceC2542k interfaceC2542k) {
        oneIDSession.guestHandler = interfaceC2542k;
    }

    public static void f(OneIDSession oneIDSession, InterfaceC2543l interfaceC2543l) {
        oneIDSession.headlessListenerHolder = interfaceC2543l;
    }

    public static void g(OneIDSession oneIDSession, X3.a aVar) {
        oneIDSession.logger = aVar;
    }

    public static void h(OneIDSession oneIDSession, W3.c cVar) {
        oneIDSession.oneIdStorage = cVar;
    }

    public static void i(OneIDSession oneIDSession, V v10) {
        oneIDSession.recoveryContext = v10;
    }

    public static void j(OneIDSession oneIDSession, Y y10) {
        oneIDSession.scalpController = y10;
    }

    public static void k(OneIDSession oneIDSession, W3.d dVar) {
        oneIDSession.storage = dVar;
    }

    public static void l(OneIDSession oneIDSession, Z z10) {
        oneIDSession.swid = z10;
    }

    public static void m(OneIDSession oneIDSession, p005a4.n nVar) {
        oneIDSession.tracker = nVar;
    }
}
