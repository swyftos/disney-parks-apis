package com.disney.wdpro.ma.orion.ui.pam_party_model.view_factory;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class PamPurchasedPartyBookedStatusViewTypeProvider_Factory implements e<PamPurchasedPartyBookedStatusViewTypeProvider> {

    private static final class InstanceHolder {
        static final PamPurchasedPartyBookedStatusViewTypeProvider_Factory INSTANCE = new PamPurchasedPartyBookedStatusViewTypeProvider_Factory();

        private InstanceHolder() {
        }
    }

    public static PamPurchasedPartyBookedStatusViewTypeProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PamPurchasedPartyBookedStatusViewTypeProvider newInstance() {
        return new PamPurchasedPartyBookedStatusViewTypeProvider();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PamPurchasedPartyBookedStatusViewTypeProvider m596get() {
        return newInstance();
    }
}
