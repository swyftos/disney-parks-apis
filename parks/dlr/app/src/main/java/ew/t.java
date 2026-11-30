package ew;

/* JADX INFO: loaded from: classes32.dex */
public final class t implements tk0.e<su.c> {
    private final q module;
    private final tk0.j<su.a> reporterImplProvider;

    private t(q qVar, tk0.j<su.a> jVar) {
        this.module = qVar;
        this.reporterImplProvider = jVar;
    }

    public static t a(q qVar, tk0.j<su.a> jVar) {
        return new t(qVar, jVar);
    }

    public static su.c c(q qVar, su.a aVar) {
        return (su.c) tk0.i.e(qVar.c(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public su.c get() {
        return c(this.module, (su.a) this.reporterImplProvider.get());
    }
}
