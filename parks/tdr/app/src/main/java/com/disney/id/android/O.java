package com.disney.id.android;

import android.content.Context;
import com.disney.id.android.services.GCService;

/* JADX INFO: compiled from: OneIDSession_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class O {
    public static void a(OneIDSession oneIDSession, Context context) {
        oneIDSession.appContext = context;
    }

    public static void b(OneIDSession oneIDSession, InterfaceC1121f interfaceC1121f) {
        oneIDSession.configHandler = interfaceC1121f;
    }

    public static void c(OneIDSession oneIDSession, InterfaceC1123h interfaceC1123h) {
        oneIDSession.connectivity = interfaceC1123h;
    }

    public static void d(OneIDSession oneIDSession, GCService gCService) {
        oneIDSession.gcService = gCService;
    }

    public static void e(OneIDSession oneIDSession, InterfaceC1126k interfaceC1126k) {
        oneIDSession.guestHandler = interfaceC1126k;
    }

    public static void f(OneIDSession oneIDSession, InterfaceC1127l interfaceC1127l) {
        oneIDSession.headlessListenerHolder = interfaceC1127l;
    }

    public static void g(OneIDSession oneIDSession, Y3.a aVar) {
        oneIDSession.logger = aVar;
    }

    public static void h(OneIDSession oneIDSession, X3.c cVar) {
        oneIDSession.oneIdStorage = cVar;
    }

    public static void i(OneIDSession oneIDSession, V v4) {
        oneIDSession.recoveryContext = v4;
    }

    public static void j(OneIDSession oneIDSession, Y y4) {
        oneIDSession.scalpController = y4;
    }

    public static void k(OneIDSession oneIDSession, X3.d dVar) {
        oneIDSession.storage = dVar;
    }

    public static void l(OneIDSession oneIDSession, Z z4) {
        oneIDSession.swid = z4;
    }

    public static void m(OneIDSession oneIDSession, b4.n nVar) {
        oneIDSession.tracker = nVar;
    }
}
