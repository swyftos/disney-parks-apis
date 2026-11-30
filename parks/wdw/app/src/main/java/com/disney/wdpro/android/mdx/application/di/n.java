package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.magicble.manager.MbleManager;

/* JADX INFO: loaded from: classes32.dex */
public final class n implements jm0.e<com.disney.wdpro.park.util.m> {
    private final jm0.j<MbleManager> mbleManagerProvider;
    private final d module;

    private n(d dVar, jm0.j<MbleManager> jVar) {
        this.module = dVar;
        this.mbleManagerProvider = jVar;
    }

    public static n a(d dVar, jm0.j<MbleManager> jVar) {
        return new n(dVar, jVar);
    }

    public static com.disney.wdpro.park.util.m c(d dVar, MbleManager mbleManager) {
        return (com.disney.wdpro.park.util.m) jm0.i.e(dVar.j(mbleManager));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.util.m get() {
        return c(this.module, (MbleManager) this.mbleManagerProvider.get());
    }
}
