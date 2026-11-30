package xv;

import com.disney.wdpro.service.business.AgeBandManager;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class g5 implements dl0.e<AgeBandManager> {
    private final dl0.j<xo.a> ageBandPolicyProvider;
    private final e5 module;

    private g5(e5 e5Var, dl0.j<xo.a> jVar) {
        this.module = e5Var;
        this.ageBandPolicyProvider = jVar;
    }

    public static g5 a(e5 e5Var, dl0.j<xo.a> jVar) {
        return new g5(e5Var, jVar);
    }

    public static AgeBandManager c(e5 e5Var, xo.a aVar) {
        return (AgeBandManager) dl0.i.e(e5Var.b(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AgeBandManager get() {
        return c(this.module, (xo.a) this.ageBandPolicyProvider.get());
    }
}
