package xv;

import com.disney.wdpro.commons.config.CacheTTlConfigUtil;
import com.disney.wdpro.midichlorian.InvocationCache;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class s4 implements dl0.e<InvocationCache> {
    private final dl0.j<CacheTTlConfigUtil> cacheTTlConfigUtilProvider;
    private final r4 module;

    private s4(r4 r4Var, dl0.j<CacheTTlConfigUtil> jVar) {
        this.module = r4Var;
        this.cacheTTlConfigUtilProvider = jVar;
    }

    public static s4 a(r4 r4Var, dl0.j<CacheTTlConfigUtil> jVar) {
        return new s4(r4Var, jVar);
    }

    public static InvocationCache c(r4 r4Var, CacheTTlConfigUtil cacheTTlConfigUtil) {
        return (InvocationCache) dl0.i.e(r4Var.a(cacheTTlConfigUtil));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InvocationCache get() {
        return c(this.module, (CacheTTlConfigUtil) this.cacheTTlConfigUtilProvider.get());
    }
}
