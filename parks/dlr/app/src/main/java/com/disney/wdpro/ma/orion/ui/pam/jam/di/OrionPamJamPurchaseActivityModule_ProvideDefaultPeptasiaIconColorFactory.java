package com.disney.wdpro.ma.orion.ui.pam.jam.di;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPamJamPurchaseActivityModule_ProvideDefaultPeptasiaIconColorFactory implements e<Integer> {
    private final j<Context> contextProvider;
    private final OrionPamJamPurchaseActivityModule module;

    private OrionPamJamPurchaseActivityModule_ProvideDefaultPeptasiaIconColorFactory(OrionPamJamPurchaseActivityModule orionPamJamPurchaseActivityModule, j<Context> jVar) {
        this.module = orionPamJamPurchaseActivityModule;
        this.contextProvider = jVar;
    }

    public static OrionPamJamPurchaseActivityModule_ProvideDefaultPeptasiaIconColorFactory create(OrionPamJamPurchaseActivityModule orionPamJamPurchaseActivityModule, j<Context> jVar) {
        return new OrionPamJamPurchaseActivityModule_ProvideDefaultPeptasiaIconColorFactory(orionPamJamPurchaseActivityModule, jVar);
    }

    public static int provideDefaultPeptasiaIconColor(OrionPamJamPurchaseActivityModule orionPamJamPurchaseActivityModule, Context context) {
        return orionPamJamPurchaseActivityModule.provideDefaultPeptasiaIconColor(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Integer m554get() {
        return Integer.valueOf(provideDefaultPeptasiaIconColor(this.module, (Context) this.contextProvider.get()));
    }
}
