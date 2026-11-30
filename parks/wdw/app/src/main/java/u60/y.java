package u60;

/* JADX INFO: loaded from: classes26.dex */
public final class y implements jm0.e<y80.d> {
    private final r module;
    private final jm0.j<com.disney.wdpro.reservations_linking_ui.util.i> resortLinkingValidatorProvider;

    private y(r rVar, jm0.j<com.disney.wdpro.reservations_linking_ui.util.i> jVar) {
        this.module = rVar;
        this.resortLinkingValidatorProvider = jVar;
    }

    public static y a(r rVar, jm0.j<com.disney.wdpro.reservations_linking_ui.util.i> jVar) {
        return new y(rVar, jVar);
    }

    public static y80.d c(r rVar, com.disney.wdpro.reservations_linking_ui.util.i iVar) {
        return (y80.d) jm0.i.e(rVar.h(iVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public y80.d get() {
        return c(this.module, (com.disney.wdpro.reservations_linking_ui.util.i) this.resortLinkingValidatorProvider.get());
    }
}
