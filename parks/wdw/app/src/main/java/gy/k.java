package gy;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements jm0.e<String> {
    private final j module;

    private k(j jVar) {
        this.module = jVar;
    }

    public static k a(j jVar) {
        return new k(jVar);
    }

    public static String c(j jVar) {
        return (String) jm0.i.e(jVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c(this.module);
    }
}
