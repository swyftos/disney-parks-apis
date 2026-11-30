package com.disney.wdpro.family_and_friends_ui.analytics;

import com.disney.wdpro.analytics.k;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes4.dex */
public final class FriendLandingAnalyticsHelper_Factory implements e<FriendLandingAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;

    private FriendLandingAnalyticsHelper_Factory(j<k> jVar) {
        this.analyticsHelperProvider = jVar;
    }

    public static FriendLandingAnalyticsHelper_Factory create(j<k> jVar) {
        return new FriendLandingAnalyticsHelper_Factory(jVar);
    }

    public static FriendLandingAnalyticsHelper newInstance(k kVar) {
        return new FriendLandingAnalyticsHelper(kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FriendLandingAnalyticsHelper m11get() {
        return newInstance((k) this.analyticsHelperProvider.get());
    }
}
