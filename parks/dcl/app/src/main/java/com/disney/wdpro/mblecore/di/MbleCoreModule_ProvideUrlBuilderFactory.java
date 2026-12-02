package com.disney.wdpro.mblecore.di;

import com.disney.wdpro.mblecore.api.UrlBuilder;
import com.disney.wdpro.mblecore.api.UrlBuilderImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes4.dex */
public final class MbleCoreModule_ProvideUrlBuilderFactory implements Factory<UrlBuilder> {
    private final Provider<UrlBuilderImpl> implProvider;
    private final MbleCoreModule module;

    private MbleCoreModule_ProvideUrlBuilderFactory(MbleCoreModule module, Provider<UrlBuilderImpl> implProvider) {
        this.module = module;
        this.implProvider = implProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UrlBuilder m9804get() {
        return provideUrlBuilder(this.module, (UrlBuilderImpl) this.implProvider.get());
    }

    public static MbleCoreModule_ProvideUrlBuilderFactory create(MbleCoreModule module, Provider<UrlBuilderImpl> implProvider) {
        return new MbleCoreModule_ProvideUrlBuilderFactory(module, implProvider);
    }

    public static UrlBuilder provideUrlBuilder(MbleCoreModule instance, UrlBuilderImpl impl) {
        return (UrlBuilder) Preconditions.checkNotNullFromProvides(instance.provideUrlBuilder(impl));
    }
}
