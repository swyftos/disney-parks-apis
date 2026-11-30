package com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.di;

import com.disney.wdpro.opp.dine.mvvm.home.reporting.mediastory.MobileOrderHomeMediaStoryAnalyticsManager;
import mp.p;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderMediaStoryFragmentModule_ProvideMediaGalleryAnalyticsManagerFactory implements e<MobileOrderHomeMediaStoryAnalyticsManager> {
    private final j<p> mediaGalleryAnalyticsScreenProvider;
    private final MobileOrderMediaStoryFragmentModule module;

    private MobileOrderMediaStoryFragmentModule_ProvideMediaGalleryAnalyticsManagerFactory(MobileOrderMediaStoryFragmentModule mobileOrderMediaStoryFragmentModule, j<p> jVar) {
        this.module = mobileOrderMediaStoryFragmentModule;
        this.mediaGalleryAnalyticsScreenProvider = jVar;
    }

    public static MobileOrderMediaStoryFragmentModule_ProvideMediaGalleryAnalyticsManagerFactory create(MobileOrderMediaStoryFragmentModule mobileOrderMediaStoryFragmentModule, j<p> jVar) {
        return new MobileOrderMediaStoryFragmentModule_ProvideMediaGalleryAnalyticsManagerFactory(mobileOrderMediaStoryFragmentModule, jVar);
    }

    public static MobileOrderHomeMediaStoryAnalyticsManager provideMediaGalleryAnalyticsManager(MobileOrderMediaStoryFragmentModule mobileOrderMediaStoryFragmentModule, p pVar) {
        return (MobileOrderHomeMediaStoryAnalyticsManager) i.e(mobileOrderMediaStoryFragmentModule.provideMediaGalleryAnalyticsManager(pVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderHomeMediaStoryAnalyticsManager m188get() {
        return provideMediaGalleryAnalyticsManager(this.module, (p) this.mediaGalleryAnalyticsScreenProvider.get());
    }
}
