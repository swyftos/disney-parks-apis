package com.disney.wdpro.eservices_ui.olci.ui.adapters.review;

import android.content.Context;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ReviewNotificationsAdapter_Factory implements tk0.e<ReviewNotificationsAdapter> {
    private final j<Context> contextProvider;

    private ReviewNotificationsAdapter_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static ReviewNotificationsAdapter_Factory create(j<Context> jVar) {
        return new ReviewNotificationsAdapter_Factory(jVar);
    }

    public static ReviewNotificationsAdapter newInstance(Context context) {
        return new ReviewNotificationsAdapter(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReviewNotificationsAdapter m293get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
