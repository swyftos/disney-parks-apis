package com.disney.wdpro.opp.dine.review.util;

import android.content.Context;
import com.disney.wdpro.commons.x;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class OppOrderNotificationBuilderImpl_Factory implements e<OppOrderNotificationBuilderImpl> {
    private final j<Context> contextProvider;
    private final j<x> timeProvider;

    private OppOrderNotificationBuilderImpl_Factory(j<x> jVar, j<Context> jVar2) {
        this.timeProvider = jVar;
        this.contextProvider = jVar2;
    }

    public static OppOrderNotificationBuilderImpl_Factory create(j<x> jVar, j<Context> jVar2) {
        return new OppOrderNotificationBuilderImpl_Factory(jVar, jVar2);
    }

    public static OppOrderNotificationBuilderImpl newInstance(x xVar, Context context) {
        return new OppOrderNotificationBuilderImpl(xVar, context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OppOrderNotificationBuilderImpl m418get() {
        return newInstance((x) this.timeProvider.get(), (Context) this.contextProvider.get());
    }
}
