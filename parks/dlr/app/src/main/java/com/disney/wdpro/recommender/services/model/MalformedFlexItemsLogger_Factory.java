package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class MalformedFlexItemsLogger_Factory implements e<MalformedFlexItemsLogger> {
    private final j<o> crashHelperProvider;
    private final j<x> referenceTimeProvider;

    private MalformedFlexItemsLogger_Factory(j<o> jVar, j<x> jVar2) {
        this.crashHelperProvider = jVar;
        this.referenceTimeProvider = jVar2;
    }

    public static MalformedFlexItemsLogger_Factory create(j<o> jVar, j<x> jVar2) {
        return new MalformedFlexItemsLogger_Factory(jVar, jVar2);
    }

    public static MalformedFlexItemsLogger newInstance(o oVar, x xVar) {
        return new MalformedFlexItemsLogger(oVar, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MalformedFlexItemsLogger m157get() {
        return newInstance((o) this.crashHelperProvider.get(), (x) this.referenceTimeProvider.get());
    }
}
