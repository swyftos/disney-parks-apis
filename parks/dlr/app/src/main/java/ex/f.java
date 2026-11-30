package ex;

import tk0.i;

/* JADX INFO: loaded from: classes32.dex */
public final class f implements tk0.e<String> {
    private final d module;

    private f(d dVar) {
        this.module = dVar;
    }

    public static f a(d dVar) {
        return new f(dVar);
    }

    public static String c(d dVar) {
        return (String) i.e(dVar.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c(this.module);
    }
}
