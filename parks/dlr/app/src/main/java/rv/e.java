package rv;

import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class e implements tk0.e<String> {
    private final d module;

    private e(d dVar) {
        this.module = dVar;
    }

    public static e a(d dVar) {
        return new e(dVar);
    }

    public static String c(d dVar) {
        return (String) i.e(dVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c(this.module);
    }
}
