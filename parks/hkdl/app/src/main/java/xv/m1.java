package xv;

import com.disney.wdpro.facility.dto.DashboardDTO;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class m1 implements dl0.e<hp.i<DashboardDTO>> {
    private final dl0.j<ln0.m> dbManagerProvider;
    private final j1 module;

    private m1(j1 j1Var, dl0.j<ln0.m> jVar) {
        this.module = j1Var;
        this.dbManagerProvider = jVar;
    }

    public static m1 a(j1 j1Var, dl0.j<ln0.m> jVar) {
        return new m1(j1Var, jVar);
    }

    public static hp.i<DashboardDTO> c(j1 j1Var, ln0.m mVar) {
        return (hp.i) dl0.i.e(j1Var.d(mVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public hp.i<DashboardDTO> get() {
        return c(this.module, (ln0.m) this.dbManagerProvider.get());
    }
}
