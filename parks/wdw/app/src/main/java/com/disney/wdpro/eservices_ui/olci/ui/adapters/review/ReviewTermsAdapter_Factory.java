package com.disney.wdpro.eservices_ui.olci.ui.adapters.review;

/* JADX INFO: loaded from: classes3.dex */
public final class ReviewTermsAdapter_Factory implements jm0.e<ReviewTermsAdapter> {

    private static final class InstanceHolder {
        static final ReviewTermsAdapter_Factory INSTANCE = new ReviewTermsAdapter_Factory();

        private InstanceHolder() {
        }
    }

    public static ReviewTermsAdapter_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ReviewTermsAdapter newInstance() {
        return new ReviewTermsAdapter();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReviewTermsAdapter m200get() {
        return newInstance();
    }
}
