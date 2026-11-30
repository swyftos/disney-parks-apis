package com.disney.wdpro.park.dashboard;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class c1 implements tk0.e<z0> {
    private final tk0.j<Map<Long, q0>> sequencesProvider;
    private final tk0.j<a1> startupMessagesUtilProvider;

    private c1(tk0.j<Map<Long, q0>> jVar, tk0.j<a1> jVar2) {
        this.sequencesProvider = jVar;
        this.startupMessagesUtilProvider = jVar2;
    }

    public static c1 a(tk0.j<Map<Long, q0>> jVar, tk0.j<a1> jVar2) {
        return new c1(jVar, jVar2);
    }

    public static z0 c(Map<Long, q0> map, a1 a1Var) {
        return new z0(map, a1Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public z0 get() {
        return c((Map) this.sequencesProvider.get(), (a1) this.startupMessagesUtilProvider.get());
    }
}
