package s70;

import dl0.e;
import dl0.i;
import dl0.j;
import q10.b;
import q10.c;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class q0 implements e<b> {
    private final p0 module;
    private final j<c> themeableHeaderNewRelicHelperProvider;

    private q0(p0 p0Var, j<c> jVar) {
        this.module = p0Var;
        this.themeableHeaderNewRelicHelperProvider = jVar;
    }

    public static q0 a(p0 p0Var, j<c> jVar) {
        return new q0(p0Var, jVar);
    }

    public static b c(p0 p0Var, c cVar) {
        return (b) i.e(p0Var.b(cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c(this.module, (c) this.themeableHeaderNewRelicHelperProvider.get());
    }
}
