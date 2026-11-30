package w00;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class d3 implements dl0.e<o20.j> {
    private final k1 module;

    private d3(k1 k1Var) {
        this.module = k1Var;
    }

    public static d3 a(k1 k1Var) {
        return new d3(k1Var);
    }

    public static o20.j c(k1 k1Var) {
        return (o20.j) dl0.i.e(k1Var.r0());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public o20.j get() {
        return c(this.module);
    }
}
