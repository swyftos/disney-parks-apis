package com.disney.cruise.disneycruise.analytics;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class ContactCrewMemberAnalytics_Factory implements Factory<ContactCrewMemberAnalytics> {
    private final Provider<DclOnBoardAnalyticsHelper> helperProvider;

    private ContactCrewMemberAnalytics_Factory(Provider<DclOnBoardAnalyticsHelper> helperProvider) {
        this.helperProvider = helperProvider;
    }

    @Override // javax.inject.Provider
    public ContactCrewMemberAnalytics get() {
        return newInstance(this.helperProvider.get());
    }

    public static ContactCrewMemberAnalytics_Factory create(Provider<DclOnBoardAnalyticsHelper> helperProvider) {
        return new ContactCrewMemberAnalytics_Factory(helperProvider);
    }

    public static ContactCrewMemberAnalytics newInstance(DclOnBoardAnalyticsHelper helper) {
        return new ContactCrewMemberAnalytics(helper);
    }
}
