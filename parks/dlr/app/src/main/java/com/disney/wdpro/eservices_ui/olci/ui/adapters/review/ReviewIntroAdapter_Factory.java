package com.disney.wdpro.eservices_ui.olci.ui.adapters.review;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ReviewIntroAdapter_Factory implements tk0.e<ReviewIntroAdapter> {

    private static final class InstanceHolder {
        static final ReviewIntroAdapter_Factory INSTANCE = new ReviewIntroAdapter_Factory();

        private InstanceHolder() {
        }
    }

    public static ReviewIntroAdapter_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ReviewIntroAdapter newInstance() {
        return new ReviewIntroAdapter();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReviewIntroAdapter m291get() {
        return newInstance();
    }
}
