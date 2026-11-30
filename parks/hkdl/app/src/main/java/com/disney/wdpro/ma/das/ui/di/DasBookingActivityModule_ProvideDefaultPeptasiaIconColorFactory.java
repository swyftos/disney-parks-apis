package com.disney.wdpro.ma.das.ui.di;

import android.content.Context;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasBookingActivityModule_ProvideDefaultPeptasiaIconColorFactory implements e<Integer> {
    private final j<Context> contextProvider;
    private final DasBookingActivityModule module;

    private DasBookingActivityModule_ProvideDefaultPeptasiaIconColorFactory(DasBookingActivityModule dasBookingActivityModule, j<Context> jVar) {
        this.module = dasBookingActivityModule;
        this.contextProvider = jVar;
    }

    public static DasBookingActivityModule_ProvideDefaultPeptasiaIconColorFactory create(DasBookingActivityModule dasBookingActivityModule, j<Context> jVar) {
        return new DasBookingActivityModule_ProvideDefaultPeptasiaIconColorFactory(dasBookingActivityModule, jVar);
    }

    public static int provideDefaultPeptasiaIconColor(DasBookingActivityModule dasBookingActivityModule, Context context) {
        return dasBookingActivityModule.provideDefaultPeptasiaIconColor(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Integer m200get() {
        return Integer.valueOf(provideDefaultPeptasiaIconColor(this.module, (Context) this.contextProvider.get()));
    }
}
