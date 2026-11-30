package vm;

import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class f implements dl0.e<xm.a> {
    private final c module;

    private f(c cVar) {
        this.module = cVar;
    }

    public static f a(c cVar) {
        return new f(cVar);
    }

    public static xm.a c(c cVar) {
        return (xm.a) i.e(cVar.c());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public xm.a get() {
        return c(this.module);
    }
}
