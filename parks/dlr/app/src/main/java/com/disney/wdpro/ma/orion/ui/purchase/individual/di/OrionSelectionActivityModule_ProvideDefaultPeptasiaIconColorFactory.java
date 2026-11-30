package com.disney.wdpro.ma.orion.ui.purchase.individual.di;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionSelectionActivityModule_ProvideDefaultPeptasiaIconColorFactory implements e<Integer> {
    private final j<Context> contextProvider;
    private final OrionSelectionActivityModule module;

    private OrionSelectionActivityModule_ProvideDefaultPeptasiaIconColorFactory(OrionSelectionActivityModule orionSelectionActivityModule, j<Context> jVar) {
        this.module = orionSelectionActivityModule;
        this.contextProvider = jVar;
    }

    public static OrionSelectionActivityModule_ProvideDefaultPeptasiaIconColorFactory create(OrionSelectionActivityModule orionSelectionActivityModule, j<Context> jVar) {
        return new OrionSelectionActivityModule_ProvideDefaultPeptasiaIconColorFactory(orionSelectionActivityModule, jVar);
    }

    public static int provideDefaultPeptasiaIconColor(OrionSelectionActivityModule orionSelectionActivityModule, Context context) {
        return orionSelectionActivityModule.provideDefaultPeptasiaIconColor(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Integer m770get() {
        return Integer.valueOf(provideDefaultPeptasiaIconColor(this.module, (Context) this.contextProvider.get()));
    }
}
