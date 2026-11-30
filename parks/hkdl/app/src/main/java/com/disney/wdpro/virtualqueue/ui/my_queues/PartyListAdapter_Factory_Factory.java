package com.disney.wdpro.virtualqueue.ui.my_queues;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class PartyListAdapter_Factory_Factory implements dl0.e<PartyListAdapter.Factory> {
    private final dl0.j<PartyGuestAdapter.Factory> partyGuestAdapterFactoryProvider;

    private PartyListAdapter_Factory_Factory(dl0.j<PartyGuestAdapter.Factory> jVar) {
        this.partyGuestAdapterFactoryProvider = jVar;
    }

    public static PartyListAdapter_Factory_Factory create(dl0.j<PartyGuestAdapter.Factory> jVar) {
        return new PartyListAdapter_Factory_Factory(jVar);
    }

    public static PartyListAdapter.Factory newInstance(PartyGuestAdapter.Factory factory) {
        return new PartyListAdapter.Factory(factory);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PartyListAdapter.Factory m275get() {
        return newInstance((PartyGuestAdapter.Factory) this.partyGuestAdapterFactoryProvider.get());
    }
}
