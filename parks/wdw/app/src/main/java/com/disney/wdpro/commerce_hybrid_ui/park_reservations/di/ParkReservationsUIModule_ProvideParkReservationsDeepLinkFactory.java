package com.disney.wdpro.commerce_hybrid_ui.park_reservations.di;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.c0;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes35.dex */
public final class ParkReservationsUIModule_ProvideParkReservationsDeepLinkFactory implements e<c0> {
    private final j<Context> contextProvider;
    private final ParkReservationsUIModule module;

    private ParkReservationsUIModule_ProvideParkReservationsDeepLinkFactory(ParkReservationsUIModule parkReservationsUIModule, j<Context> jVar) {
        this.module = parkReservationsUIModule;
        this.contextProvider = jVar;
    }

    public static ParkReservationsUIModule_ProvideParkReservationsDeepLinkFactory create(ParkReservationsUIModule parkReservationsUIModule, j<Context> jVar) {
        return new ParkReservationsUIModule_ProvideParkReservationsDeepLinkFactory(parkReservationsUIModule, jVar);
    }

    public static c0 provideParkReservationsDeepLink(ParkReservationsUIModule parkReservationsUIModule, Context context) {
        return (c0) i.e(parkReservationsUIModule.provideParkReservationsDeepLink(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c0 m29get() {
        return provideParkReservationsDeepLink(this.module, (Context) this.contextProvider.get());
    }
}
