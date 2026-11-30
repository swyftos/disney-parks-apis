package com.go.disney.disneycruise.di;

import com.disney.wdpro.httpclient.HttpUrlConnectionClientAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class DclPaymentsModule_ProvidesHttpUrlConnectionClientAdapterFactory implements Factory<HttpUrlConnectionClientAdapter> {
    private final DclPaymentsModule module;

    private DclPaymentsModule_ProvidesHttpUrlConnectionClientAdapterFactory(DclPaymentsModule dclPaymentsModule) {
        this.module = dclPaymentsModule;
    }

    @Override // javax.inject.Provider
    public HttpUrlConnectionClientAdapter get() {
        return providesHttpUrlConnectionClientAdapter(this.module);
    }

    public static DclPaymentsModule_ProvidesHttpUrlConnectionClientAdapterFactory create(DclPaymentsModule dclPaymentsModule) {
        return new DclPaymentsModule_ProvidesHttpUrlConnectionClientAdapterFactory(dclPaymentsModule);
    }

    public static HttpUrlConnectionClientAdapter providesHttpUrlConnectionClientAdapter(DclPaymentsModule dclPaymentsModule) {
        return (HttpUrlConnectionClientAdapter) Preconditions.checkNotNullFromProvides(dclPaymentsModule.providesHttpUrlConnectionClientAdapter());
    }
}
