package com.disney.wdpro.mmdp.learnmore;

import com.disney.wdpro.mmdp.common.navigation.ScreenNavigationHelper;
import com.disney.wdpro.mmdp.data.repositories.content.learnmore.MmdpLearnMoreContentRepository;
import com.disney.wdpro.mmdp.learnmore.adapter.MmdpLearnMoreViewTypeFactory;
import com.disney.wdpro.mmdp.learnmore.analytics.MmdpLearnMoreAnalyticsHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpLearnMoreViewModel_Factory implements e<MmdpLearnMoreViewModel> {
    private final j<MmdpLearnMoreAnalyticsHelper> learnMoreAnalyticsHelperProvider;
    private final j<MmdpLearnMoreContentRepository> learnMoreContentRepositoryProvider;
    private final j<MmdpLearnMoreViewTypeFactory> learnMoreViewTypeFactoryProvider;
    private final j<ScreenNavigationHelper> navigationHelperProvider;

    private MmdpLearnMoreViewModel_Factory(j<MmdpLearnMoreContentRepository> jVar, j<MmdpLearnMoreAnalyticsHelper> jVar2, j<MmdpLearnMoreViewTypeFactory> jVar3, j<ScreenNavigationHelper> jVar4) {
        this.learnMoreContentRepositoryProvider = jVar;
        this.learnMoreAnalyticsHelperProvider = jVar2;
        this.learnMoreViewTypeFactoryProvider = jVar3;
        this.navigationHelperProvider = jVar4;
    }

    public static MmdpLearnMoreViewModel_Factory create(j<MmdpLearnMoreContentRepository> jVar, j<MmdpLearnMoreAnalyticsHelper> jVar2, j<MmdpLearnMoreViewTypeFactory> jVar3, j<ScreenNavigationHelper> jVar4) {
        return new MmdpLearnMoreViewModel_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static MmdpLearnMoreViewModel newInstance(MmdpLearnMoreContentRepository mmdpLearnMoreContentRepository, MmdpLearnMoreAnalyticsHelper mmdpLearnMoreAnalyticsHelper, MmdpLearnMoreViewTypeFactory mmdpLearnMoreViewTypeFactory, ScreenNavigationHelper screenNavigationHelper) {
        return new MmdpLearnMoreViewModel(mmdpLearnMoreContentRepository, mmdpLearnMoreAnalyticsHelper, mmdpLearnMoreViewTypeFactory, screenNavigationHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpLearnMoreViewModel m205get() {
        return newInstance((MmdpLearnMoreContentRepository) this.learnMoreContentRepositoryProvider.get(), (MmdpLearnMoreAnalyticsHelper) this.learnMoreAnalyticsHelperProvider.get(), (MmdpLearnMoreViewTypeFactory) this.learnMoreViewTypeFactoryProvider.get(), (ScreenNavigationHelper) this.navigationHelperProvider.get());
    }
}
