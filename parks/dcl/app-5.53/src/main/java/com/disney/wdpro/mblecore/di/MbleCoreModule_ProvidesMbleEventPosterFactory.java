package com.disney.wdpro.mblecore.di;

import com.disney.wdpro.mblecore.events.MbleEventPoster;
import com.disney.wdpro.mblecore.events.MbleEventPosterImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class MbleCoreModule_ProvidesMbleEventPosterFactory implements Factory<MbleEventPoster> {
    private final Provider<MbleEventPosterImpl> implProvider;
    private final MbleCoreModule module;

    private MbleCoreModule_ProvidesMbleEventPosterFactory(MbleCoreModule module, Provider<MbleEventPosterImpl> implProvider) {
        this.module = module;
        this.implProvider = implProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleEventPoster m9809get() {
        return providesMbleEventPoster(this.module, (MbleEventPosterImpl) this.implProvider.get());
    }

    public static MbleCoreModule_ProvidesMbleEventPosterFactory create(MbleCoreModule module, Provider<MbleEventPosterImpl> implProvider) {
        return new MbleCoreModule_ProvidesMbleEventPosterFactory(module, implProvider);
    }

    public static MbleEventPoster providesMbleEventPoster(MbleCoreModule instance, MbleEventPosterImpl impl) {
        return (MbleEventPoster) Preconditions.checkNotNullFromProvides(instance.providesMbleEventPoster(impl));
    }
}
