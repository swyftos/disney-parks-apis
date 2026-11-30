package com.disney.wdpro.ma.orion.ui.booking.flex.di;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexBookingActivityModule_ProvideDefaultPeptasiaIconColorFactory implements e<Integer> {
    private final j<Context> contextProvider;
    private final OrionFlexBookingActivityModule module;

    private OrionFlexBookingActivityModule_ProvideDefaultPeptasiaIconColorFactory(OrionFlexBookingActivityModule orionFlexBookingActivityModule, j<Context> jVar) {
        this.module = orionFlexBookingActivityModule;
        this.contextProvider = jVar;
    }

    public static OrionFlexBookingActivityModule_ProvideDefaultPeptasiaIconColorFactory create(OrionFlexBookingActivityModule orionFlexBookingActivityModule, j<Context> jVar) {
        return new OrionFlexBookingActivityModule_ProvideDefaultPeptasiaIconColorFactory(orionFlexBookingActivityModule, jVar);
    }

    public static int provideDefaultPeptasiaIconColor(OrionFlexBookingActivityModule orionFlexBookingActivityModule, Context context) {
        return orionFlexBookingActivityModule.provideDefaultPeptasiaIconColor(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Integer m33get() {
        return Integer.valueOf(provideDefaultPeptasiaIconColor(this.module, (Context) this.contextProvider.get()));
    }
}
