package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.di;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class PamPurchasedEntitlementModalFragmentModule_ProvideDefaultPeptasiaIconColorFactory implements e<Integer> {
    private final j<Context> contextProvider;
    private final PamPurchasedEntitlementModalFragmentModule module;

    private PamPurchasedEntitlementModalFragmentModule_ProvideDefaultPeptasiaIconColorFactory(PamPurchasedEntitlementModalFragmentModule pamPurchasedEntitlementModalFragmentModule, j<Context> jVar) {
        this.module = pamPurchasedEntitlementModalFragmentModule;
        this.contextProvider = jVar;
    }

    public static PamPurchasedEntitlementModalFragmentModule_ProvideDefaultPeptasiaIconColorFactory create(PamPurchasedEntitlementModalFragmentModule pamPurchasedEntitlementModalFragmentModule, j<Context> jVar) {
        return new PamPurchasedEntitlementModalFragmentModule_ProvideDefaultPeptasiaIconColorFactory(pamPurchasedEntitlementModalFragmentModule, jVar);
    }

    public static int provideDefaultPeptasiaIconColor(PamPurchasedEntitlementModalFragmentModule pamPurchasedEntitlementModalFragmentModule, Context context) {
        return pamPurchasedEntitlementModalFragmentModule.provideDefaultPeptasiaIconColor(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Integer m800get() {
        return Integer.valueOf(provideDefaultPeptasiaIconColor(this.module, (Context) this.contextProvider.get()));
    }
}
