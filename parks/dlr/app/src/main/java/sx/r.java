package sx;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class r implements tk0.e<com.disney.wdpro.hawkeye.ui.link.assignAdmission.item.g> {
    private final tk0.j<com.disney.wdpro.hawkeye.ui.link.assignAdmission.item.e> dlrAssignAdmissionAdapterViewTypeFactoryProvider;
    private final j module;

    private r(j jVar, tk0.j<com.disney.wdpro.hawkeye.ui.link.assignAdmission.item.e> jVar2) {
        this.module = jVar;
        this.dlrAssignAdmissionAdapterViewTypeFactoryProvider = jVar2;
    }

    public static r a(j jVar, tk0.j<com.disney.wdpro.hawkeye.ui.link.assignAdmission.item.e> jVar2) {
        return new r(jVar, jVar2);
    }

    public static com.disney.wdpro.hawkeye.ui.link.assignAdmission.item.g c(j jVar, com.disney.wdpro.hawkeye.ui.link.assignAdmission.item.e eVar) {
        return (com.disney.wdpro.hawkeye.ui.link.assignAdmission.item.g) tk0.i.e(jVar.h(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.ui.link.assignAdmission.item.g get() {
        return c(this.module, (com.disney.wdpro.hawkeye.ui.link.assignAdmission.item.e) this.dlrAssignAdmissionAdapterViewTypeFactoryProvider.get());
    }
}
