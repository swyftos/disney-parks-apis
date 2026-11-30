package com.disney.wdpro.magicble.locationservices;

import com.disney.wdpro.analytics.o;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class DisneyLocationRegionParkAppAnalytics_Factory implements e<DisneyLocationRegionParkAppAnalytics> {
    private final j<o> crashHelperProvider;

    private DisneyLocationRegionParkAppAnalytics_Factory(j<o> jVar) {
        this.crashHelperProvider = jVar;
    }

    public static DisneyLocationRegionParkAppAnalytics_Factory create(j<o> jVar) {
        return new DisneyLocationRegionParkAppAnalytics_Factory(jVar);
    }

    public static DisneyLocationRegionParkAppAnalytics newInstance(o oVar) {
        return new DisneyLocationRegionParkAppAnalytics(oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DisneyLocationRegionParkAppAnalytics m33get() {
        return newInstance((o) this.crashHelperProvider.get());
    }
}
