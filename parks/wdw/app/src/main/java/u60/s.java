package u60;

/* JADX INFO: loaded from: classes26.dex */
public final class s implements jm0.e<y80.d> {
    private final jm0.j<com.disney.wdpro.reservations_linking_ui.util.d> diningLinkingValidatorProvider;
    private final r module;

    private s(r rVar, jm0.j<com.disney.wdpro.reservations_linking_ui.util.d> jVar) {
        this.module = rVar;
        this.diningLinkingValidatorProvider = jVar;
    }

    public static s a(r rVar, jm0.j<com.disney.wdpro.reservations_linking_ui.util.d> jVar) {
        return new s(rVar, jVar);
    }

    public static y80.d c(r rVar, com.disney.wdpro.reservations_linking_ui.util.d dVar) {
        return (y80.d) jm0.i.e(rVar.b(dVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public y80.d get() {
        return c(this.module, (com.disney.wdpro.reservations_linking_ui.util.d) this.diningLinkingValidatorProvider.get());
    }
}
