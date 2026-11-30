package com.disney.wdpro.park.dashboard.module.onboarding;

import java.util.Map;

/* JADX INFO: loaded from: classes22.dex */
public final class e implements jm0.e<d> {
    private final jm0.j<Map<String, c>> sourcesProvider;

    private e(jm0.j<Map<String, c>> jVar) {
        this.sourcesProvider = jVar;
    }

    public static e a(jm0.j<Map<String, c>> jVar) {
        return new e(jVar);
    }

    public static d c(Map<String, c> map) {
        return new d(map);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c((Map) this.sourcesProvider.get());
    }
}
