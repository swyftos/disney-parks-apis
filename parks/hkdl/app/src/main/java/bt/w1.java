package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class w1 implements dl0.e<com.disney.wdpro.commons.adapter.c> {
    private final m module;
    private final dl0.j<at.o1> specialTicketsEventDelegateAdapterProvider;

    private w1(m mVar, dl0.j<at.o1> jVar) {
        this.module = mVar;
        this.specialTicketsEventDelegateAdapterProvider = jVar;
    }

    public static w1 a(m mVar, dl0.j<at.o1> jVar) {
        return new w1(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, at.o1 o1Var) {
        return (com.disney.wdpro.commons.adapter.c) dl0.i.e(mVar.j0(o1Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (at.o1) this.specialTicketsEventDelegateAdapterProvider.get());
    }
}
