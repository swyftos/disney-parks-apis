package com.disney.wdpro.eservices_ui.resort.ui.ctas.provider;

import android.content.Context;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.commons.utils.ResortConfigurationChecker;
import com.disney.wdpro.eservices_ui.resort.utils.NextBusNewRelicUtils;
import com.disney.wdpro.facilityui.manager.k;
import com.disney.wdpro.facilityui.util.c0;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class NextBusCTAProvider_Factory implements e<NextBusCTAProvider> {
    private final j<Context> contextProvider;
    private final j<DateTimeUtils> dateUtilsProvider;
    private final j<k> facetCategoryConfigProvider;
    private final j<c0> nextBusAnalyticsProvider;
    private final j<NextBusNewRelicUtils> nextBusNewRelicUtilsProvider;
    private final j<ResortConfigurationChecker> resortConfigurationCheckerProvider;

    private NextBusCTAProvider_Factory(j<Context> jVar, j<c0> jVar2, j<DateTimeUtils> jVar3, j<ResortConfigurationChecker> jVar4, j<k> jVar5, j<NextBusNewRelicUtils> jVar6) {
        this.contextProvider = jVar;
        this.nextBusAnalyticsProvider = jVar2;
        this.dateUtilsProvider = jVar3;
        this.resortConfigurationCheckerProvider = jVar4;
        this.facetCategoryConfigProvider = jVar5;
        this.nextBusNewRelicUtilsProvider = jVar6;
    }

    public static NextBusCTAProvider_Factory create(j<Context> jVar, j<c0> jVar2, j<DateTimeUtils> jVar3, j<ResortConfigurationChecker> jVar4, j<k> jVar5, j<NextBusNewRelicUtils> jVar6) {
        return new NextBusCTAProvider_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static NextBusCTAProvider newInstance(Context context, c0 c0Var, DateTimeUtils dateTimeUtils, ResortConfigurationChecker resortConfigurationChecker, k kVar, NextBusNewRelicUtils nextBusNewRelicUtils) {
        return new NextBusCTAProvider(context, c0Var, dateTimeUtils, resortConfigurationChecker, kVar, nextBusNewRelicUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NextBusCTAProvider m394get() {
        return newInstance((Context) this.contextProvider.get(), (c0) this.nextBusAnalyticsProvider.get(), (DateTimeUtils) this.dateUtilsProvider.get(), (ResortConfigurationChecker) this.resortConfigurationCheckerProvider.get(), (k) this.facetCategoryConfigProvider.get(), (NextBusNewRelicUtils) this.nextBusNewRelicUtilsProvider.get());
    }
}
