package com.disney.wdpro.virtualqueue.ui.common;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class IneligibleGuestAdapter_Factory_Factory implements dl0.e<IneligibleGuestAdapter.Factory> {
    private final dl0.j<LinkedGuestUtils> linkedGuestUtilsProvider;

    private IneligibleGuestAdapter_Factory_Factory(dl0.j<LinkedGuestUtils> jVar) {
        this.linkedGuestUtilsProvider = jVar;
    }

    public static IneligibleGuestAdapter_Factory_Factory create(dl0.j<LinkedGuestUtils> jVar) {
        return new IneligibleGuestAdapter_Factory_Factory(jVar);
    }

    public static IneligibleGuestAdapter.Factory newInstance(LinkedGuestUtils linkedGuestUtils) {
        return new IneligibleGuestAdapter.Factory(linkedGuestUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public IneligibleGuestAdapter.Factory m248get() {
        return newInstance((LinkedGuestUtils) this.linkedGuestUtilsProvider.get());
    }
}
