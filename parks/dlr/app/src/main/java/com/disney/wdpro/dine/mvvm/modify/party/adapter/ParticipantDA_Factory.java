package com.disney.wdpro.dine.mvvm.modify.party.adapter;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ParticipantDA_Factory implements e<ParticipantDA> {
    private final j<ParticipantDA.ActionListener> actionListenerProvider;

    private ParticipantDA_Factory(j<ParticipantDA.ActionListener> jVar) {
        this.actionListenerProvider = jVar;
    }

    public static ParticipantDA_Factory create(j<ParticipantDA.ActionListener> jVar) {
        return new ParticipantDA_Factory(jVar);
    }

    public static ParticipantDA newInstance(ParticipantDA.ActionListener actionListener) {
        return new ParticipantDA(actionListener);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ParticipantDA m339get() {
        return newInstance((ParticipantDA.ActionListener) this.actionListenerProvider.get());
    }
}
