package com.disney.wdpro.virtualqueue.ui.create_party;

import com.disney.wdpro.virtualqueue.ui.common.LinkedGuestUtils;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class TripsIneligibleGuestAdapter_Factory_Factory implements dl0.e<TripsIneligibleGuestAdapter.Factory> {
    private final j<LinkedGuestUtils> linkedGuestUtilsProvider;

    private TripsIneligibleGuestAdapter_Factory_Factory(j<LinkedGuestUtils> jVar) {
        this.linkedGuestUtilsProvider = jVar;
    }

    public static TripsIneligibleGuestAdapter_Factory_Factory create(j<LinkedGuestUtils> jVar) {
        return new TripsIneligibleGuestAdapter_Factory_Factory(jVar);
    }

    public static TripsIneligibleGuestAdapter.Factory newInstance(LinkedGuestUtils linkedGuestUtils) {
        return new TripsIneligibleGuestAdapter.Factory(linkedGuestUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TripsIneligibleGuestAdapter.Factory m266get() {
        return newInstance((LinkedGuestUtils) this.linkedGuestUtilsProvider.get());
    }
}
