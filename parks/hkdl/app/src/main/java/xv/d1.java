package xv;

import com.disney.wdpro.ma.das.api.DasApi;
import com.disney.wdpro.ma.das.api.DasApiImpl;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class d1 implements dl0.e<DasApi> {
    private final dl0.j<DasApiImpl> dasApiImplProvider;
    private final x0 module;

    private d1(x0 x0Var, dl0.j<DasApiImpl> jVar) {
        this.module = x0Var;
        this.dasApiImplProvider = jVar;
    }

    public static d1 a(x0 x0Var, dl0.j<DasApiImpl> jVar) {
        return new d1(x0Var, jVar);
    }

    public static DasApi c(x0 x0Var, DasApiImpl dasApiImpl) {
        return (DasApi) dl0.i.e(x0Var.f(dasApiImpl));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DasApi get() {
        return c(this.module, (DasApiImpl) this.dasApiImplProvider.get());
    }
}
