package com.disney.wdpro.ma.orion.ui.party.common.accessibility;

import com.disney.wdpro.analytics.o;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionDefaultPartyAccessibilityNotEligibleGuestHelper_Factory implements e<OrionDefaultPartyAccessibilityNotEligibleGuestHelper> {
    private final j<o> crashHelperProvider;

    private OrionDefaultPartyAccessibilityNotEligibleGuestHelper_Factory(j<o> jVar) {
        this.crashHelperProvider = jVar;
    }

    public static OrionDefaultPartyAccessibilityNotEligibleGuestHelper_Factory create(j<o> jVar) {
        return new OrionDefaultPartyAccessibilityNotEligibleGuestHelper_Factory(jVar);
    }

    public static OrionDefaultPartyAccessibilityNotEligibleGuestHelper newInstance(o oVar) {
        return new OrionDefaultPartyAccessibilityNotEligibleGuestHelper(oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionDefaultPartyAccessibilityNotEligibleGuestHelper m649get() {
        return newInstance((o) this.crashHelperProvider.get());
    }
}
