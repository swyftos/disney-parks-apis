package com.disney.wdpro.eservices_ui.olci.ui.adapters.review;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ReviewAddressAdapter_Factory implements tk0.e<ReviewAddressAdapter> {

    private static final class InstanceHolder {
        static final ReviewAddressAdapter_Factory INSTANCE = new ReviewAddressAdapter_Factory();

        private InstanceHolder() {
        }
    }

    public static ReviewAddressAdapter_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ReviewAddressAdapter newInstance() {
        return new ReviewAddressAdapter();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReviewAddressAdapter m287get() {
        return newInstance();
    }
}
