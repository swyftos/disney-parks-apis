package com.disney.wdpro.eservices_ui.olci.ui.adapters.review;

import android.content.Context;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ReviewServiceYourWayAdapter_Factory implements jm0.e<ReviewServiceYourWayAdapter> {
    private final j<Context> contextProvider;

    private ReviewServiceYourWayAdapter_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static ReviewServiceYourWayAdapter_Factory create(j<Context> jVar) {
        return new ReviewServiceYourWayAdapter_Factory(jVar);
    }

    public static ReviewServiceYourWayAdapter newInstance(Context context) {
        return new ReviewServiceYourWayAdapter(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReviewServiceYourWayAdapter m199get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
