package com.go.disney.disneycruise.di;

import com.disney.wdpro.httpclient.HttpUrlConnectionClientAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclPaymentsModule_ProvidesHttpUrlConnectionClientAdapterFactory implements Factory<HttpUrlConnectionClientAdapter> {
    private final DclPaymentsModule module;

    private DclPaymentsModule_ProvidesHttpUrlConnectionClientAdapterFactory(DclPaymentsModule dclPaymentsModule) {
        this.module = dclPaymentsModule;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HttpUrlConnectionClientAdapter m1112get() {
        return providesHttpUrlConnectionClientAdapter(this.module);
    }

    public static DclPaymentsModule_ProvidesHttpUrlConnectionClientAdapterFactory create(DclPaymentsModule dclPaymentsModule) {
        return new DclPaymentsModule_ProvidesHttpUrlConnectionClientAdapterFactory(dclPaymentsModule);
    }

    public static HttpUrlConnectionClientAdapter providesHttpUrlConnectionClientAdapter(DclPaymentsModule dclPaymentsModule) {
        return (HttpUrlConnectionClientAdapter) Preconditions.checkNotNullFromProvides(dclPaymentsModule.providesHttpUrlConnectionClientAdapter());
    }
}
