package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.adapter.delegates;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MARedeemComposableDelegateAdapter_Factory implements tk0.e<MARedeemComposableDelegateAdapter> {

    private static final class InstanceHolder {
        static final MARedeemComposableDelegateAdapter_Factory INSTANCE = new MARedeemComposableDelegateAdapter_Factory();

        private InstanceHolder() {
        }
    }

    public static MARedeemComposableDelegateAdapter_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MARedeemComposableDelegateAdapter newInstance() {
        return new MARedeemComposableDelegateAdapter();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MARedeemComposableDelegateAdapter m380get() {
        return newInstance();
    }
}
