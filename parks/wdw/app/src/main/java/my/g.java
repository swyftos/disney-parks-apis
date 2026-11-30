package my;

import jm0.i;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements jm0.e<uy.a> {
    private final d module;

    private g(d dVar) {
        this.module = dVar;
    }

    public static g a(d dVar) {
        return new g(dVar);
    }

    public static uy.a c(d dVar) {
        return (uy.a) i.e(dVar.c());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public uy.a get() {
        return c(this.module);
    }
}
