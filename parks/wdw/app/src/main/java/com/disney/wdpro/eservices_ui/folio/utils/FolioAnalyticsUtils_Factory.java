package com.disney.wdpro.eservices_ui.folio.utils;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class FolioAnalyticsUtils_Factory implements e<FolioAnalyticsUtils> {
    private final j<k> analyticsHelperProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<x> timeProvider;

    private FolioAnalyticsUtils_Factory(j<k> jVar, j<DateTimeUtils> jVar2, j<x> jVar3) {
        this.analyticsHelperProvider = jVar;
        this.dateTimeUtilsProvider = jVar2;
        this.timeProvider = jVar3;
    }

    public static FolioAnalyticsUtils_Factory create(j<k> jVar, j<DateTimeUtils> jVar2, j<x> jVar3) {
        return new FolioAnalyticsUtils_Factory(jVar, jVar2, jVar3);
    }

    public static FolioAnalyticsUtils newInstance(k kVar, DateTimeUtils dateTimeUtils, x xVar) {
        return new FolioAnalyticsUtils(kVar, dateTimeUtils, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FolioAnalyticsUtils m51get() {
        return newInstance((k) this.analyticsHelperProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get(), (x) this.timeProvider.get());
    }
}
