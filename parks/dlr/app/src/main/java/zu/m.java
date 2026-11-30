package zu;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class m implements tk0.e<String> {
    private final i module;

    private m(i iVar) {
        this.module = iVar;
    }

    public static m a(i iVar) {
        return new m(iVar);
    }

    public static String c(i iVar) {
        return (String) tk0.i.e(iVar.d());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c(this.module);
    }
}
