package com.disney.wdpro.ma.orion.ui.review.flex.booking.adapter.delegates;

import jm0.e;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionFlexModsReviewDetailsDelegateAdapter_Factory implements e<OrionFlexModsReviewDetailsDelegateAdapter> {

    private static final class InstanceHolder {
        static final OrionFlexModsReviewDetailsDelegateAdapter_Factory INSTANCE = new OrionFlexModsReviewDetailsDelegateAdapter_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionFlexModsReviewDetailsDelegateAdapter_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionFlexModsReviewDetailsDelegateAdapter newInstance() {
        return new OrionFlexModsReviewDetailsDelegateAdapter();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexModsReviewDetailsDelegateAdapter m831get() {
        return newInstance();
    }
}
