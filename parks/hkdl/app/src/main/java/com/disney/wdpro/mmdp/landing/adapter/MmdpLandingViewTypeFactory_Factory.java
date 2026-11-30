package com.disney.wdpro.mmdp.landing.adapter;

import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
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
