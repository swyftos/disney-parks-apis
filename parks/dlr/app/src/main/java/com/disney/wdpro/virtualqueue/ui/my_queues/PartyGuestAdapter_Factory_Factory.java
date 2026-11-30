package com.disney.wdpro.virtualqueue.ui.my_queues;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.virtualqueue.ui.common.LinkedGuestUtils;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class PartyGuestAdapter_Factory_Factory implements tk0.e<PartyGuestAdapter.Factory> {
    private final tk0.j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final tk0.j<n> parkAppConfigurationProvider;

    private PartyGuestAdapter_Factory_Factory(tk0.j<n> jVar, tk0.j<LinkedGuestUtils> jVar2) {
        this.parkAppConfigurationProvider = jVar;
        this.linkedGuestUtilsProvider = jVar2;
    }

    public static PartyGuestAdapter_Factory_Factory create(tk0.j<n> jVar, tk0.j<LinkedGuestUtils> jVar2) {
        return new PartyGuestAdapter_Factory_Factory(jVar, jVar2);
    }

    public static PartyGuestAdapter.Factory newInstance(n nVar, LinkedGuestUtils linkedGuestUtils) {
        return new PartyGuestAdapter.Factory(nVar, linkedGuestUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PartyGuestAdapter.Factory m259get() {
        return newInstance((n) this.parkAppConfigurationProvider.get(), (LinkedGuestUtils) this.linkedGuestUtilsProvider.get());
    }
}
