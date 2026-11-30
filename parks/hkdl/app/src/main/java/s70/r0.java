package s70;

import com.disney.wdpro.facility.dto.ThemeableHeaderDataDTO;
import dl0.e;
import dl0.j;
import hp.h;
import hp.i;
import hp.k;
import hp.t0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class r0 implements e<t0> {
    private final p0 module;
    private final j<h<ThemeableHeaderDataDTO>> privateDaoProvider;
    private final j<i<ThemeableHeaderDataDTO>> publicDaoProvider;
    private final j<k<ThemeableHeaderDataDTO>> semiPrivateDaoProvider;

    private r0(p0 p0Var, j<i<ThemeableHeaderDataDTO>> jVar, j<k<ThemeableHeaderDataDTO>> jVar2, j<h<ThemeableHeaderDataDTO>> jVar3) {
        this.module = p0Var;
        this.publicDaoProvider = jVar;
        this.semiPrivateDaoProvider = jVar2;
        this.privateDaoProvider = jVar3;
    }

    public static r0 a(p0 p0Var, j<i<ThemeableHeaderDataDTO>> jVar, j<k<ThemeableHeaderDataDTO>> jVar2, j<h<ThemeableHeaderDataDTO>> jVar3) {
        return new r0(p0Var, jVar, jVar2, jVar3);
    }

    public static t0 c(p0 p0Var, i<ThemeableHeaderDataDTO> iVar, k<ThemeableHeaderDataDTO> kVar, h<ThemeableHeaderDataDTO> hVar) {
        return (t0) dl0.i.e(p0Var.c(iVar, kVar, hVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public t0 get() {
        return c(this.module, (i) this.publicDaoProvider.get(), (k) this.semiPrivateDaoProvider.get(), (h) this.privateDaoProvider.get());
    }
}
