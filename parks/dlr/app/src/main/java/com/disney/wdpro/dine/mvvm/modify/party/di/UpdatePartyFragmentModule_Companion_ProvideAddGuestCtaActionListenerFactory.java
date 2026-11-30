package com.disney.wdpro.dine.mvvm.modify.party.di;

import com.disney.wdpro.dine.mvvm.modify.party.UpdatePartyFragment;
import com.disney.wdpro.dine.mvvm.modify.party.UpdatePartyViewModel;
import com.disney.wdpro.dine.mvvm.modify.party.adapter.DiningPartyAddGuestDA;
import com.disney.wdpro.fnb.commons.k;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class UpdatePartyFragmentModule_Companion_ProvideAddGuestCtaActionListenerFactory implements e<DiningPartyAddGuestDA.ActionListener> {
    private final j<k<UpdatePartyViewModel>> factoryProvider;
    private final j<UpdatePartyFragment> fragmentProvider;

    private UpdatePartyFragmentModule_Companion_ProvideAddGuestCtaActionListenerFactory(j<UpdatePartyFragment> jVar, j<k<UpdatePartyViewModel>> jVar2) {
        this.fragmentProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static UpdatePartyFragmentModule_Companion_ProvideAddGuestCtaActionListenerFactory create(j<UpdatePartyFragment> jVar, j<k<UpdatePartyViewModel>> jVar2) {
        return new UpdatePartyFragmentModule_Companion_ProvideAddGuestCtaActionListenerFactory(jVar, jVar2);
    }

    public static DiningPartyAddGuestDA.ActionListener provideAddGuestCtaActionListener(UpdatePartyFragment updatePartyFragment, k<UpdatePartyViewModel> kVar) {
        return (DiningPartyAddGuestDA.ActionListener) i.e(UpdatePartyFragmentModule.INSTANCE.provideAddGuestCtaActionListener(updatePartyFragment, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DiningPartyAddGuestDA.ActionListener m343get() {
        return provideAddGuestCtaActionListener((UpdatePartyFragment) this.fragmentProvider.get(), (k) this.factoryProvider.get());
    }
}
