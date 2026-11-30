package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.di;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2PurchaseActivityModule_ProvideDefaultPeptasiaIconColorFactory implements e<Integer> {
    private final j<Context> contextProvider;
    private final OrionGeniePlusV2PurchaseActivityModule module;

    private OrionGeniePlusV2PurchaseActivityModule_ProvideDefaultPeptasiaIconColorFactory(OrionGeniePlusV2PurchaseActivityModule orionGeniePlusV2PurchaseActivityModule, j<Context> jVar) {
        this.module = orionGeniePlusV2PurchaseActivityModule;
        this.contextProvider = jVar;
    }

    public static OrionGeniePlusV2PurchaseActivityModule_ProvideDefaultPeptasiaIconColorFactory create(OrionGeniePlusV2PurchaseActivityModule orionGeniePlusV2PurchaseActivityModule, j<Context> jVar) {
        return new OrionGeniePlusV2PurchaseActivityModule_ProvideDefaultPeptasiaIconColorFactory(orionGeniePlusV2PurchaseActivityModule, jVar);
    }

    public static int provideDefaultPeptasiaIconColor(OrionGeniePlusV2PurchaseActivityModule orionGeniePlusV2PurchaseActivityModule, Context context) {
        return orionGeniePlusV2PurchaseActivityModule.provideDefaultPeptasiaIconColor(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Integer m736get() {
        return Integer.valueOf(provideDefaultPeptasiaIconColor(this.module, (Context) this.contextProvider.get()));
    }
}
