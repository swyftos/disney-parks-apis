package s70;

import com.disney.wdpro.facility.dto.ThemeableHeaderDataDTO;
import com.disney.wdpro.park.analytics.i;
import dl0.e;
import dl0.j;
import ep.w;
import hp.k;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class u0 implements e<k<ThemeableHeaderDataDTO>> {
    private final j<i> appInstanceIdProvider;
    private final p0 module;
    private final j<w> publicDBProvider;
    private final j<w> semiPrivateDBProvider;

    private u0(p0 p0Var, j<w> jVar, j<w> jVar2, j<i> jVar3) {
        this.module = p0Var;
        this.publicDBProvider = jVar;
        this.semiPrivateDBProvider = jVar2;
        this.appInstanceIdProvider = jVar3;
    }

    public static u0 a(p0 p0Var, j<w> jVar, j<w> jVar2, j<i> jVar3) {
        return new u0(p0Var, jVar, jVar2, jVar3);
    }

    public static k<ThemeableHeaderDataDTO> c(p0 p0Var, w wVar, w wVar2, i iVar) {
        return (k) dl0.i.e(p0Var.f(wVar, wVar2, iVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public k<ThemeableHeaderDataDTO> get() {
        return c(this.module, (w) this.publicDBProvider.get(), (w) this.semiPrivateDBProvider.get(), (i) this.appInstanceIdProvider.get());
    }
}
