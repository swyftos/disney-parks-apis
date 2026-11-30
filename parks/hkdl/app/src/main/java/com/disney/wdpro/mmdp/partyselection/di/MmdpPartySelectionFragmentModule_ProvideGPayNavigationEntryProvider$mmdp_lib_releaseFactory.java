package com.disney.wdpro.mmdp.partyselection.di;

import com.disney.wdpro.mmdp.partyselection.GPayNavigationEntryProvider;
import com.disney.wdpro.mmdp.partyselection.GPayNavigationEntryProviderImpl;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpPartySelectionFragmentModule_ProvideGPayNavigationEntryProvider$mmdp_lib_releaseFactory implements e<GPayNavigationEntryProvider> {
    private final j<GPayNavigationEntryProviderImpl> gpayNavigationEntryProviderImplProvider;
    private final MmdpPartySelectionFragmentModule module;

    private MmdpPartySelectionFragmentModule_ProvideGPayNavigationEntryProvider$mmdp_lib_releaseFactory(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule, j<GPayNavigationEntryProviderImpl> jVar) {
        this.module = mmdpPartySelectionFragmentModule;
        this.gpayNavigationEntryProviderImplProvider = jVar;
    }

    public static MmdpPartySelectionFragmentModule_ProvideGPayNavigationEntryProvider$mmdp_lib_releaseFactory create(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule, j<GPayNavigationEntryProviderImpl> jVar) {
        return new MmdpPartySelectionFragmentModule_ProvideGPayNavigationEntryProvider$mmdp_lib_releaseFactory(mmdpPartySelectionFragmentModule, jVar);
    }

    public static GPayNavigationEntryProvider provideGPayNavigationEntryProvider$mmdp_lib_release(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule, GPayNavigationEntryProviderImpl gPayNavigationEntryProviderImpl) {
        return (GPayNavigationEntryProvider) i.e(mmdpPartySelectionFragmentModule.provideGPayNavigationEntryProvider$mmdp_lib_release(gPayNavigationEntryProviderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GPayNavigationEntryProvider m265get() {
        return provideGPayNavigationEntryProvider$mmdp_lib_release(this.module, (GPayNavigationEntryProviderImpl) this.gpayNavigationEntryProviderImplProvider.get());
    }
}
