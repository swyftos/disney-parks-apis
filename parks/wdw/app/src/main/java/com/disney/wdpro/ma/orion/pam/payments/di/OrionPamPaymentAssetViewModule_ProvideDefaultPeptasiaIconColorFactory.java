package com.disney.wdpro.ma.orion.pam.payments.di;

import android.content.Context;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes10.dex */
public final class OrionPamPaymentAssetViewModule_ProvideDefaultPeptasiaIconColorFactory implements e<Integer> {
    private final j<Context> contextProvider;
    private final OrionPamPaymentAssetViewModule module;

    private OrionPamPaymentAssetViewModule_ProvideDefaultPeptasiaIconColorFactory(OrionPamPaymentAssetViewModule orionPamPaymentAssetViewModule, j<Context> jVar) {
        this.module = orionPamPaymentAssetViewModule;
        this.contextProvider = jVar;
    }

    public static OrionPamPaymentAssetViewModule_ProvideDefaultPeptasiaIconColorFactory create(OrionPamPaymentAssetViewModule orionPamPaymentAssetViewModule, j<Context> jVar) {
        return new OrionPamPaymentAssetViewModule_ProvideDefaultPeptasiaIconColorFactory(orionPamPaymentAssetViewModule, jVar);
    }

    public static int provideDefaultPeptasiaIconColor(OrionPamPaymentAssetViewModule orionPamPaymentAssetViewModule, Context context) {
        return orionPamPaymentAssetViewModule.provideDefaultPeptasiaIconColor(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Integer m130get() {
        return Integer.valueOf(provideDefaultPeptasiaIconColor(this.module, (Context) this.contextProvider.get()));
    }
}
