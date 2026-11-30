package com.disney.wdpro.sag.tutorial;

import com.disney.wdpro.sag.analytics.ScanAndGoAnalyticsHelper;
import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import com.disney.wdpro.sag.tutorial.domain.TutorialUseCases;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScanAndGoTutorialViewModel_Factory implements tk0.e<ScanAndGoTutorialViewModel> {
    private final j<ScanAndGoAnalyticsHelper> analyticsHelperProvider;
    private final j<ScanAndGoCopyProvider> copyProvider;
    private final j<TutorialUseCases> useCasesProvider;

    private ScanAndGoTutorialViewModel_Factory(j<ScanAndGoCopyProvider> jVar, j<ScanAndGoAnalyticsHelper> jVar2, j<TutorialUseCases> jVar3) {
        this.copyProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.useCasesProvider = jVar3;
    }

    public static ScanAndGoTutorialViewModel_Factory create(j<ScanAndGoCopyProvider> jVar, j<ScanAndGoAnalyticsHelper> jVar2, j<TutorialUseCases> jVar3) {
        return new ScanAndGoTutorialViewModel_Factory(jVar, jVar2, jVar3);
    }

    public static ScanAndGoTutorialViewModel newInstance(ScanAndGoCopyProvider scanAndGoCopyProvider, ScanAndGoAnalyticsHelper scanAndGoAnalyticsHelper, TutorialUseCases tutorialUseCases) {
        return new ScanAndGoTutorialViewModel(scanAndGoCopyProvider, scanAndGoAnalyticsHelper, tutorialUseCases);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScanAndGoTutorialViewModel m326get() {
        return newInstance((ScanAndGoCopyProvider) this.copyProvider.get(), (ScanAndGoAnalyticsHelper) this.analyticsHelperProvider.get(), (TutorialUseCases) this.useCasesProvider.get());
    }
}
