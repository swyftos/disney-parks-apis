package com.disney.wdpro.dine.mvvm.modify.party.adapter;

import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class DiningPartyAddGuestDA_Factory implements e<DiningPartyAddGuestDA> {
    private final j<DiningPartyAddGuestDA.ActionListener> actionListenerProvider;

    private DiningPartyAddGuestDA_Factory(j<DiningPartyAddGuestDA.ActionListener> jVar) {
        this.actionListenerProvider = jVar;
    }

    public static DiningPartyAddGuestDA_Factory create(j<DiningPartyAddGuestDA.ActionListener> jVar) {
        return new DiningPartyAddGuestDA_Factory(jVar);
    }

    public static DiningPartyAddGuestDA newInstance(DiningPartyAddGuestDA.ActionListener actionListener) {
        return new DiningPartyAddGuestDA(actionListener);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DiningPartyAddGuestDA m402get() {
        return newInstance((DiningPartyAddGuestDA.ActionListener) this.actionListenerProvider.get());
    }
}
