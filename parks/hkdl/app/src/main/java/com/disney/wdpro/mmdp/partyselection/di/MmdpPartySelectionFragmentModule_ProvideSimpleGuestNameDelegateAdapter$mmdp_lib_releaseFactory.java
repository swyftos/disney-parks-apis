package com.disney.wdpro.mmdp.partyselection.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.mmdp.partyselection.adapter.SimpleGuestNameDelegateAdapter;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpPartySelectionFragmentModule_ProvideSimpleGuestNameDelegateAdapter$mmdp_lib_releaseFactory implements e<c<?, ?>> {
    private final j<SimpleGuestNameDelegateAdapter> adapterProvider;
    private final MmdpPartySelectionFragmentModule module;

    private MmdpPartySelectionFragmentModule_ProvideSimpleGuestNameDelegateAdapter$mmdp_lib_releaseFactory(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule, j<SimpleGuestNameDelegateAdapter> jVar) {
        this.module = mmdpPartySelectionFragmentModule;
        this.adapterProvider = jVar;
    }

    public static MmdpPartySelectionFragmentModule_ProvideSimpleGuestNameDelegateAdapter$mmdp_lib_releaseFactory create(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule, j<SimpleGuestNameDelegateAdapter> jVar) {
        return new MmdpPartySelectionFragmentModule_ProvideSimpleGuestNameDelegateAdapter$mmdp_lib_releaseFactory(mmdpPartySelectionFragmentModule, jVar);
    }

    public static c<?, ?> provideSimpleGuestNameDelegateAdapter$mmdp_lib_release(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule, SimpleGuestNameDelegateAdapter simpleGuestNameDelegateAdapter) {
        return (c) i.e(mmdpPartySelectionFragmentModule.provideSimpleGuestNameDelegateAdapter$mmdp_lib_release(simpleGuestNameDelegateAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m275get() {
        return provideSimpleGuestNameDelegateAdapter$mmdp_lib_release(this.module, (SimpleGuestNameDelegateAdapter) this.adapterProvider.get());
    }
}
