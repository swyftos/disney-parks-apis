package com.disney.wdpro.sag.data.configuration;

import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.sag.data.datasource.database.ScanAndGoRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScanAndGoFeatureToggles_Factory implements e<ScanAndGoFeatureToggles> {
    private final j<a> appVersionUtilsProvider;
    private final j<ScanAndGoConfiguration> configurationProvider;
    private final j<ScanAndGoRepository> repositoryProvider;

    private ScanAndGoFeatureToggles_Factory(j<ScanAndGoRepository> jVar, j<a> jVar2, j<ScanAndGoConfiguration> jVar3) {
        this.repositoryProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
        this.configurationProvider = jVar3;
    }

    public static ScanAndGoFeatureToggles_Factory create(j<ScanAndGoRepository> jVar, j<a> jVar2, j<ScanAndGoConfiguration> jVar3) {
        return new ScanAndGoFeatureToggles_Factory(jVar, jVar2, jVar3);
    }

    public static ScanAndGoFeatureToggles newInstance(ScanAndGoRepository scanAndGoRepository, a aVar, ScanAndGoConfiguration scanAndGoConfiguration) {
        return new ScanAndGoFeatureToggles(scanAndGoRepository, aVar, scanAndGoConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScanAndGoFeatureToggles m162get() {
        return newInstance((ScanAndGoRepository) this.repositoryProvider.get(), (a) this.appVersionUtilsProvider.get(), (ScanAndGoConfiguration) this.configurationProvider.get());
    }
}
