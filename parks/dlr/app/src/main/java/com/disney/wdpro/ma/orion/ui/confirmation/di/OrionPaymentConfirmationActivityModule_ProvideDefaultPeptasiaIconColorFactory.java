package com.disney.wdpro.ma.orion.ui.confirmation.di;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPaymentConfirmationActivityModule_ProvideDefaultPeptasiaIconColorFactory implements e<Integer> {
    private final j<Context> contextProvider;
    private final OrionPaymentConfirmationActivityModule module;

    private OrionPaymentConfirmationActivityModule_ProvideDefaultPeptasiaIconColorFactory(OrionPaymentConfirmationActivityModule orionPaymentConfirmationActivityModule, j<Context> jVar) {
        this.module = orionPaymentConfirmationActivityModule;
        this.contextProvider = jVar;
    }

    public static OrionPaymentConfirmationActivityModule_ProvideDefaultPeptasiaIconColorFactory create(OrionPaymentConfirmationActivityModule orionPaymentConfirmationActivityModule, j<Context> jVar) {
        return new OrionPaymentConfirmationActivityModule_ProvideDefaultPeptasiaIconColorFactory(orionPaymentConfirmationActivityModule, jVar);
    }

    public static int provideDefaultPeptasiaIconColor(OrionPaymentConfirmationActivityModule orionPaymentConfirmationActivityModule, Context context) {
        return orionPaymentConfirmationActivityModule.provideDefaultPeptasiaIconColor(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Integer m74get() {
        return Integer.valueOf(provideDefaultPeptasiaIconColor(this.module, (Context) this.contextProvider.get()));
    }
}
