package com.disney.wdpro.sag.price_checker;

import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import com.disney.wdpro.sag.price_checker.analytics.PriceCheckerAnalyticsHelper;
import com.disney.wdpro.sag.price_checker.data.api.PriceCheckerApiClient;
import com.disney.wdpro.service.model.ProfileEnvironment;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class PriceCheckerStartViewModel_Factory implements jm0.e<PriceCheckerStartViewModel> {
    private final j<ScanAndGoCopyProvider> copyProvider;
    private final j<oq.b> dispatcherProvider;
    private final j<PriceCheckerAnalyticsHelper> priceCheckerAnalyticsHelperProvider;
    private final j<PriceCheckerApiClient> priceCheckerApiClientProvider;
    private final j<PriceCheckerSession> priceCheckerSessionProvider;
    private final j<ProfileEnvironment> profileEnvironmentProvider;

    private PriceCheckerStartViewModel_Factory(j<PriceCheckerApiClient> jVar, j<oq.b> jVar2, j<ScanAndGoCopyProvider> jVar3, j<ProfileEnvironment> jVar4, j<PriceCheckerSession> jVar5, j<PriceCheckerAnalyticsHelper> jVar6) {
        this.priceCheckerApiClientProvider = jVar;
        this.dispatcherProvider = jVar2;
        this.copyProvider = jVar3;
        this.profileEnvironmentProvider = jVar4;
        this.priceCheckerSessionProvider = jVar5;
        this.priceCheckerAnalyticsHelperProvider = jVar6;
    }

    public static PriceCheckerStartViewModel_Factory create(j<PriceCheckerApiClient> jVar, j<oq.b> jVar2, j<ScanAndGoCopyProvider> jVar3, j<ProfileEnvironment> jVar4, j<PriceCheckerSession> jVar5, j<PriceCheckerAnalyticsHelper> jVar6) {
        return new PriceCheckerStartViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static PriceCheckerStartViewModel newInstance(PriceCheckerApiClient priceCheckerApiClient, oq.b bVar, ScanAndGoCopyProvider scanAndGoCopyProvider, ProfileEnvironment profileEnvironment, PriceCheckerSession priceCheckerSession, PriceCheckerAnalyticsHelper priceCheckerAnalyticsHelper) {
        return new PriceCheckerStartViewModel(priceCheckerApiClient, bVar, scanAndGoCopyProvider, profileEnvironment, priceCheckerSession, priceCheckerAnalyticsHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PriceCheckerStartViewModel m167get() {
        return newInstance((PriceCheckerApiClient) this.priceCheckerApiClientProvider.get(), (oq.b) this.dispatcherProvider.get(), (ScanAndGoCopyProvider) this.copyProvider.get(), (ProfileEnvironment) this.profileEnvironmentProvider.get(), (PriceCheckerSession) this.priceCheckerSessionProvider.get(), (PriceCheckerAnalyticsHelper) this.priceCheckerAnalyticsHelperProvider.get());
    }
}
