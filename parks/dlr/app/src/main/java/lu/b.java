package lu;

import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class b implements tk0.e<qu.b> {
    private final a module;

    private b(a aVar) {
        this.module = aVar;
    }

    public static b a(a aVar) {
        return new b(aVar);
    }

    public static qu.b c(a aVar) {
        return (qu.b) i.e(aVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public qu.b get() {
        return c(this.module);
    }
}
