package com.disney.wdpro.eservices_ui.olci.ui.adapters.review;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ReviewPetPolicyAdapter_Factory implements tk0.e<ReviewPetPolicyAdapter> {

    private static final class InstanceHolder {
        static final ReviewPetPolicyAdapter_Factory INSTANCE = new ReviewPetPolicyAdapter_Factory();

        private InstanceHolder() {
        }
    }

    public static ReviewPetPolicyAdapter_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ReviewPetPolicyAdapter newInstance() {
        return new ReviewPetPolicyAdapter();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReviewPetPolicyAdapter m294get() {
        return newInstance();
    }
}
