package com.disney.wdpro.ma.orion.ui.party.cancel.di.activity;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionCancelPartyActivityModule_ProvideDefaultPeptasiaIconColorFactory implements e<Integer> {
    private final j<Context> contextProvider;
    private final OrionCancelPartyActivityModule module;

    private OrionCancelPartyActivityModule_ProvideDefaultPeptasiaIconColorFactory(OrionCancelPartyActivityModule orionCancelPartyActivityModule, j<Context> jVar) {
        this.module = orionCancelPartyActivityModule;
        this.contextProvider = jVar;
    }

    public static OrionCancelPartyActivityModule_ProvideDefaultPeptasiaIconColorFactory create(OrionCancelPartyActivityModule orionCancelPartyActivityModule, j<Context> jVar) {
        return new OrionCancelPartyActivityModule_ProvideDefaultPeptasiaIconColorFactory(orionCancelPartyActivityModule, jVar);
    }

    public static int provideDefaultPeptasiaIconColor(OrionCancelPartyActivityModule orionCancelPartyActivityModule, Context context) {
        return orionCancelPartyActivityModule.provideDefaultPeptasiaIconColor(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Integer m603get() {
        return Integer.valueOf(provideDefaultPeptasiaIconColor(this.module, (Context) this.contextProvider.get()));
    }
}
