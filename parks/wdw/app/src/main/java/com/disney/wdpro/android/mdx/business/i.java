package com.disney.wdpro.android.mdx.business;

import com.disney.wdpro.eservices_ui.commons.manager.ReservationRetriever;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: classes32.dex */
public final class i implements jm0.e<h> {
    private final jm0.j<l0> coroutineDispatcherProvider;
    private final jm0.j<ReservationRetriever> reservationRetrieverProvider;

    private i(jm0.j<ReservationRetriever> jVar, jm0.j<l0> jVar2) {
        this.reservationRetrieverProvider = jVar;
        this.coroutineDispatcherProvider = jVar2;
    }

    public static i a(jm0.j<ReservationRetriever> jVar, jm0.j<l0> jVar2) {
        return new i(jVar, jVar2);
    }

    public static h c(ReservationRetriever reservationRetriever, l0 l0Var) {
        return new h(reservationRetriever, l0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c((ReservationRetriever) this.reservationRetrieverProvider.get(), (l0) this.coroutineDispatcherProvider.get());
    }
}
