package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.transportation.car_finder_ui.data.couchbase.ParkRepository;

/* JADX INFO: loaded from: classes32.dex */
public final class pd implements jm0.e<ParkRepository> {
    private final jm0.j<com.disney.wdpro.dash.couchbase.w> finderDBProvider;
    private final md module;

    private pd(md mdVar, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        this.module = mdVar;
        this.finderDBProvider = jVar;
    }

    public static pd a(md mdVar, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        return new pd(mdVar, jVar);
    }

    public static ParkRepository c(md mdVar, com.disney.wdpro.dash.couchbase.w wVar) {
        return (ParkRepository) jm0.i.e(mdVar.c(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ParkRepository get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.finderDBProvider.get());
    }
}
