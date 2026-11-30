package com.disney.wdpro.virtualqueue.ui.conflict;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.virtualqueue.ui.common.LinkedGuestUtils;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class ConflictGuestAdapter_Factory_Factory implements e<ConflictGuestAdapter.Factory> {
    private final j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final j<n> parkAppConfigurationProvider;

    private ConflictGuestAdapter_Factory_Factory(j<LinkedGuestUtils> jVar, j<n> jVar2) {
        this.linkedGuestUtilsProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
    }

    public static ConflictGuestAdapter_Factory_Factory create(j<LinkedGuestUtils> jVar, j<n> jVar2) {
        return new ConflictGuestAdapter_Factory_Factory(jVar, jVar2);
    }

    public static ConflictGuestAdapter.Factory newInstance(LinkedGuestUtils linkedGuestUtils, n nVar) {
        return new ConflictGuestAdapter.Factory(linkedGuestUtils, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ConflictGuestAdapter.Factory m259get() {
        return newInstance((LinkedGuestUtils) this.linkedGuestUtilsProvider.get(), (n) this.parkAppConfigurationProvider.get());
    }
}
