package com.disney.wdpro.opp.dine.common;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository;
import com.disney.wdpro.opp.dine.restaurant.utils.AnalyticsResourceWrapper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public final class OppAnalyticsHelper_Factory implements e<OppAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<o> crashHelperProvider;
    private final j<MobileOrderFiltersRepository> filtersRepositoryProvider;
    private final j<OppTimeFormatter> oppTimeFormatterProvider;
    private final j<AnalyticsResourceWrapper> resourceWrapperProvider;

    private OppAnalyticsHelper_Factory(j<k> jVar, j<OppTimeFormatter> jVar2, j<o> jVar3, j<AnalyticsResourceWrapper> jVar4, j<MobileOrderFiltersRepository> jVar5) {
        this.analyticsHelperProvider = jVar;
        this.oppTimeFormatterProvider = jVar2;
        this.crashHelperProvider = jVar3;
        this.resourceWrapperProvider = jVar4;
        this.filtersRepositoryProvider = jVar5;
    }

    public static OppAnalyticsHelper_Factory create(j<k> jVar, j<OppTimeFormatter> jVar2, j<o> jVar3, j<AnalyticsResourceWrapper> jVar4, j<MobileOrderFiltersRepository> jVar5) {
        return new OppAnalyticsHelper_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static OppAnalyticsHelper newInstance(k kVar, OppTimeFormatter oppTimeFormatter, o oVar, AnalyticsResourceWrapper analyticsResourceWrapper, MobileOrderFiltersRepository mobileOrderFiltersRepository) {
        return new OppAnalyticsHelper(kVar, oppTimeFormatter, oVar, analyticsResourceWrapper, mobileOrderFiltersRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OppAnalyticsHelper m42get() {
        return newInstance((k) this.analyticsHelperProvider.get(), (OppTimeFormatter) this.oppTimeFormatterProvider.get(), (o) this.crashHelperProvider.get(), (AnalyticsResourceWrapper) this.resourceWrapperProvider.get(), (MobileOrderFiltersRepository) this.filtersRepositoryProvider.get());
    }
}
