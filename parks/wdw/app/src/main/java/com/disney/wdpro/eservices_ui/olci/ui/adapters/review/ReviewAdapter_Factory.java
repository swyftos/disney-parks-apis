package com.disney.wdpro.eservices_ui.olci.ui.adapters.review;

import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ReviewAdapter_Factory implements jm0.e<ReviewAdapter> {
    private final j<ReviewDelegateAdapterFactory> factoryProvider;

    private ReviewAdapter_Factory(j<ReviewDelegateAdapterFactory> jVar) {
        this.factoryProvider = jVar;
    }

    public static ReviewAdapter_Factory create(j<ReviewDelegateAdapterFactory> jVar) {
        return new ReviewAdapter_Factory(jVar);
    }

    public static ReviewAdapter newInstance(ReviewDelegateAdapterFactory reviewDelegateAdapterFactory) {
        return new ReviewAdapter(reviewDelegateAdapterFactory);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReviewAdapter m188get() {
        return newInstance((ReviewDelegateAdapterFactory) this.factoryProvider.get());
    }
}
