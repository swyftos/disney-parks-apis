package com.disney.wdpro.mmdp.partyselection.di;

import com.disney.wdpro.mmdp.partyselection.manager.MmdpPartySelectionPassManager;
import com.disney.wdpro.mmdp.partyselection.manager.MmdpPassManager;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpPartySelectionFragmentModule_ProvidesMmdpPassManager$mmdp_lib_releaseFactory implements e<MmdpPassManager> {
    private final MmdpPartySelectionFragmentModule module;
    private final j<MmdpPartySelectionPassManager> passManagerProvider;

    private MmdpPartySelectionFragmentModule_ProvidesMmdpPassManager$mmdp_lib_releaseFactory(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule, j<MmdpPartySelectionPassManager> jVar) {
        this.module = mmdpPartySelectionFragmentModule;
        this.passManagerProvider = jVar;
    }

    public static MmdpPartySelectionFragmentModule_ProvidesMmdpPassManager$mmdp_lib_releaseFactory create(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule, j<MmdpPartySelectionPassManager> jVar) {
        return new MmdpPartySelectionFragmentModule_ProvidesMmdpPassManager$mmdp_lib_releaseFactory(mmdpPartySelectionFragmentModule, jVar);
    }

    public static MmdpPassManager providesMmdpPassManager$mmdp_lib_release(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule, MmdpPartySelectionPassManager mmdpPartySelectionPassManager) {
        return (MmdpPassManager) i.e(mmdpPartySelectionFragmentModule.providesMmdpPassManager$mmdp_lib_release(mmdpPartySelectionPassManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpPassManager m276get() {
        return providesMmdpPassManager$mmdp_lib_release(this.module, (MmdpPartySelectionPassManager) this.passManagerProvider.get());
    }
}
