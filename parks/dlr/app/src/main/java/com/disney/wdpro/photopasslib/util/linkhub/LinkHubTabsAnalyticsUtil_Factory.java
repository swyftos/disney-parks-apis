package com.disney.wdpro.photopasslib.util.linkhub;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.photopasslib.PhotoPassConfig;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class LinkHubTabsAnalyticsUtil_Factory implements e<LinkHubTabsAnalyticsUtil> {
    private final j<k> analyticsHelperProvider;
    private final j<PhotoPassConfig> photoPassConfigProvider;

    private LinkHubTabsAnalyticsUtil_Factory(j<PhotoPassConfig> jVar, j<k> jVar2) {
        this.photoPassConfigProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static LinkHubTabsAnalyticsUtil_Factory create(j<PhotoPassConfig> jVar, j<k> jVar2) {
        return new LinkHubTabsAnalyticsUtil_Factory(jVar, jVar2);
    }

    public static LinkHubTabsAnalyticsUtil newInstance(PhotoPassConfig photoPassConfig, k kVar) {
        return new LinkHubTabsAnalyticsUtil(photoPassConfig, kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LinkHubTabsAnalyticsUtil m478get() {
        return newInstance((PhotoPassConfig) this.photoPassConfigProvider.get(), (k) this.analyticsHelperProvider.get());
    }
}
