package com.disney.wdpro.ma.support.review_selection.adapter.delegates;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public final class MAReviewExperienceDetailsPriceDelegateAdapter_Factory implements e<MAReviewExperienceDetailsPriceDelegateAdapter> {

    private static final class InstanceHolder {
        static final MAReviewExperienceDetailsPriceDelegateAdapter_Factory INSTANCE = new MAReviewExperienceDetailsPriceDelegateAdapter_Factory();

        private InstanceHolder() {
        }
    }

    public static MAReviewExperienceDetailsPriceDelegateAdapter_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MAReviewExperienceDetailsPriceDelegateAdapter newInstance() {
        return new MAReviewExperienceDetailsPriceDelegateAdapter();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAReviewExperienceDetailsPriceDelegateAdapter m7get() {
        return newInstance();
    }
}
