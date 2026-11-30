package com.disney.wdpro.dinecheckin.precheckin.common;

import com.disney.wdpro.dinecheckin.analytics.CheckInAnalyticsHelper;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes36.dex */
public final class DinePreCheckInActivityViewModel_Factory implements e<DinePreCheckInActivityViewModel> {
    private final j<CheckInAnalyticsHelper> checkInAnalyticsHelperProvider;

    private DinePreCheckInActivityViewModel_Factory(j<CheckInAnalyticsHelper> jVar) {
        this.checkInAnalyticsHelperProvider = jVar;
    }

    public static DinePreCheckInActivityViewModel_Factory create(j<CheckInAnalyticsHelper> jVar) {
        return new DinePreCheckInActivityViewModel_Factory(jVar);
    }

    public static DinePreCheckInActivityViewModel newInstance(CheckInAnalyticsHelper checkInAnalyticsHelper) {
        return new DinePreCheckInActivityViewModel(checkInAnalyticsHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DinePreCheckInActivityViewModel m152get() {
        return newInstance((CheckInAnalyticsHelper) this.checkInAnalyticsHelperProvider.get());
    }
}
