package com.disney.wdpro.eservices_ui.olci.ui.adapters.review;

import android.content.Context;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ReviewPinsAdapter_Factory implements tk0.e<ReviewPinsAdapter> {
    private final j<Context> contextProvider;

    private ReviewPinsAdapter_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static ReviewPinsAdapter_Factory create(j<Context> jVar) {
        return new ReviewPinsAdapter_Factory(jVar);
    }

    public static ReviewPinsAdapter newInstance(Context context) {
        return new ReviewPinsAdapter(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReviewPinsAdapter m295get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
