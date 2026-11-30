package com.disney.wdpro.opp.dine.restaurant.utils;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class AnalyticsResourceWrapper_Factory implements e<AnalyticsResourceWrapper> {
    private final j<Context> contextProvider;

    private AnalyticsResourceWrapper_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static AnalyticsResourceWrapper_Factory create(j<Context> jVar) {
        return new AnalyticsResourceWrapper_Factory(jVar);
    }

    public static AnalyticsResourceWrapper newInstance(Context context) {
        return new AnalyticsResourceWrapper(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AnalyticsResourceWrapper m369get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
