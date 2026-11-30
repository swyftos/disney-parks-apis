package mw;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class r implements tk0.e<pw.b> {
    private final j module;
    private final tk0.j<com.disney.wdpro.aligator.c> navigatorProvider;

    private r(j jVar, tk0.j<com.disney.wdpro.aligator.c> jVar2) {
        this.module = jVar;
        this.navigatorProvider = jVar2;
    }

    public static r a(j jVar, tk0.j<com.disney.wdpro.aligator.c> jVar2) {
        return new r(jVar, jVar2);
    }

    public static pw.b c(j jVar, com.disney.wdpro.aligator.c cVar) {
        return (pw.b) tk0.i.e(jVar.h(cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public pw.b get() {
        return c(this.module, (com.disney.wdpro.aligator.c) this.navigatorProvider.get());
    }
}
