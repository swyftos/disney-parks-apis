package com.disney.wdpro.park.dashboard.module.onboarding;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class e implements tk0.e<d> {
    private final tk0.j<Map<String, c>> sourcesProvider;

    private e(tk0.j<Map<String, c>> jVar) {
        this.sourcesProvider = jVar;
    }

    public static e a(tk0.j<Map<String, c>> jVar) {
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
