package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLREnvironment;
import com.disney.wdpro.transportation.car_finder_ui.data.remote.service.GuestParkingEnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class wa implements tk0.e<GuestParkingEnvironment> {
    private final tk0.j<DLREnvironment> environmentProvider;
    private final ua module;

    private wa(ua uaVar, tk0.j<DLREnvironment> jVar) {
        this.module = uaVar;
        this.environmentProvider = jVar;
    }

    public static wa a(ua uaVar, tk0.j<DLREnvironment> jVar) {
        return new wa(uaVar, jVar);
    }

    public static GuestParkingEnvironment c(ua uaVar, DLREnvironment dLREnvironment) {
        return (GuestParkingEnvironment) tk0.i.e(uaVar.b(dLREnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public GuestParkingEnvironment get() {
        return c(this.module, (DLREnvironment) this.environmentProvider.get());
    }
}
