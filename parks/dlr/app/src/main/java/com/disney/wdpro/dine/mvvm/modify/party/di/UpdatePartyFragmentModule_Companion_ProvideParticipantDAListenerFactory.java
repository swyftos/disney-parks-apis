package com.disney.wdpro.dine.mvvm.modify.party.di;

import com.disney.wdpro.dine.mvvm.modify.party.UpdatePartyFragment;
import com.disney.wdpro.dine.mvvm.modify.party.UpdatePartyViewModel;
import com.disney.wdpro.dine.mvvm.modify.party.adapter.ParticipantDA;
import com.disney.wdpro.fnb.commons.k;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class UpdatePartyFragmentModule_Companion_ProvideParticipantDAListenerFactory implements e<ParticipantDA.ActionListener> {
    private final j<k<UpdatePartyViewModel>> factoryProvider;
    private final j<UpdatePartyFragment> fragmentProvider;

    private UpdatePartyFragmentModule_Companion_ProvideParticipantDAListenerFactory(j<UpdatePartyFragment> jVar, j<k<UpdatePartyViewModel>> jVar2) {
        this.fragmentProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static UpdatePartyFragmentModule_Companion_ProvideParticipantDAListenerFactory create(j<UpdatePartyFragment> jVar, j<k<UpdatePartyViewModel>> jVar2) {
        return new UpdatePartyFragmentModule_Companion_ProvideParticipantDAListenerFactory(jVar, jVar2);
    }

    public static ParticipantDA.ActionListener provideParticipantDAListener(UpdatePartyFragment updatePartyFragment, k<UpdatePartyViewModel> kVar) {
        return (ParticipantDA.ActionListener) i.e(UpdatePartyFragmentModule.INSTANCE.provideParticipantDAListener(updatePartyFragment, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ParticipantDA.ActionListener m344get() {
        return provideParticipantDAListener((UpdatePartyFragment) this.fragmentProvider.get(), (k) this.factoryProvider.get());
    }
}
