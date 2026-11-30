package com.disney.wdpro.opp.dine.common;

import android.content.Context;
import com.disney.wdpro.commons.x;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes16.dex */
public final class OppTimeFormatterImpl_Factory implements e<OppTimeFormatterImpl> {
    private final j<Context> contextProvider;
    private final j<x> timeProvider;

    private OppTimeFormatterImpl_Factory(j<Context> jVar, j<x> jVar2) {
        this.contextProvider = jVar;
        this.timeProvider = jVar2;
    }

    public static OppTimeFormatterImpl_Factory create(j<Context> jVar, j<x> jVar2) {
        return new OppTimeFormatterImpl_Factory(jVar, jVar2);
    }

    public static OppTimeFormatterImpl newInstance(Context context, x xVar) {
        return new OppTimeFormatterImpl(context, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OppTimeFormatterImpl m44get() {
        return newInstance((Context) this.contextProvider.get(), (x) this.timeProvider.get());
    }
}
