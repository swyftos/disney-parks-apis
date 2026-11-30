package com.disney.wdpro.sag.store_list_uplift.data.api;

import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.sag.data.configuration.ScanAndGoApiConfiguration;
import tk0.e;
import tk0.j;
import yp.b;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class StoreListUpliftApiClientImpl_Factory implements e<StoreListUpliftApiClientImpl> {
    private final j<h.a> decoderProvider;
    private final j<b> dispatcherProvider;
    private final j<y> httpApiClientProvider;
    private final j<ScanAndGoApiConfiguration> scanAndGoApiConfigurationProvider;

    private StoreListUpliftApiClientImpl_Factory(j<y> jVar, j<h.a> jVar2, j<ScanAndGoApiConfiguration> jVar3, j<b> jVar4) {
        this.httpApiClientProvider = jVar;
        this.decoderProvider = jVar2;
        this.scanAndGoApiConfigurationProvider = jVar3;
        this.dispatcherProvider = jVar4;
    }

    public static StoreListUpliftApiClientImpl_Factory create(j<y> jVar, j<h.a> jVar2, j<ScanAndGoApiConfiguration> jVar3, j<b> jVar4) {
        return new StoreListUpliftApiClientImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static StoreListUpliftApiClientImpl newInstance(y yVar, h.a aVar, ScanAndGoApiConfiguration scanAndGoApiConfiguration, b bVar) {
        return new StoreListUpliftApiClientImpl(yVar, aVar, scanAndGoApiConfiguration, bVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public StoreListUpliftApiClientImpl m291get() {
        return newInstance((y) this.httpApiClientProvider.get(), (h.a) this.decoderProvider.get(), (ScanAndGoApiConfiguration) this.scanAndGoApiConfigurationProvider.get(), (b) this.dispatcherProvider.get());
    }
}
