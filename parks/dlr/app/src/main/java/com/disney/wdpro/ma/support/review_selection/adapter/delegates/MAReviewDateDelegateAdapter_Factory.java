package com.disney.wdpro.ma.support.review_selection.adapter.delegates;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
public final class MAReviewDateDelegateAdapter_Factory implements e<MAReviewDateDelegateAdapter> {

    private static final class InstanceHolder {
        static final MAReviewDateDelegateAdapter_Factory INSTANCE = new MAReviewDateDelegateAdapter_Factory();

        private InstanceHolder() {
        }
    }

    public static MAReviewDateDelegateAdapter_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MAReviewDateDelegateAdapter newInstance() {
        return new MAReviewDateDelegateAdapter();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAReviewDateDelegateAdapter m37get() {
        return newInstance();
    }
}
