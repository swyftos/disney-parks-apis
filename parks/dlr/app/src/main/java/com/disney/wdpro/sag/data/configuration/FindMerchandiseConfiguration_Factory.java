package com.disney.wdpro.sag.data.configuration;

import com.disney.wdpro.commons.settings.f;
import com.disney.wdpro.sag.data.datasource.database.ScanAndGoRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class FindMerchandiseConfiguration_Factory implements e<FindMerchandiseConfiguration> {
    private final j<ScanAndGoRepository> repositoryProvider;
    private final j<f> secretConfigProvider;

    private FindMerchandiseConfiguration_Factory(j<ScanAndGoRepository> jVar, j<f> jVar2) {
        this.repositoryProvider = jVar;
        this.secretConfigProvider = jVar2;
    }

    public static FindMerchandiseConfiguration_Factory create(j<ScanAndGoRepository> jVar, j<f> jVar2) {
        return new FindMerchandiseConfiguration_Factory(jVar, jVar2);
    }

    public static FindMerchandiseConfiguration newInstance(ScanAndGoRepository scanAndGoRepository, f fVar) {
        return new FindMerchandiseConfiguration(scanAndGoRepository, fVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FindMerchandiseConfiguration m161get() {
        return newInstance((ScanAndGoRepository) this.repositoryProvider.get(), (f) this.secretConfigProvider.get());
    }
}
