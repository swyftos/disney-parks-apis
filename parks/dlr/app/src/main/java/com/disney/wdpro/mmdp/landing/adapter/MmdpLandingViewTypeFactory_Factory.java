package com.disney.wdpro.mmdp.landing.adapter;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpLandingViewTypeFactory_Factory implements e<MmdpLandingViewTypeFactory> {
    private final j<Integer> featureListTextColorProvider;

    private MmdpLandingViewTypeFactory_Factory(j<Integer> jVar) {
        this.featureListTextColorProvider = jVar;
    }

    public static MmdpLandingViewTypeFactory_Factory create(j<Integer> jVar) {
        return new MmdpLandingViewTypeFactory_Factory(jVar);
    }

    public static MmdpLandingViewTypeFactory newInstance(int i) {
        return new MmdpLandingViewTypeFactory(i);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpLandingViewTypeFactory m189get() {
        return newInstance(((Integer) this.featureListTextColorProvider.get()).intValue());
    }
}
