package com.disney.wdpro.ma.orion.ui.party.change.di.activity;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionChangePartyActivityModule_ProvideDefaultPeptasiaIconColorFactory implements e<Integer> {
    private final j<Context> contextProvider;
    private final OrionChangePartyActivityModule module;

    private OrionChangePartyActivityModule_ProvideDefaultPeptasiaIconColorFactory(OrionChangePartyActivityModule orionChangePartyActivityModule, j<Context> jVar) {
        this.module = orionChangePartyActivityModule;
        this.contextProvider = jVar;
    }

    public static OrionChangePartyActivityModule_ProvideDefaultPeptasiaIconColorFactory create(OrionChangePartyActivityModule orionChangePartyActivityModule, j<Context> jVar) {
        return new OrionChangePartyActivityModule_ProvideDefaultPeptasiaIconColorFactory(orionChangePartyActivityModule, jVar);
    }

    public static int provideDefaultPeptasiaIconColor(OrionChangePartyActivityModule orionChangePartyActivityModule, Context context) {
        return orionChangePartyActivityModule.provideDefaultPeptasiaIconColor(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Integer m620get() {
        return Integer.valueOf(provideDefaultPeptasiaIconColor(this.module, (Context) this.contextProvider.get()));
    }
}
