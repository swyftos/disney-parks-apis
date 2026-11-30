package com.disney.wdpro.eservices_ui.olci.ui.adapters.review;

import android.content.Context;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ReviewDelegateAdapterFactory_Factory implements jm0.e<ReviewDelegateAdapterFactory> {
    private final j<Context> contextProvider;

    private ReviewDelegateAdapterFactory_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static ReviewDelegateAdapterFactory_Factory create(j<Context> jVar) {
        return new ReviewDelegateAdapterFactory_Factory(jVar);
    }

    public static ReviewDelegateAdapterFactory newInstance(Context context) {
        return new ReviewDelegateAdapterFactory(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReviewDelegateAdapterFactory m192get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
