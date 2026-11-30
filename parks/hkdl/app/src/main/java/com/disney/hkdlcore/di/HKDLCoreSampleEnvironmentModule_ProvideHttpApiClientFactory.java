package com.disney.hkdlcore.di;

import android.content.Context;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.l;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class HKDLCoreSampleEnvironmentModule_ProvideHttpApiClientFactory implements e<l> {
    private final j<kw.a> akamaiManagerProvider;
    private final j<Context> contextProvider;
    private final j<h> decoderProvider;
    private final HKDLCoreSampleEnvironmentModule module;

    private HKDLCoreSampleEnvironmentModule_ProvideHttpApiClientFactory(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule, j<Context> jVar, j<h> jVar2, j<kw.a> jVar3) {
        this.module = hKDLCoreSampleEnvironmentModule;
        this.contextProvider = jVar;
        this.decoderProvider = jVar2;
        this.akamaiManagerProvider = jVar3;
    }

    public static HKDLCoreSampleEnvironmentModule_ProvideHttpApiClientFactory create(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule, j<Context> jVar, j<h> jVar2, j<kw.a> jVar3) {
        return new HKDLCoreSampleEnvironmentModule_ProvideHttpApiClientFactory(hKDLCoreSampleEnvironmentModule, jVar, jVar2, jVar3);
    }

    public static l provideHttpApiClient(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule, Context context, h hVar, kw.a aVar) {
        return (l) i.e(hKDLCoreSampleEnvironmentModule.provideHttpApiClient(context, hVar, aVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public l m315get() {
        return provideHttpApiClient(this.module, (Context) this.contextProvider.get(), (h) this.decoderProvider.get(), (kw.a) this.akamaiManagerProvider.get());
    }
}
