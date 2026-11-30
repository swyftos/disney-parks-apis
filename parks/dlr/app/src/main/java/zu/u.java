package zu;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class u implements tk0.e<String> {
    private final n module;

    private u(n nVar) {
        this.module = nVar;
    }

    public static u a(n nVar) {
        return new u(nVar);
    }

    public static String c(n nVar) {
        return (String) tk0.i.e(nVar.g());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c(this.module);
    }
}
