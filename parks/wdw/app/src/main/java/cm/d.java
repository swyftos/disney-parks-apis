package cm;

/* JADX INFO: loaded from: classes33.dex */
public final class d implements jm0.e<com.disney.wdpro.async_messaging.auth.d> {
    private final jm0.j<com.disney.wdpro.async_messaging.auth.e> jwtProvider;
    private final a module;

    private d(a aVar, jm0.j<com.disney.wdpro.async_messaging.auth.e> jVar) {
        this.module = aVar;
        this.jwtProvider = jVar;
    }

    public static d a(a aVar, jm0.j<com.disney.wdpro.async_messaging.auth.e> jVar) {
        return new d(aVar, jVar);
    }

    public static com.disney.wdpro.async_messaging.auth.d c(a aVar, com.disney.wdpro.async_messaging.auth.e eVar) {
        return (com.disney.wdpro.async_messaging.auth.d) jm0.i.e(aVar.c(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.async_messaging.auth.d get() {
        return c(this.module, (com.disney.wdpro.async_messaging.auth.e) this.jwtProvider.get());
    }
}
