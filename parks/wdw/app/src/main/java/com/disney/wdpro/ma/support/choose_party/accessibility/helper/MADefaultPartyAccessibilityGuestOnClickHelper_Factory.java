package com.disney.wdpro.ma.support.choose_party.accessibility.helper;

import com.disney.wdpro.analytics.o;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes16.dex */
public final class MADefaultPartyAccessibilityGuestOnClickHelper_Factory implements e<MADefaultPartyAccessibilityGuestOnClickHelper> {
    private final j<o> crashHelperProvider;

    private MADefaultPartyAccessibilityGuestOnClickHelper_Factory(j<o> jVar) {
        this.crashHelperProvider = jVar;
    }

    public static MADefaultPartyAccessibilityGuestOnClickHelper_Factory create(j<o> jVar) {
        return new MADefaultPartyAccessibilityGuestOnClickHelper_Factory(jVar);
    }

    public static MADefaultPartyAccessibilityGuestOnClickHelper newInstance(o oVar) {
        return new MADefaultPartyAccessibilityGuestOnClickHelper(oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADefaultPartyAccessibilityGuestOnClickHelper m0get() {
        return newInstance((o) this.crashHelperProvider.get());
    }
}
