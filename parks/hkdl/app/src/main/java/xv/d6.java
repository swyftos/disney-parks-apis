package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class d6 implements dl0.e<com.disney.wdpro.commons.j> {
    private final dl0.j<jw.f> environmentProvider;
    private final a6 module;

    private d6(a6 a6Var, dl0.j<jw.f> jVar) {
        this.module = a6Var;
        this.environmentProvider = jVar;
    }

    public static d6 a(a6 a6Var, dl0.j<jw.f> jVar) {
        return new d6(a6Var, jVar);
    }

    public static com.disney.wdpro.commons.j c(a6 a6Var, jw.f fVar) {
        return (com.disney.wdpro.commons.j) dl0.i.e(a6Var.c(fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.j get() {
        return c(this.module, (jw.f) this.environmentProvider.get());
    }
}
