package xv;

import com.disney.wdpro.ma.das.api.DasApi;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class y2 implements dl0.e<hu.a> {
    private final dl0.j<DasApi> dasApiProvider;
    private final dl0.j<kotlinx.coroutines.l0> ioDispatcherProvider;
    private final c2 module;

    private y2(c2 c2Var, dl0.j<DasApi> jVar, dl0.j<kotlinx.coroutines.l0> jVar2) {
        this.module = c2Var;
        this.dasApiProvider = jVar;
        this.ioDispatcherProvider = jVar2;
    }

    public static y2 a(c2 c2Var, dl0.j<DasApi> jVar, dl0.j<kotlinx.coroutines.l0> jVar2) {
        return new y2(c2Var, jVar, jVar2);
    }

    public static hu.a c(c2 c2Var, DasApi dasApi, kotlinx.coroutines.l0 l0Var) {
        return (hu.a) dl0.i.e(c2Var.v(dasApi, l0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public hu.a get() {
        return c(this.module, (DasApi) this.dasApiProvider.get(), (kotlinx.coroutines.l0) this.ioDispatcherProvider.get());
    }
}
