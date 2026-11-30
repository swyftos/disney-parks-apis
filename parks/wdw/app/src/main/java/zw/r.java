package zw;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements jm0.e<cx.b> {
    private final j module;
    private final jm0.j<com.disney.wdpro.aligator.c> navigatorProvider;

    private r(j jVar, jm0.j<com.disney.wdpro.aligator.c> jVar2) {
        this.module = jVar;
        this.navigatorProvider = jVar2;
    }

    public static r a(j jVar, jm0.j<com.disney.wdpro.aligator.c> jVar2) {
        return new r(jVar, jVar2);
    }

    public static cx.b c(j jVar, com.disney.wdpro.aligator.c cVar) {
        return (cx.b) jm0.i.e(jVar.h(cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public cx.b get() {
        return c(this.module, (com.disney.wdpro.aligator.c) this.navigatorProvider.get());
    }
}
