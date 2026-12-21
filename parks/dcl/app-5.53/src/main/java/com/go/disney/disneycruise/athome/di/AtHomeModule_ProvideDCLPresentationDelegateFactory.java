package com.go.disney.disneycruise.athome.di;

import com.go.disney.disneycruise.athome.utils.DCLPresentationDelegate;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomeModule_ProvideDCLPresentationDelegateFactory implements Factory<DCLPresentationDelegate> {
    private final AtHomeModule module;

    private AtHomeModule_ProvideDCLPresentationDelegateFactory(AtHomeModule module) {
        this.module = module;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DCLPresentationDelegate m277get() {
        return provideDCLPresentationDelegate(this.module);
    }

    public static AtHomeModule_ProvideDCLPresentationDelegateFactory create(AtHomeModule module) {
        return new AtHomeModule_ProvideDCLPresentationDelegateFactory(module);
    }

    public static DCLPresentationDelegate provideDCLPresentationDelegate(AtHomeModule instance) {
        return (DCLPresentationDelegate) Preconditions.checkNotNullFromProvides(instance.provideDCLPresentationDelegate());
    }
}
