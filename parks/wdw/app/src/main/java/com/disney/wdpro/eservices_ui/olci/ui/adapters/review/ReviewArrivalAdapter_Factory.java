package com.disney.wdpro.eservices_ui.olci.ui.adapters.review;

import android.content.Context;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ReviewArrivalAdapter_Factory implements jm0.e<ReviewArrivalAdapter> {
    private final j<Context> contextProvider;

    private ReviewArrivalAdapter_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static ReviewArrivalAdapter_Factory create(j<Context> jVar) {
        return new ReviewArrivalAdapter_Factory(jVar);
    }

    public static ReviewArrivalAdapter newInstance(Context context) {
        return new ReviewArrivalAdapter(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReviewArrivalAdapter m190get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
