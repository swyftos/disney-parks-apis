package com.disney.wdpro.mmdp.allset;

import com.disney.wdpro.mmdp.allset.adapter.MmdpAllSetViewTypeFactory;
import com.disney.wdpro.mmdp.allset.analytics.MmdpAllSetAnalyticsHelper;
import com.disney.wdpro.mmdp.common.navigation.ScreenNavigationHelper;
import com.disney.wdpro.mmdp.data.cache.MmdpEnrollmentFlowCompletionCache;
import com.disney.wdpro.mmdp.data.repositories.content.allset.MmdpAllSetContentRepository;
import com.disney.wdpro.mmdp.data.repositories.themes.MmdpThemesCache;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpAllSetViewModel_Factory implements e<MmdpAllSetViewModel> {
    private final j<MmdpAllSetAnalyticsHelper> allSetAnalyticsHelperProvider;
    private final j<MmdpAllSetContentRepository> allSetRepositoryProvider;
    private final j<MmdpAllSetViewTypeFactory> allSetViewTypeFactoryProvider;
    private final j<MmdpEnrollmentFlowCompletionCache> flowCompletionCacheProvider;
    private final j<ScreenNavigationHelper> screenNavigationHelperProvider;
    private final j<MmdpThemesCache> themesCacheProvider;

    private MmdpAllSetViewModel_Factory(j<MmdpAllSetContentRepository> jVar, j<MmdpAllSetViewTypeFactory> jVar2, j<MmdpThemesCache> jVar3, j<MmdpEnrollmentFlowCompletionCache> jVar4, j<MmdpAllSetAnalyticsHelper> jVar5, j<ScreenNavigationHelper> jVar6) {
        this.allSetRepositoryProvider = jVar;
        this.allSetViewTypeFactoryProvider = jVar2;
        this.themesCacheProvider = jVar3;
        this.flowCompletionCacheProvider = jVar4;
        this.allSetAnalyticsHelperProvider = jVar5;
        this.screenNavigationHelperProvider = jVar6;
    }

    public static MmdpAllSetViewModel_Factory create(j<MmdpAllSetContentRepository> jVar, j<MmdpAllSetViewTypeFactory> jVar2, j<MmdpThemesCache> jVar3, j<MmdpEnrollmentFlowCompletionCache> jVar4, j<MmdpAllSetAnalyticsHelper> jVar5, j<ScreenNavigationHelper> jVar6) {
        return new MmdpAllSetViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static MmdpAllSetViewModel newInstance(MmdpAllSetContentRepository mmdpAllSetContentRepository, MmdpAllSetViewTypeFactory mmdpAllSetViewTypeFactory, MmdpThemesCache mmdpThemesCache, MmdpEnrollmentFlowCompletionCache mmdpEnrollmentFlowCompletionCache, MmdpAllSetAnalyticsHelper mmdpAllSetAnalyticsHelper, ScreenNavigationHelper screenNavigationHelper) {
        return new MmdpAllSetViewModel(mmdpAllSetContentRepository, mmdpAllSetViewTypeFactory, mmdpThemesCache, mmdpEnrollmentFlowCompletionCache, mmdpAllSetAnalyticsHelper, screenNavigationHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpAllSetViewModel m0get() {
        return newInstance((MmdpAllSetContentRepository) this.allSetRepositoryProvider.get(), (MmdpAllSetViewTypeFactory) this.allSetViewTypeFactoryProvider.get(), (MmdpThemesCache) this.themesCacheProvider.get(), (MmdpEnrollmentFlowCompletionCache) this.flowCompletionCacheProvider.get(), (MmdpAllSetAnalyticsHelper) this.allSetAnalyticsHelperProvider.get(), (ScreenNavigationHelper) this.screenNavigationHelperProvider.get());
    }
}
