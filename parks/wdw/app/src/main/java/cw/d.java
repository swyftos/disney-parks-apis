package cw;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements jm0.e<String> {
    private final c module;

    private d(c cVar) {
        this.module = cVar;
    }

    public static d a(c cVar) {
        return new d(cVar);
    }

    public static String c(c cVar) {
        return (String) jm0.i.e(cVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c(this.module);
    }
}
