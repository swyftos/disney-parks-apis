package com.disney.wdpro.ma.das.ui.booking.review_confirm.model;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasGuestModelToReviewSelectionGuestModelTransformer_Factory implements e<DasGuestModelToReviewSelectionGuestModelTransformer> {

    private static final class InstanceHolder {
        static final DasGuestModelToReviewSelectionGuestModelTransformer_Factory INSTANCE = new DasGuestModelToReviewSelectionGuestModelTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static DasGuestModelToReviewSelectionGuestModelTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DasGuestModelToReviewSelectionGuestModelTransformer newInstance() {
        return new DasGuestModelToReviewSelectionGuestModelTransformer();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasGuestModelToReviewSelectionGuestModelTransformer m128get() {
        return newInstance();
    }
}
