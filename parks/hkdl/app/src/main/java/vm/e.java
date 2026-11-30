package vm;

import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class e implements dl0.e<wm.a> {
    private final c module;

    private e(c cVar) {
        this.module = cVar;
    }

    public static e a(c cVar) {
        return new e(cVar);
    }

    public static wm.a c(c cVar) {
        return (wm.a) i.e(cVar.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public wm.a get() {
        return c(this.module);
    }
}
