package com.disney.wdpro.sag.data.repository.facilities;

import com.disney.wdpro.facilityui.manager.p;
import com.disney.wdpro.sag.data.configuration.ScanAndGoConfiguration;
import com.disney.wdpro.sag.data.service.ScanAndGoApiClient;
import com.squareup.otto.StickyEventBus;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class ScanAndGoFinderStoresWrapperRepository_Factory implements e<ScanAndGoFinderStoresWrapperRepository> {
    private final j<StickyEventBus> busProvider;
    private final j<ScanAndGoConfiguration> configProvider;
    private final j<p> facilityUIManagerProvider;
    private final j<ScanAndGoApiClient> scanAndGoApiClientProvider;

    private ScanAndGoFinderStoresWrapperRepository_Factory(j<ScanAndGoConfiguration> jVar, j<p> jVar2, j<StickyEventBus> jVar3, j<ScanAndGoApiClient> jVar4) {
        this.configProvider = jVar;
        this.facilityUIManagerProvider = jVar2;
        this.busProvider = jVar3;
        this.scanAndGoApiClientProvider = jVar4;
    }

    public static ScanAndGoFinderStoresWrapperRepository_Factory create(j<ScanAndGoConfiguration> jVar, j<p> jVar2, j<StickyEventBus> jVar3, j<ScanAndGoApiClient> jVar4) {
        return new ScanAndGoFinderStoresWrapperRepository_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static ScanAndGoFinderStoresWrapperRepository newInstance(ScanAndGoConfiguration scanAndGoConfiguration, p pVar, StickyEventBus stickyEventBus, ScanAndGoApiClient scanAndGoApiClient) {
        return new ScanAndGoFinderStoresWrapperRepository(scanAndGoConfiguration, pVar, stickyEventBus, scanAndGoApiClient);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScanAndGoFinderStoresWrapperRepository m86get() {
        return newInstance((ScanAndGoConfiguration) this.configProvider.get(), (p) this.facilityUIManagerProvider.get(), (StickyEventBus) this.busProvider.get(), (ScanAndGoApiClient) this.scanAndGoApiClientProvider.get());
    }
}
