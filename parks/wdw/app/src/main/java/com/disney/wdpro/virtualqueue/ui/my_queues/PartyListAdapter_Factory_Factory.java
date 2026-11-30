package com.disney.wdpro.virtualqueue.ui.my_queues;

/* JADX INFO: loaded from: classes30.dex */
public final class PartyListAdapter_Factory_Factory implements jm0.e<PartyListAdapter.Factory> {
    private final jm0.j<PartyGuestAdapter.Factory> partyGuestAdapterFactoryProvider;

    private PartyListAdapter_Factory_Factory(jm0.j<PartyGuestAdapter.Factory> jVar) {
        this.partyGuestAdapterFactoryProvider = jVar;
    }

    public static PartyListAdapter_Factory_Factory create(jm0.j<PartyGuestAdapter.Factory> jVar) {
        return new PartyListAdapter_Factory_Factory(jVar);
    }

    public static PartyListAdapter.Factory newInstance(PartyGuestAdapter.Factory factory) {
        return new PartyListAdapter.Factory(factory);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PartyListAdapter.Factory m164get() {
        return newInstance((PartyGuestAdapter.Factory) this.partyGuestAdapterFactoryProvider.get());
    }
}
