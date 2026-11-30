package sx;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class q implements tk0.e<ay.b> {
    private final j module;

    private q(j jVar) {
        this.module = jVar;
    }

    public static q a(j jVar) {
        return new q(jVar);
    }

    public static ay.b c(j jVar) {
        return (ay.b) tk0.i.e(jVar.g());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ay.b get() {
        return c(this.module);
    }
}
