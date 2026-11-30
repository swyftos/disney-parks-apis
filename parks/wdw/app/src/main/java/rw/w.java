package rw;

/* JADX INFO: loaded from: classes3.dex */
public final class w implements jm0.e<uw.b> {
    private final q module;
    private final jm0.j<com.disney.wdpro.aligator.c> navigatorProvider;

    private w(q qVar, jm0.j<com.disney.wdpro.aligator.c> jVar) {
        this.module = qVar;
        this.navigatorProvider = jVar;
    }

    public static w a(q qVar, jm0.j<com.disney.wdpro.aligator.c> jVar) {
        return new w(qVar, jVar);
    }

    public static uw.b c(q qVar, com.disney.wdpro.aligator.c cVar) {
        return (uw.b) jm0.i.e(qVar.f(cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public uw.b get() {
        return c(this.module, (com.disney.wdpro.aligator.c) this.navigatorProvider.get());
    }
}
