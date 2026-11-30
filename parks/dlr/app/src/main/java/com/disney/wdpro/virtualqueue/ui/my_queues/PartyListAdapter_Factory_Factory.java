package com.disney.wdpro.virtualqueue.ui.my_queues;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class PartyListAdapter_Factory_Factory implements tk0.e<PartyListAdapter.Factory> {
    private final tk0.j<PartyGuestAdapter.Factory> partyGuestAdapterFactoryProvider;

    private PartyListAdapter_Factory_Factory(tk0.j<PartyGuestAdapter.Factory> jVar) {
        this.partyGuestAdapterFactoryProvider = jVar;
    }

    public static PartyListAdapter_Factory_Factory create(tk0.j<PartyGuestAdapter.Factory> jVar) {
        return new PartyListAdapter_Factory_Factory(jVar);
    }

    public static PartyListAdapter.Factory newInstance(PartyGuestAdapter.Factory factory) {
        return new PartyListAdapter.Factory(factory);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PartyListAdapter.Factory m261get() {
        return newInstance((PartyGuestAdapter.Factory) this.partyGuestAdapterFactoryProvider.get());
    }
}
