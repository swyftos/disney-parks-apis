package com.disney.wdpro.opp.dine.mvvm.home.reporting.mediastory;

import mp.p;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderHomeMediaStoryAnalyticsManagerImpl_Factory implements e<MobileOrderHomeMediaStoryAnalyticsManagerImpl> {
    private final j<p> mediaGalleryAnalyticsProvider;

    private MobileOrderHomeMediaStoryAnalyticsManagerImpl_Factory(j<p> jVar) {
        this.mediaGalleryAnalyticsProvider = jVar;
    }

    public static MobileOrderHomeMediaStoryAnalyticsManagerImpl_Factory create(j<p> jVar) {
        return new MobileOrderHomeMediaStoryAnalyticsManagerImpl_Factory(jVar);
    }

    public static MobileOrderHomeMediaStoryAnalyticsManagerImpl newInstance(p pVar) {
        return new MobileOrderHomeMediaStoryAnalyticsManagerImpl(pVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderHomeMediaStoryAnalyticsManagerImpl m192get() {
        return newInstance((p) this.mediaGalleryAnalyticsProvider.get());
    }
}
