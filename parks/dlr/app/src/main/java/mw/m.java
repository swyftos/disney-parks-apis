package mw;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class m implements tk0.e<su.c> {
    private final j module;
    private final tk0.j<su.a> reporterImplProvider;

    private m(j jVar, tk0.j<su.a> jVar2) {
        this.module = jVar;
        this.reporterImplProvider = jVar2;
    }

    public static m a(j jVar, tk0.j<su.a> jVar2) {
        return new m(jVar, jVar2);
    }

    public static su.c c(j jVar, su.a aVar) {
        return (su.c) tk0.i.e(jVar.c(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public su.c get() {
        return c(this.module, (su.a) this.reporterImplProvider.get());
    }
}
