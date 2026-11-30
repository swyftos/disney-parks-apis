package com.disney.wdpro.dine.mvvm.modify.party.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.modify.party.adapter.ParticipantDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class UpdatePartyFragmentModule_ProvideParticipantDaFactory implements e<c<?, ?>> {
    private final j<ParticipantDA> delegateProvider;
    private final UpdatePartyFragmentModule module;

    private UpdatePartyFragmentModule_ProvideParticipantDaFactory(UpdatePartyFragmentModule updatePartyFragmentModule, j<ParticipantDA> jVar) {
        this.module = updatePartyFragmentModule;
        this.delegateProvider = jVar;
    }

    public static UpdatePartyFragmentModule_ProvideParticipantDaFactory create(UpdatePartyFragmentModule updatePartyFragmentModule, j<ParticipantDA> jVar) {
        return new UpdatePartyFragmentModule_ProvideParticipantDaFactory(updatePartyFragmentModule, jVar);
    }

    public static c<?, ?> provideParticipantDa(UpdatePartyFragmentModule updatePartyFragmentModule, ParticipantDA participantDA) {
        return (c) i.e(updatePartyFragmentModule.provideParticipantDa(participantDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m347get() {
        return provideParticipantDa(this.module, (ParticipantDA) this.delegateProvider.get());
    }
}
