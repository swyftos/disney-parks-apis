package com.disney.wdpro.park.fragments;

import javax.inject.Named;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class e2 implements bl0.b<d2> {
    @Named("ioDispatcher")
    public static void a(d2 d2Var, kotlinx.coroutines.l0 l0Var) {
        d2Var.ioDispatcher = l0Var;
    }

    public static void b(d2 d2Var, q20.b bVar) {
        d2Var.moreAdapter = bVar;
    }

    public static void c(d2 d2Var, com.disney.wdpro.commons.n nVar) {
        d2Var.parkAppConfiguration = nVar;
    }

    public static void d(d2 d2Var, androidx.lifecycle.u1.c cVar) {
        d2Var.viewModelFactory = cVar;
    }
}
