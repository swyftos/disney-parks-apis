package com.disney.wdpro.commerce_hybrid_ui.park_reservations.di;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.a0;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class ParkReservationsUIModule_ProvideParkReservationsDeepLinkFactory implements e<a0> {
    private final j<Context> contextProvider;
    private final ParkReservationsUIModule module;

    private ParkReservationsUIModule_ProvideParkReservationsDeepLinkFactory(ParkReservationsUIModule parkReservationsUIModule, j<Context> jVar) {
        this.module = parkReservationsUIModule;
        this.contextProvider = jVar;
    }

    public static ParkReservationsUIModule_ProvideParkReservationsDeepLinkFactory create(ParkReservationsUIModule parkReservationsUIModule, j<Context> jVar) {
        return new ParkReservationsUIModule_ProvideParkReservationsDeepLinkFactory(parkReservationsUIModule, jVar);
    }

    public static a0 provideParkReservationsDeepLink(ParkReservationsUIModule parkReservationsUIModule, Context context) {
        return (a0) i.e(parkReservationsUIModule.provideParkReservationsDeepLink(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public a0 m40get() {
        return provideParkReservationsDeepLink(this.module, (Context) this.contextProvider.get());
    }
}
