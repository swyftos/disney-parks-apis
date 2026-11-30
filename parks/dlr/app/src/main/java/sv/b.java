package sv;

import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class b implements tk0.e<String> {
    private final a module;

    private b(a aVar) {
        this.module = aVar;
    }

    public static b a(a aVar) {
        return new b(aVar);
    }

    public static String c(a aVar) {
        return (String) i.e(aVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c(this.module);
    }
}
