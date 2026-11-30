package com.disney.wdpro.eservices_ui.olci.ui.adapters.review;

import android.content.Context;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ReviewRequestsAdapter_Factory implements tk0.e<ReviewRequestsAdapter> {
    private final j<Context> contextProvider;

    private ReviewRequestsAdapter_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static ReviewRequestsAdapter_Factory create(j<Context> jVar) {
        return new ReviewRequestsAdapter_Factory(jVar);
    }

    public static ReviewRequestsAdapter newInstance(Context context) {
        return new ReviewRequestsAdapter(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReviewRequestsAdapter m296get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
