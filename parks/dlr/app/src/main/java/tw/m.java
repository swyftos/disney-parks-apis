package tw;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class m implements tk0.e<String> {
    private final h module;

    private m(h hVar) {
        this.module = hVar;
    }

    public static m a(h hVar) {
        return new m(hVar);
    }

    public static String c(h hVar) {
        return (String) tk0.i.e(hVar.e());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c(this.module);
    }
}
