package com.disney.wdpro.ma.orion.ui.before_we_get_started.di;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPamBWGSModule_ProvideDefaultPeptasiaIconColorFactory implements e<Integer> {
    private final j<Context> contextProvider;
    private final OrionPamBWGSModule module;

    private OrionPamBWGSModule_ProvideDefaultPeptasiaIconColorFactory(OrionPamBWGSModule orionPamBWGSModule, j<Context> jVar) {
        this.module = orionPamBWGSModule;
        this.contextProvider = jVar;
    }

    public static OrionPamBWGSModule_ProvideDefaultPeptasiaIconColorFactory create(OrionPamBWGSModule orionPamBWGSModule, j<Context> jVar) {
        return new OrionPamBWGSModule_ProvideDefaultPeptasiaIconColorFactory(orionPamBWGSModule, jVar);
    }

    public static int provideDefaultPeptasiaIconColor(OrionPamBWGSModule orionPamBWGSModule, Context context) {
        return orionPamBWGSModule.provideDefaultPeptasiaIconColor(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Integer m2get() {
        return Integer.valueOf(provideDefaultPeptasiaIconColor(this.module, (Context) this.contextProvider.get()));
    }
}
