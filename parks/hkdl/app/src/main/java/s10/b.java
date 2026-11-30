package s10;

import com.disney.wdpro.commons.x;
import dl0.e;
import dl0.j;
import gs.m;
import z10.c;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class b implements e<a> {
    private final j<m> preferencesApiClientProvider;
    private final j<c> preferencesEnvironmentProvider;
    private final j<x> timeProvider;

    private b(j<c> jVar, j<m> jVar2, j<x> jVar3) {
        this.preferencesEnvironmentProvider = jVar;
        this.preferencesApiClientProvider = jVar2;
        this.timeProvider = jVar3;
    }

    public static b a(j<c> jVar, j<m> jVar2, j<x> jVar3) {
        return new b(jVar, jVar2, jVar3);
    }

    public static a c(c cVar, m mVar, x xVar) {
        return new a(cVar, mVar, xVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((c) this.preferencesEnvironmentProvider.get(), (m) this.preferencesApiClientProvider.get(), (x) this.timeProvider.get());
    }
}
