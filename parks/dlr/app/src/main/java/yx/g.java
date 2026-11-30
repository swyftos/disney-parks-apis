package yx;

import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class g implements tk0.e<hy.a> {
    private final d module;

    private g(d dVar) {
        this.module = dVar;
    }

    public static g a(d dVar) {
        return new g(dVar);
    }

    public static hy.a c(d dVar) {
        return (hy.a) i.e(dVar.c());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public hy.a get() {
        return c(this.module);
    }
}
