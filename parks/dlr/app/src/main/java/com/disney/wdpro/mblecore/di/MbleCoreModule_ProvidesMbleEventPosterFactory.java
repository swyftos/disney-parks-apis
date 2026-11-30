package com.disney.wdpro.mblecore.di;

import com.disney.wdpro.mblecore.events.MbleEventPoster;
import com.disney.wdpro.mblecore.events.MbleEventPosterImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class MbleCoreModule_ProvidesMbleEventPosterFactory implements e<MbleEventPoster> {
    private final j<MbleEventPosterImpl> implProvider;
    private final MbleCoreModule module;

    private MbleCoreModule_ProvidesMbleEventPosterFactory(MbleCoreModule mbleCoreModule, j<MbleEventPosterImpl> jVar) {
        this.module = mbleCoreModule;
        this.implProvider = jVar;
    }

    public static MbleCoreModule_ProvidesMbleEventPosterFactory create(MbleCoreModule mbleCoreModule, j<MbleEventPosterImpl> jVar) {
        return new MbleCoreModule_ProvidesMbleEventPosterFactory(mbleCoreModule, jVar);
    }

    public static MbleEventPoster providesMbleEventPoster(MbleCoreModule mbleCoreModule, MbleEventPosterImpl mbleEventPosterImpl) {
        return (MbleEventPoster) i.e(mbleCoreModule.providesMbleEventPoster(mbleEventPosterImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleEventPoster m59get() {
        return providesMbleEventPoster(this.module, (MbleEventPosterImpl) this.implProvider.get());
    }
}
