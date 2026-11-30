package com.disney.wdpro.ma.orion.ui.pam_party_model.di;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class PamPurchasedPartyModalFragmentModule_ProvideDefaultPeptasiaIconColorFactory implements e<Integer> {
    private final j<Context> contextProvider;
    private final PamPurchasedPartyModalFragmentModule module;

    private PamPurchasedPartyModalFragmentModule_ProvideDefaultPeptasiaIconColorFactory(PamPurchasedPartyModalFragmentModule pamPurchasedPartyModalFragmentModule, j<Context> jVar) {
        this.module = pamPurchasedPartyModalFragmentModule;
        this.contextProvider = jVar;
    }

    public static PamPurchasedPartyModalFragmentModule_ProvideDefaultPeptasiaIconColorFactory create(PamPurchasedPartyModalFragmentModule pamPurchasedPartyModalFragmentModule, j<Context> jVar) {
        return new PamPurchasedPartyModalFragmentModule_ProvideDefaultPeptasiaIconColorFactory(pamPurchasedPartyModalFragmentModule, jVar);
    }

    public static int provideDefaultPeptasiaIconColor(PamPurchasedPartyModalFragmentModule pamPurchasedPartyModalFragmentModule, Context context) {
        return pamPurchasedPartyModalFragmentModule.provideDefaultPeptasiaIconColor(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Integer m591get() {
        return Integer.valueOf(provideDefaultPeptasiaIconColor(this.module, (Context) this.contextProvider.get()));
    }
}
