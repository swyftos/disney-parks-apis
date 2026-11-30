package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.disney.wdpro.eservices_ui.commons.manager.ReservationRetriever;
import com.disney.wdpro.reservation_mods.ReservationModsConfiguration;

/* JADX INFO: loaded from: classes32.dex */
public final class h1 implements jm0.e<ReservationModsConfiguration> {
    private final jm0.j<Context> contextProvider;
    private final m0 module;
    private final jm0.j<ReservationRetriever> reservationRetrieverProvider;
    private final jm0.j<com.disney.wdpro.commons.settings.b> settingsProvider;

    private h1(m0 m0Var, jm0.j<ReservationRetriever> jVar, jm0.j<com.disney.wdpro.commons.settings.b> jVar2, jm0.j<Context> jVar3) {
        this.module = m0Var;
        this.reservationRetrieverProvider = jVar;
        this.settingsProvider = jVar2;
        this.contextProvider = jVar3;
    }

    public static h1 a(m0 m0Var, jm0.j<ReservationRetriever> jVar, jm0.j<com.disney.wdpro.commons.settings.b> jVar2, jm0.j<Context> jVar3) {
        return new h1(m0Var, jVar, jVar2, jVar3);
    }

    public static ReservationModsConfiguration c(m0 m0Var, ReservationRetriever reservationRetriever, com.disney.wdpro.commons.settings.b bVar, Context context) {
        return (ReservationModsConfiguration) jm0.i.e(m0Var.y(reservationRetriever, bVar, context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ReservationModsConfiguration get() {
        return c(this.module, (ReservationRetriever) this.reservationRetrieverProvider.get(), (com.disney.wdpro.commons.settings.b) this.settingsProvider.get(), (Context) this.contextProvider.get());
    }
}
