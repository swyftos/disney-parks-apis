package com.disney.wdpro.mmdp.partyselection.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.mmdp.partyselection.adapter.GuestSelectionRowDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpPartySelectionFragmentModule_ProvideGuestSelectionRow$mmdp_lib_releaseFactory implements e<c<?, ?>> {
    private final j<GuestSelectionRowDA> guestSelectionRowDAProvider;
    private final MmdpPartySelectionFragmentModule module;

    private MmdpPartySelectionFragmentModule_ProvideGuestSelectionRow$mmdp_lib_releaseFactory(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule, j<GuestSelectionRowDA> jVar) {
        this.module = mmdpPartySelectionFragmentModule;
        this.guestSelectionRowDAProvider = jVar;
    }

    public static MmdpPartySelectionFragmentModule_ProvideGuestSelectionRow$mmdp_lib_releaseFactory create(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule, j<GuestSelectionRowDA> jVar) {
        return new MmdpPartySelectionFragmentModule_ProvideGuestSelectionRow$mmdp_lib_releaseFactory(mmdpPartySelectionFragmentModule, jVar);
    }

    public static c<?, ?> provideGuestSelectionRow$mmdp_lib_release(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule, GuestSelectionRowDA guestSelectionRowDA) {
        return (c) i.e(mmdpPartySelectionFragmentModule.provideGuestSelectionRow$mmdp_lib_release(guestSelectionRowDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m268get() {
        return provideGuestSelectionRow$mmdp_lib_release(this.module, (GuestSelectionRowDA) this.guestSelectionRowDAProvider.get());
    }
}
