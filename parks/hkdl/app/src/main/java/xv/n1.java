package xv;

import com.disney.wdpro.facility.dto.DashboardDTO;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class n1 implements dl0.e<hp.y0> {
    private final j1 module;
    private final dl0.j<hp.i<DashboardDTO>> publicDaoProvider;

    private n1(j1 j1Var, dl0.j<hp.i<DashboardDTO>> jVar) {
        this.module = j1Var;
        this.publicDaoProvider = jVar;
    }

    public static n1 a(j1 j1Var, dl0.j<hp.i<DashboardDTO>> jVar) {
        return new n1(j1Var, jVar);
    }

    public static hp.y0 c(j1 j1Var, hp.i<DashboardDTO> iVar) {
        return (hp.y0) dl0.i.e(j1Var.e(iVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public hp.y0 get() {
        return c(this.module, (hp.i) this.publicDaoProvider.get());
    }
}
