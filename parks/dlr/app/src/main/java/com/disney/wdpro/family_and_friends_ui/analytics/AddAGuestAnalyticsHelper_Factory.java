package com.disney.wdpro.family_and_friends_ui.analytics;

import com.disney.wdpro.analytics.k;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class AddAGuestAnalyticsHelper_Factory implements e<AddAGuestAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;

    private AddAGuestAnalyticsHelper_Factory(j<k> jVar) {
        this.analyticsHelperProvider = jVar;
    }

    public static AddAGuestAnalyticsHelper_Factory create(j<k> jVar) {
        return new AddAGuestAnalyticsHelper_Factory(jVar);
    }

    public static AddAGuestAnalyticsHelper newInstance(k kVar) {
        return new AddAGuestAnalyticsHelper(kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AddAGuestAnalyticsHelper m11get() {
        return newInstance((k) this.analyticsHelperProvider.get());
    }
}
