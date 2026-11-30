package com.disney.wdpro.ma.support.choose_party.accessibility.helper;

import dl0.e;
import dl0.j;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class MADefaultPartyAccessibilityGuestOnClickHelper_Factory implements e<MADefaultPartyAccessibilityGuestOnClickHelper> {
    private final j<n> crashHelperProvider;

    private MADefaultPartyAccessibilityGuestOnClickHelper_Factory(j<n> jVar) {
        this.crashHelperProvider = jVar;
    }

    public static MADefaultPartyAccessibilityGuestOnClickHelper_Factory create(j<n> jVar) {
        return new MADefaultPartyAccessibilityGuestOnClickHelper_Factory(jVar);
    }

    public static MADefaultPartyAccessibilityGuestOnClickHelper newInstance(n nVar) {
        return new MADefaultPartyAccessibilityGuestOnClickHelper(nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADefaultPartyAccessibilityGuestOnClickHelper m9get() {
        return newInstance((n) this.crashHelperProvider.get());
    }
}
