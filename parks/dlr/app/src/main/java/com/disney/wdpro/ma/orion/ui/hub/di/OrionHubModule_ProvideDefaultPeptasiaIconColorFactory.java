package com.disney.wdpro.ma.orion.ui.hub.di;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionHubModule_ProvideDefaultPeptasiaIconColorFactory implements e<Integer> {
    private final j<Context> contextProvider;
    private final OrionHubModule module;

    private OrionHubModule_ProvideDefaultPeptasiaIconColorFactory(OrionHubModule orionHubModule, j<Context> jVar) {
        this.module = orionHubModule;
        this.contextProvider = jVar;
    }

    public static OrionHubModule_ProvideDefaultPeptasiaIconColorFactory create(OrionHubModule orionHubModule, j<Context> jVar) {
        return new OrionHubModule_ProvideDefaultPeptasiaIconColorFactory(orionHubModule, jVar);
    }

    public static int provideDefaultPeptasiaIconColor(OrionHubModule orionHubModule, Context context) {
        return orionHubModule.provideDefaultPeptasiaIconColor(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Integer m433get() {
        return Integer.valueOf(provideDefaultPeptasiaIconColor(this.module, (Context) this.contextProvider.get()));
    }
}
