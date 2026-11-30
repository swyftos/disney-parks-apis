package com.disney.wdpro.mmdp.partyselection.di;

import com.disney.wdpro.mmdp.partyselection.factory.PartySelectionAdapterModelsFactory;
import com.disney.wdpro.mmdp.partyselection.factory.PartySelectionAdapterModelsFactoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpPartySelectionFragmentModule_ProvidePartySelectionModelFactory$mmdp_lib_releaseFactory implements e<PartySelectionAdapterModelsFactory> {
    private final j<PartySelectionAdapterModelsFactoryImpl> implProvider;
    private final MmdpPartySelectionFragmentModule module;

    private MmdpPartySelectionFragmentModule_ProvidePartySelectionModelFactory$mmdp_lib_releaseFactory(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule, j<PartySelectionAdapterModelsFactoryImpl> jVar) {
        this.module = mmdpPartySelectionFragmentModule;
        this.implProvider = jVar;
    }

    public static MmdpPartySelectionFragmentModule_ProvidePartySelectionModelFactory$mmdp_lib_releaseFactory create(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule, j<PartySelectionAdapterModelsFactoryImpl> jVar) {
        return new MmdpPartySelectionFragmentModule_ProvidePartySelectionModelFactory$mmdp_lib_releaseFactory(mmdpPartySelectionFragmentModule, jVar);
    }

    public static PartySelectionAdapterModelsFactory providePartySelectionModelFactory$mmdp_lib_release(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule, PartySelectionAdapterModelsFactoryImpl partySelectionAdapterModelsFactoryImpl) {
        return (PartySelectionAdapterModelsFactory) i.e(mmdpPartySelectionFragmentModule.providePartySelectionModelFactory$mmdp_lib_release(partySelectionAdapterModelsFactoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PartySelectionAdapterModelsFactory m273get() {
        return providePartySelectionModelFactory$mmdp_lib_release(this.module, (PartySelectionAdapterModelsFactoryImpl) this.implProvider.get());
    }
}
