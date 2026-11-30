package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.di.activity;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsChangePartyActivityModule_ProvideDefaultPeptasiaIconColorFactory implements e<Integer> {
    private final j<Context> contextProvider;
    private final OrionFlexModsChangePartyActivityModule module;

    private OrionFlexModsChangePartyActivityModule_ProvideDefaultPeptasiaIconColorFactory(OrionFlexModsChangePartyActivityModule orionFlexModsChangePartyActivityModule, j<Context> jVar) {
        this.module = orionFlexModsChangePartyActivityModule;
        this.contextProvider = jVar;
    }

    public static OrionFlexModsChangePartyActivityModule_ProvideDefaultPeptasiaIconColorFactory create(OrionFlexModsChangePartyActivityModule orionFlexModsChangePartyActivityModule, j<Context> jVar) {
        return new OrionFlexModsChangePartyActivityModule_ProvideDefaultPeptasiaIconColorFactory(orionFlexModsChangePartyActivityModule, jVar);
    }

    public static int provideDefaultPeptasiaIconColor(OrionFlexModsChangePartyActivityModule orionFlexModsChangePartyActivityModule, Context context) {
        return orionFlexModsChangePartyActivityModule.provideDefaultPeptasiaIconColor(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Integer m335get() {
        return Integer.valueOf(provideDefaultPeptasiaIconColor(this.module, (Context) this.contextProvider.get()));
    }
}
