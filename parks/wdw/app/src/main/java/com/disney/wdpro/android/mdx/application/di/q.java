package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;

/* JADX INFO: loaded from: classes32.dex */
public final class q implements jm0.e<MyPlansRepository> {
    private final jm0.j<com.disney.wdpro.dash.couchbase.m> dbManagerProvider;
    private final jm0.j<com.disney.wdpro.android.mdx.application.settings.e> environmentProvider;
    private final d module;

    private q(d dVar, jm0.j<com.disney.wdpro.dash.couchbase.m> jVar, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar2) {
        this.module = dVar;
        this.dbManagerProvider = jVar;
        this.environmentProvider = jVar2;
    }

    public static q a(d dVar, jm0.j<com.disney.wdpro.dash.couchbase.m> jVar, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar2) {
        return new q(dVar, jVar, jVar2);
    }

    public static MyPlansRepository c(d dVar, com.disney.wdpro.dash.couchbase.m mVar, com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return (MyPlansRepository) jm0.i.e(dVar.m(mVar, eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MyPlansRepository get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.m) this.dbManagerProvider.get(), (com.disney.wdpro.android.mdx.application.settings.e) this.environmentProvider.get());
    }
}
