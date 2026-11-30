package com.disney.wdpro.ma.orion.ui.pam_party_model.di;

import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes14.dex */
public final class PamPurchasedPartyModalFragmentModule_ProvideCallingClassFactory implements e<String> {
    private final PamPurchasedPartyModalFragmentModule module;

    private PamPurchasedPartyModalFragmentModule_ProvideCallingClassFactory(PamPurchasedPartyModalFragmentModule pamPurchasedPartyModalFragmentModule) {
        this.module = pamPurchasedPartyModalFragmentModule;
    }

    public static PamPurchasedPartyModalFragmentModule_ProvideCallingClassFactory create(PamPurchasedPartyModalFragmentModule pamPurchasedPartyModalFragmentModule) {
        return new PamPurchasedPartyModalFragmentModule_ProvideCallingClassFactory(pamPurchasedPartyModalFragmentModule);
    }

    public static String provideCallingClass(PamPurchasedPartyModalFragmentModule pamPurchasedPartyModalFragmentModule) {
        return (String) i.e(pamPurchasedPartyModalFragmentModule.provideCallingClass());
    }

    public String get() {
        return provideCallingClass(this.module);
    }
}
