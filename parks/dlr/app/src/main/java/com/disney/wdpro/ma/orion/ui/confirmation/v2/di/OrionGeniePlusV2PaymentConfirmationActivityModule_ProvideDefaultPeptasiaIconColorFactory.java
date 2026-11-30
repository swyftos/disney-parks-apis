package com.disney.wdpro.ma.orion.ui.confirmation.v2.di;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2PaymentConfirmationActivityModule_ProvideDefaultPeptasiaIconColorFactory implements e<Integer> {
    private final j<Context> contextProvider;
    private final OrionGeniePlusV2PaymentConfirmationActivityModule module;

    private OrionGeniePlusV2PaymentConfirmationActivityModule_ProvideDefaultPeptasiaIconColorFactory(OrionGeniePlusV2PaymentConfirmationActivityModule orionGeniePlusV2PaymentConfirmationActivityModule, j<Context> jVar) {
        this.module = orionGeniePlusV2PaymentConfirmationActivityModule;
        this.contextProvider = jVar;
    }

    public static OrionGeniePlusV2PaymentConfirmationActivityModule_ProvideDefaultPeptasiaIconColorFactory create(OrionGeniePlusV2PaymentConfirmationActivityModule orionGeniePlusV2PaymentConfirmationActivityModule, j<Context> jVar) {
        return new OrionGeniePlusV2PaymentConfirmationActivityModule_ProvideDefaultPeptasiaIconColorFactory(orionGeniePlusV2PaymentConfirmationActivityModule, jVar);
    }

    public static int provideDefaultPeptasiaIconColor(OrionGeniePlusV2PaymentConfirmationActivityModule orionGeniePlusV2PaymentConfirmationActivityModule, Context context) {
        return orionGeniePlusV2PaymentConfirmationActivityModule.provideDefaultPeptasiaIconColor(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Integer m92get() {
        return Integer.valueOf(provideDefaultPeptasiaIconColor(this.module, (Context) this.contextProvider.get()));
    }
}
