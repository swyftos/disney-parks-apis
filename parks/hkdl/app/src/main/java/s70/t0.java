package s70;

import com.disney.wdpro.facility.dto.ThemeableHeaderDataDTO;
import dl0.e;
import dl0.j;
import ep.w;
import hp.i;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class t0 implements e<i<ThemeableHeaderDataDTO>> {
    private final p0 module;
    private final j<w> publicDBProvider;

    private t0(p0 p0Var, j<w> jVar) {
        this.module = p0Var;
        this.publicDBProvider = jVar;
    }

    public static t0 a(p0 p0Var, j<w> jVar) {
        return new t0(p0Var, jVar);
    }

    public static i<ThemeableHeaderDataDTO> c(p0 p0Var, w wVar) {
        return (i) dl0.i.e(p0Var.e(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i<ThemeableHeaderDataDTO> get() {
        return c(this.module, (w) this.publicDBProvider.get());
    }
}
