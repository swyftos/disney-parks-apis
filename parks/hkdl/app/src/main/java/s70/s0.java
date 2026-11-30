package s70;

import com.disney.wdpro.dash.dash_secure.b;
import com.disney.wdpro.facility.dto.ThemeableHeaderDataDTO;
import dl0.e;
import dl0.i;
import dl0.j;
import ep.m;
import ep.w;
import hp.h;
import kp.d;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class s0 implements e<h<ThemeableHeaderDataDTO>> {
    private final j<d> cbAuthStorageProvider;
    private final j<b> dashSecureConfigProvider;
    private final j<m> dbManagerProvider;
    private final p0 module;
    private final j<w> publicDBProvider;

    private s0(p0 p0Var, j<w> jVar, j<m> jVar2, j<b> jVar3, j<d> jVar4) {
        this.module = p0Var;
        this.publicDBProvider = jVar;
        this.dbManagerProvider = jVar2;
        this.dashSecureConfigProvider = jVar3;
        this.cbAuthStorageProvider = jVar4;
    }

    public static s0 a(p0 p0Var, j<w> jVar, j<m> jVar2, j<b> jVar3, j<d> jVar4) {
        return new s0(p0Var, jVar, jVar2, jVar3, jVar4);
    }

    public static h<ThemeableHeaderDataDTO> c(p0 p0Var, w wVar, m mVar, b bVar, d dVar) {
        return (h) i.e(p0Var.d(wVar, mVar, bVar, dVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h<ThemeableHeaderDataDTO> get() {
        return c(this.module, (w) this.publicDBProvider.get(), (m) this.dbManagerProvider.get(), (b) this.dashSecureConfigProvider.get(), (d) this.cbAuthStorageProvider.get());
    }
}
