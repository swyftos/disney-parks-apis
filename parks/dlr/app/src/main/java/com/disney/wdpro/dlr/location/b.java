package com.disney.wdpro.dlr.location;

import com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitor;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class b implements e<a> {
    private final j<DisneyLocationRegionsMonitor> locationRegionsMonitorProvider;

    private b(j<DisneyLocationRegionsMonitor> jVar) {
        this.locationRegionsMonitorProvider = jVar;
    }

    public static b a(j<DisneyLocationRegionsMonitor> jVar) {
        return new b(jVar);
    }

    public static a c(DisneyLocationRegionsMonitor disneyLocationRegionsMonitor) {
        return new a(disneyLocationRegionsMonitor);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((DisneyLocationRegionsMonitor) this.locationRegionsMonitorProvider.get());
    }
}
