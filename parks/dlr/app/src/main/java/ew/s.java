package ew;

/* JADX INFO: loaded from: classes32.dex */
public final class s implements tk0.e<String> {
    private final q module;

    private s(q qVar) {
        this.module = qVar;
    }

    public static s a(q qVar) {
        return new s(qVar);
    }

    public static String c(q qVar) {
        return (String) tk0.i.e(qVar.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c(this.module);
    }
}
