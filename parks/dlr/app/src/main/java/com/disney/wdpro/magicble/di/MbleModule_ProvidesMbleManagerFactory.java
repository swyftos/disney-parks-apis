package com.disney.wdpro.magicble.di;

import com.disney.wdpro.magicble.manager.MbleManager;
import com.disney.wdpro.magicble.manager.MbleManagerImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class MbleModule_ProvidesMbleManagerFactory implements e<MbleManager> {
    private final j<MbleManagerImpl> implProvider;
    private final MbleModule module;

    private MbleModule_ProvidesMbleManagerFactory(MbleModule mbleModule, j<MbleManagerImpl> jVar) {
        this.module = mbleModule;
        this.implProvider = jVar;
    }

    public static MbleModule_ProvidesMbleManagerFactory create(MbleModule mbleModule, j<MbleManagerImpl> jVar) {
        return new MbleModule_ProvidesMbleManagerFactory(mbleModule, jVar);
    }

    public static MbleManager providesMbleManager(MbleModule mbleModule, MbleManagerImpl mbleManagerImpl) {
        return (MbleManager) i.e(mbleModule.providesMbleManager(mbleManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleManager m29get() {
        return providesMbleManager(this.module, (MbleManagerImpl) this.implProvider.get());
    }
}
