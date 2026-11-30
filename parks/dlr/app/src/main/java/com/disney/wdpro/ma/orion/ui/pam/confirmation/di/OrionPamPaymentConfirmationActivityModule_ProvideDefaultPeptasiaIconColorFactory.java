package com.disney.wdpro.ma.orion.ui.pam.confirmation.di;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPamPaymentConfirmationActivityModule_ProvideDefaultPeptasiaIconColorFactory implements e<Integer> {
    private final j<Context> contextProvider;
    private final OrionPamPaymentConfirmationActivityModule module;

    private OrionPamPaymentConfirmationActivityModule_ProvideDefaultPeptasiaIconColorFactory(OrionPamPaymentConfirmationActivityModule orionPamPaymentConfirmationActivityModule, j<Context> jVar) {
        this.module = orionPamPaymentConfirmationActivityModule;
        this.contextProvider = jVar;
    }

    public static OrionPamPaymentConfirmationActivityModule_ProvideDefaultPeptasiaIconColorFactory create(OrionPamPaymentConfirmationActivityModule orionPamPaymentConfirmationActivityModule, j<Context> jVar) {
        return new OrionPamPaymentConfirmationActivityModule_ProvideDefaultPeptasiaIconColorFactory(orionPamPaymentConfirmationActivityModule, jVar);
    }

    public static int provideDefaultPeptasiaIconColor(OrionPamPaymentConfirmationActivityModule orionPamPaymentConfirmationActivityModule, Context context) {
        return orionPamPaymentConfirmationActivityModule.provideDefaultPeptasiaIconColor(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Integer m535get() {
        return Integer.valueOf(provideDefaultPeptasiaIconColor(this.module, (Context) this.contextProvider.get()));
    }
}
