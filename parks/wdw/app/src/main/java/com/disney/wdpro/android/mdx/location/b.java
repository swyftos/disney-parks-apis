package com.disney.wdpro.android.mdx.location;

import android.content.Context;
import com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitor;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class b implements e<a> {
    private final j<Context> contextProvider;
    private final j<DisneyLocationRegionsMonitor> locationRegionsMonitorProvider;

    private b(j<Context> jVar, j<DisneyLocationRegionsMonitor> jVar2) {
        this.contextProvider = jVar;
        this.locationRegionsMonitorProvider = jVar2;
    }

    public static b a(j<Context> jVar, j<DisneyLocationRegionsMonitor> jVar2) {
        return new b(jVar, jVar2);
    }

    public static a c(Context context, DisneyLocationRegionsMonitor disneyLocationRegionsMonitor) {
        return new a(context, disneyLocationRegionsMonitor);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((Context) this.contextProvider.get(), (DisneyLocationRegionsMonitor) this.locationRegionsMonitorProvider.get());
    }
}
