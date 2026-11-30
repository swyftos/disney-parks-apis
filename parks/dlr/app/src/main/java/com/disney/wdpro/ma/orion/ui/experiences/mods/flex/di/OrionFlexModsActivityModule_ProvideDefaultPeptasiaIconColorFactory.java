package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.di;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsActivityModule_ProvideDefaultPeptasiaIconColorFactory implements e<Integer> {
    private final j<Context> contextProvider;
    private final OrionFlexModsActivityModule module;

    private OrionFlexModsActivityModule_ProvideDefaultPeptasiaIconColorFactory(OrionFlexModsActivityModule orionFlexModsActivityModule, j<Context> jVar) {
        this.module = orionFlexModsActivityModule;
        this.contextProvider = jVar;
    }

    public static OrionFlexModsActivityModule_ProvideDefaultPeptasiaIconColorFactory create(OrionFlexModsActivityModule orionFlexModsActivityModule, j<Context> jVar) {
        return new OrionFlexModsActivityModule_ProvideDefaultPeptasiaIconColorFactory(orionFlexModsActivityModule, jVar);
    }

    public static int provideDefaultPeptasiaIconColor(OrionFlexModsActivityModule orionFlexModsActivityModule, Context context) {
        return orionFlexModsActivityModule.provideDefaultPeptasiaIconColor(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Integer m302get() {
        return Integer.valueOf(provideDefaultPeptasiaIconColor(this.module, (Context) this.contextProvider.get()));
    }
}
