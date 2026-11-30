package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.analytics;

import com.disney.wdpro.analytics.k;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsChangePartyCTAsAnalyticsHelper_Factory implements e<OrionFlexModsChangePartyCTAsAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;

    private OrionFlexModsChangePartyCTAsAnalyticsHelper_Factory(j<k> jVar) {
        this.analyticsHelperProvider = jVar;
    }

    public static OrionFlexModsChangePartyCTAsAnalyticsHelper_Factory create(j<k> jVar) {
        return new OrionFlexModsChangePartyCTAsAnalyticsHelper_Factory(jVar);
    }

    public static OrionFlexModsChangePartyCTAsAnalyticsHelper newInstance(k kVar) {
        return new OrionFlexModsChangePartyCTAsAnalyticsHelper(kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexModsChangePartyCTAsAnalyticsHelper m334get() {
        return newInstance((k) this.analyticsHelperProvider.get());
    }
}
