package com.disney.wdpro.opp.dine.mvvm.home.reporting.utils;

import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderHomeAnalyticsUtilsImpl_Factory implements e<MobileOrderHomeAnalyticsUtilsImpl> {
    private final j<MobileOrderFiltersRepository> filtersRepositoryProvider;
    private final j<OppTimeFormatter> oppTimeFormatterProvider;

    private MobileOrderHomeAnalyticsUtilsImpl_Factory(j<MobileOrderFiltersRepository> jVar, j<OppTimeFormatter> jVar2) {
        this.filtersRepositoryProvider = jVar;
        this.oppTimeFormatterProvider = jVar2;
    }

    public static MobileOrderHomeAnalyticsUtilsImpl_Factory create(j<MobileOrderFiltersRepository> jVar, j<OppTimeFormatter> jVar2) {
        return new MobileOrderHomeAnalyticsUtilsImpl_Factory(jVar, jVar2);
    }

    public static MobileOrderHomeAnalyticsUtilsImpl newInstance(MobileOrderFiltersRepository mobileOrderFiltersRepository, OppTimeFormatter oppTimeFormatter) {
        return new MobileOrderHomeAnalyticsUtilsImpl(mobileOrderFiltersRepository, oppTimeFormatter);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderHomeAnalyticsUtilsImpl m193get() {
        return newInstance((MobileOrderFiltersRepository) this.filtersRepositoryProvider.get(), (OppTimeFormatter) this.oppTimeFormatterProvider.get());
    }
}
