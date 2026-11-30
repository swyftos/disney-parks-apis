package com.disney.wdpro.recommender.cms.myday_banners.ll_bundle_banner;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderLLBundleBannerContentMapper_Factory implements e<RecommenderLLBundleBannerContentMapper> {

    private static final class InstanceHolder {
        static final RecommenderLLBundleBannerContentMapper_Factory INSTANCE = new RecommenderLLBundleBannerContentMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static RecommenderLLBundleBannerContentMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RecommenderLLBundleBannerContentMapper newInstance() {
        return new RecommenderLLBundleBannerContentMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderLLBundleBannerContentMapper m15get() {
        return newInstance();
    }
}
