package com.disney.wdpro.ma.orion.payments.di;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class OrionPaymentAssetViewModule_ProvideDefaultPeptasiaIconColorFactory implements e<Integer> {
    private final j<Context> contextProvider;
    private final OrionPaymentAssetViewModule module;

    private OrionPaymentAssetViewModule_ProvideDefaultPeptasiaIconColorFactory(OrionPaymentAssetViewModule orionPaymentAssetViewModule, j<Context> jVar) {
        this.module = orionPaymentAssetViewModule;
        this.contextProvider = jVar;
    }

    public static OrionPaymentAssetViewModule_ProvideDefaultPeptasiaIconColorFactory create(OrionPaymentAssetViewModule orionPaymentAssetViewModule, j<Context> jVar) {
        return new OrionPaymentAssetViewModule_ProvideDefaultPeptasiaIconColorFactory(orionPaymentAssetViewModule, jVar);
    }

    public static int provideDefaultPeptasiaIconColor(OrionPaymentAssetViewModule orionPaymentAssetViewModule, Context context) {
        return orionPaymentAssetViewModule.provideDefaultPeptasiaIconColor(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Integer m8get() {
        return Integer.valueOf(provideDefaultPeptasiaIconColor(this.module, (Context) this.contextProvider.get()));
    }
}
