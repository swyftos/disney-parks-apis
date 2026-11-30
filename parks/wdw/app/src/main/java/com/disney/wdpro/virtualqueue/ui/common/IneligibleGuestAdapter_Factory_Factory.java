package com.disney.wdpro.virtualqueue.ui.common;

/* JADX INFO: loaded from: classes30.dex */
public final class IneligibleGuestAdapter_Factory_Factory implements jm0.e<IneligibleGuestAdapter.Factory> {
    private final jm0.j<LinkedGuestUtils> linkedGuestUtilsProvider;

    private IneligibleGuestAdapter_Factory_Factory(jm0.j<LinkedGuestUtils> jVar) {
        this.linkedGuestUtilsProvider = jVar;
    }

    public static IneligibleGuestAdapter_Factory_Factory create(jm0.j<LinkedGuestUtils> jVar) {
        return new IneligibleGuestAdapter_Factory_Factory(jVar);
    }

    public static IneligibleGuestAdapter.Factory newInstance(LinkedGuestUtils linkedGuestUtils) {
        return new IneligibleGuestAdapter.Factory(linkedGuestUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public IneligibleGuestAdapter.Factory m134get() {
        return newInstance((LinkedGuestUtils) this.linkedGuestUtilsProvider.get());
    }
}
