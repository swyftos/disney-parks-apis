package vx;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class l implements tk0.e<String> {
    private final k module;

    private l(k kVar) {
        this.module = kVar;
    }

    public static l a(k kVar) {
        return new l(kVar);
    }

    public static String c(k kVar) {
        return (String) tk0.i.e(kVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c(this.module);
    }
}
