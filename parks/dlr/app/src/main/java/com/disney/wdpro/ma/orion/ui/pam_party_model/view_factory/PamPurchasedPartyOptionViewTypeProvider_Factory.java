package com.disney.wdpro.ma.orion.ui.pam_party_model.view_factory;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class PamPurchasedPartyOptionViewTypeProvider_Factory implements e<PamPurchasedPartyOptionViewTypeProvider> {

    private static final class InstanceHolder {
        static final PamPurchasedPartyOptionViewTypeProvider_Factory INSTANCE = new PamPurchasedPartyOptionViewTypeProvider_Factory();

        private InstanceHolder() {
        }
    }

    public static PamPurchasedPartyOptionViewTypeProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PamPurchasedPartyOptionViewTypeProvider newInstance() {
        return new PamPurchasedPartyOptionViewTypeProvider();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PamPurchasedPartyOptionViewTypeProvider m599get() {
        return newInstance();
    }
}
