package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class l4 implements dl0.e<com.disney.wdpro.facilityui.maps.r> {
    private final dl0.j<jw.c> configProvider;
    private final c2 module;

    private l4(c2 c2Var, dl0.j<jw.c> jVar) {
        this.module = c2Var;
        this.configProvider = jVar;
    }

    public static l4 a(c2 c2Var, dl0.j<jw.c> jVar) {
        return new l4(c2Var, jVar);
    }

    public static com.disney.wdpro.facilityui.maps.r c(c2 c2Var, jw.c cVar) {
        return (com.disney.wdpro.facilityui.maps.r) dl0.i.e(c2Var.i0(cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.maps.r get() {
        return c(this.module, (jw.c) this.configProvider.get());
    }
}
