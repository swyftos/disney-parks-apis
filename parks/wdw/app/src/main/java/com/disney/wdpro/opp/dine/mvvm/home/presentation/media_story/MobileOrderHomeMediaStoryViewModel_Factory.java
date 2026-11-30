package com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.MobileOrderHomeUseCases;
import com.disney.wdpro.opp.dine.mvvm.home.reporting.mediastory.MobileOrderHomeMediaStoryAnalyticsManager;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class MobileOrderHomeMediaStoryViewModel_Factory implements jm0.e<MobileOrderHomeMediaStoryViewModel> {
    private final j<MobileOrderHomeMediaStoryAnalyticsManager> analyticsManagerProvider;
    private final j<MobileOrderHomeUseCases> useCasesProvider;

    private MobileOrderHomeMediaStoryViewModel_Factory(j<MobileOrderHomeMediaStoryAnalyticsManager> jVar, j<MobileOrderHomeUseCases> jVar2) {
        this.analyticsManagerProvider = jVar;
        this.useCasesProvider = jVar2;
    }

    public static MobileOrderHomeMediaStoryViewModel_Factory create(j<MobileOrderHomeMediaStoryAnalyticsManager> jVar, j<MobileOrderHomeUseCases> jVar2) {
        return new MobileOrderHomeMediaStoryViewModel_Factory(jVar, jVar2);
    }

    public static MobileOrderHomeMediaStoryViewModel newInstance(MobileOrderHomeMediaStoryAnalyticsManager mobileOrderHomeMediaStoryAnalyticsManager, MobileOrderHomeUseCases mobileOrderHomeUseCases) {
        return new MobileOrderHomeMediaStoryViewModel(mobileOrderHomeMediaStoryAnalyticsManager, mobileOrderHomeUseCases);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderHomeMediaStoryViewModel m184get() {
        return newInstance((MobileOrderHomeMediaStoryAnalyticsManager) this.analyticsManagerProvider.get(), (MobileOrderHomeUseCases) this.useCasesProvider.get());
    }
}
