package mv;

/* JADX INFO: loaded from: classes37.dex */
public final class m implements jm0.e<String> {
    private final i module;

    private m(i iVar) {
        this.module = iVar;
    }

    public static m a(i iVar) {
        return new m(iVar);
    }

    public static String c(i iVar) {
        return (String) jm0.i.e(iVar.d());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c(this.module);
    }
}
