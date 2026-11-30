package com.disney.wdpro.ma.orion.ui.pam_party_model.di;

import com.disney.wdpro.ma.support.banner.MABannerFactory;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes14.dex */
public final class PamPurchasedPartyModalFragmentModule_ProvideBannerImplementationFactory implements e<MABannerFactory> {
    private final PamPurchasedPartyModalFragmentModule module;

    private PamPurchasedPartyModalFragmentModule_ProvideBannerImplementationFactory(PamPurchasedPartyModalFragmentModule pamPurchasedPartyModalFragmentModule) {
        this.module = pamPurchasedPartyModalFragmentModule;
    }

    public static PamPurchasedPartyModalFragmentModule_ProvideBannerImplementationFactory create(PamPurchasedPartyModalFragmentModule pamPurchasedPartyModalFragmentModule) {
        return new PamPurchasedPartyModalFragmentModule_ProvideBannerImplementationFactory(pamPurchasedPartyModalFragmentModule);
    }

    public static MABannerFactory provideBannerImplementation(PamPurchasedPartyModalFragmentModule pamPurchasedPartyModalFragmentModule) {
        return (MABannerFactory) i.e(pamPurchasedPartyModalFragmentModule.provideBannerImplementation());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MABannerFactory m587get() {
        return provideBannerImplementation(this.module);
    }
}
