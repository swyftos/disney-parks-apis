package ru;

import com.disney.wdpro.analytics.o;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class d implements e<c> {
    private final j<o> crashHelperProvider;

    private d(j<o> jVar) {
        this.crashHelperProvider = jVar;
    }

    public static d a(j<o> jVar) {
        return new d(jVar);
    }

    public static c c(o oVar) {
        return new c(oVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((o) this.crashHelperProvider.get());
    }
}
