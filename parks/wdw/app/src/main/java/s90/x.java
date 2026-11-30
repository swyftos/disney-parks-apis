package s90;

/* JADX INFO: loaded from: classes30.dex */
public final class x implements jm0.e<u90.a> {
    private final r module;
    private final jm0.j<u90.b> routingHandlerProvider;

    private x(r rVar, jm0.j<u90.b> jVar) {
        this.module = rVar;
        this.routingHandlerProvider = jVar;
    }

    public static x a(r rVar, jm0.j<u90.b> jVar) {
        return new x(rVar, jVar);
    }

    public static u90.a c(r rVar, u90.b bVar) {
        return (u90.a) jm0.i.e(rVar.g(bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public u90.a get() {
        return c(this.module, (u90.b) this.routingHandlerProvider.get());
    }
}
