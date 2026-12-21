package com.disney.wdpro.mblecore.api;

import com.disney.wdpro.mblecore.common.MbleCoreEnvironment;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class UrlBuilderImpl_Factory implements Factory<UrlBuilderImpl> {
    private final Provider<MbleCoreEnvironment> environmentProvider;

    private UrlBuilderImpl_Factory(Provider<MbleCoreEnvironment> environmentProvider) {
        this.environmentProvider = environmentProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UrlBuilderImpl m9791get() {
        return newInstance((MbleCoreEnvironment) this.environmentProvider.get());
    }

    public static UrlBuilderImpl_Factory create(Provider<MbleCoreEnvironment> environmentProvider) {
        return new UrlBuilderImpl_Factory(environmentProvider);
    }

    public static UrlBuilderImpl newInstance(MbleCoreEnvironment environment) {
        return new UrlBuilderImpl(environment);
    }
}
