package com.disney.wdpro.ma.orion.ui.pam_party_model.di;

import android.content.res.Resources;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class PamPurchasedPartyModalFragmentModule_ProvideResourcesFactory implements e<Resources> {
    private final PamPurchasedPartyModalFragmentModule module;

    private PamPurchasedPartyModalFragmentModule_ProvideResourcesFactory(PamPurchasedPartyModalFragmentModule pamPurchasedPartyModalFragmentModule) {
        this.module = pamPurchasedPartyModalFragmentModule;
    }

    public static PamPurchasedPartyModalFragmentModule_ProvideResourcesFactory create(PamPurchasedPartyModalFragmentModule pamPurchasedPartyModalFragmentModule) {
        return new PamPurchasedPartyModalFragmentModule_ProvideResourcesFactory(pamPurchasedPartyModalFragmentModule);
    }

    public static Resources provideResources(PamPurchasedPartyModalFragmentModule pamPurchasedPartyModalFragmentModule) {
        return (Resources) i.e(pamPurchasedPartyModalFragmentModule.provideResources());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Resources m595get() {
        return provideResources(this.module);
    }
}
