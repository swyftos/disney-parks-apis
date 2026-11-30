package ew;

/* JADX INFO: loaded from: classes32.dex */
public final class w implements tk0.e<hw.b> {
    private final q module;
    private final tk0.j<com.disney.wdpro.aligator.c> navigatorProvider;

    private w(q qVar, tk0.j<com.disney.wdpro.aligator.c> jVar) {
        this.module = qVar;
        this.navigatorProvider = jVar;
    }

    public static w a(q qVar, tk0.j<com.disney.wdpro.aligator.c> jVar) {
        return new w(qVar, jVar);
    }

    public static hw.b c(q qVar, com.disney.wdpro.aligator.c cVar) {
        return (hw.b) tk0.i.e(qVar.f(cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public hw.b get() {
        return c(this.module, (com.disney.wdpro.aligator.c) this.navigatorProvider.get());
    }
}
