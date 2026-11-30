package com.go.disney.disneycruise.athome.di;

import com.go.disney.disneycruise.athome.utils.DCLPresentationDelegate;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomeModule_ProvideDCLPresentationDelegateFactory implements Factory<DCLPresentationDelegate> {
    private final AtHomeModule module;

    private AtHomeModule_ProvideDCLPresentationDelegateFactory(AtHomeModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public DCLPresentationDelegate get() {
        return provideDCLPresentationDelegate(this.module);
    }

    public static AtHomeModule_ProvideDCLPresentationDelegateFactory create(AtHomeModule module) {
        return new AtHomeModule_ProvideDCLPresentationDelegateFactory(module);
    }

    public static DCLPresentationDelegate provideDCLPresentationDelegate(AtHomeModule instance) {
        return (DCLPresentationDelegate) Preconditions.checkNotNullFromProvides(instance.provideDCLPresentationDelegate());
    }
}
