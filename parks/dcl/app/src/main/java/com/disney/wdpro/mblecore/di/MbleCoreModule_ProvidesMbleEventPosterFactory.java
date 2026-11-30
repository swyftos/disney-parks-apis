package com.disney.wdpro.mblecore.di;

import com.disney.wdpro.mblecore.events.MbleEventPoster;
import com.disney.wdpro.mblecore.events.MbleEventPosterImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class MbleCoreModule_ProvidesMbleEventPosterFactory implements Factory<MbleEventPoster> {
    private final Provider<MbleEventPosterImpl> implProvider;
    private final MbleCoreModule module;

    private MbleCoreModule_ProvidesMbleEventPosterFactory(MbleCoreModule module, Provider<MbleEventPosterImpl> implProvider) {
        this.module = module;
        this.implProvider = implProvider;
    }

    @Override // javax.inject.Provider
    public MbleEventPoster get() {
        return providesMbleEventPoster(this.module, this.implProvider.get());
    }

    public static MbleCoreModule_ProvidesMbleEventPosterFactory create(MbleCoreModule module, Provider<MbleEventPosterImpl> implProvider) {
        return new MbleCoreModule_ProvidesMbleEventPosterFactory(module, implProvider);
    }

    public static MbleEventPoster providesMbleEventPoster(MbleCoreModule instance, MbleEventPosterImpl impl) {
        return (MbleEventPoster) Preconditions.checkNotNullFromProvides(instance.providesMbleEventPoster(impl));
    }
}
