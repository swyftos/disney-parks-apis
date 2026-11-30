package yu;

import jm0.i;

/* JADX INFO: loaded from: classes37.dex */
public final class b implements jm0.e<dv.b> {
    private final a module;

    private b(a aVar) {
        this.module = aVar;
    }

    public static b a(a aVar) {
        return new b(aVar);
    }

    public static dv.b c(a aVar) {
        return (dv.b) i.e(aVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public dv.b get() {
        return c(this.module);
    }
}
