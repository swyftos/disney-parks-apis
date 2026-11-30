package kx;

import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class c implements tk0.e<String> {
    private final a module;

    private c(a aVar) {
        this.module = aVar;
    }

    public static c a(a aVar) {
        return new c(aVar);
    }

    public static String c(a aVar) {
        return (String) i.e(aVar.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c(this.module);
    }
}
