package com.disney.wdpro.virtualqueue.ui.common;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class IneligibleGuestAdapter_Factory_Factory implements tk0.e<IneligibleGuestAdapter.Factory> {
    private final tk0.j<LinkedGuestUtils> linkedGuestUtilsProvider;

    private IneligibleGuestAdapter_Factory_Factory(tk0.j<LinkedGuestUtils> jVar) {
        this.linkedGuestUtilsProvider = jVar;
    }

    public static IneligibleGuestAdapter_Factory_Factory create(tk0.j<LinkedGuestUtils> jVar) {
        return new IneligibleGuestAdapter_Factory_Factory(jVar);
    }

    public static IneligibleGuestAdapter.Factory newInstance(LinkedGuestUtils linkedGuestUtils) {
        return new IneligibleGuestAdapter.Factory(linkedGuestUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public IneligibleGuestAdapter.Factory m231get() {
        return newInstance((LinkedGuestUtils) this.linkedGuestUtilsProvider.get());
    }
}
