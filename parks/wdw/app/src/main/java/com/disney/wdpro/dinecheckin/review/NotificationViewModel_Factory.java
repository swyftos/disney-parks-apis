package com.disney.wdpro.dinecheckin.review;

import com.disney.wdpro.dinecheckin.analytics.MixedAnalyticsHelper;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes36.dex */
public final class NotificationViewModel_Factory implements e<NotificationViewModel> {
    private final j<CheckInSession> checkInSessionProvider;
    private final j<DineCheckInCopyProvider> copyProvider;
    private final j<MixedAnalyticsHelper> mixedAnalyticsHelperProvider;

    private NotificationViewModel_Factory(j<CheckInSession> jVar, j<DineCheckInCopyProvider> jVar2, j<MixedAnalyticsHelper> jVar3) {
        this.checkInSessionProvider = jVar;
        this.copyProvider = jVar2;
        this.mixedAnalyticsHelperProvider = jVar3;
    }

    public static NotificationViewModel_Factory create(j<CheckInSession> jVar, j<DineCheckInCopyProvider> jVar2, j<MixedAnalyticsHelper> jVar3) {
        return new NotificationViewModel_Factory(jVar, jVar2, jVar3);
    }

    public static NotificationViewModel newInstance(CheckInSession checkInSession, DineCheckInCopyProvider dineCheckInCopyProvider, MixedAnalyticsHelper mixedAnalyticsHelper) {
        return new NotificationViewModel(checkInSession, dineCheckInCopyProvider, mixedAnalyticsHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NotificationViewModel m163get() {
        return newInstance((CheckInSession) this.checkInSessionProvider.get(), (DineCheckInCopyProvider) this.copyProvider.get(), (MixedAnalyticsHelper) this.mixedAnalyticsHelperProvider.get());
    }
}
