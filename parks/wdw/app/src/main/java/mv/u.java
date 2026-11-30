package mv;

/* JADX INFO: loaded from: classes37.dex */
public final class u implements jm0.e<String> {
    private final n module;

    private u(n nVar) {
        this.module = nVar;
    }

    public static u a(n nVar) {
        return new u(nVar);
    }

    public static String c(n nVar) {
        return (String) jm0.i.e(nVar.g());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c(this.module);
    }
}
