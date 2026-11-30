package com.disney.wdpro.ma.das.ui.cancel.party_cancel.accessibility;

import com.disney.wdpro.ma.das.ui.cancel.party_cancel.manager.DasCancelPartyManager;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class DasCancelPartyAccessibilityFocusHelper_Factory implements e<DasCancelPartyAccessibilityFocusHelper> {
    private final j<DasCancelPartyManager> partyManagerProvider;

    private DasCancelPartyAccessibilityFocusHelper_Factory(j<DasCancelPartyManager> jVar) {
        this.partyManagerProvider = jVar;
    }

    public static DasCancelPartyAccessibilityFocusHelper_Factory create(j<DasCancelPartyManager> jVar) {
        return new DasCancelPartyAccessibilityFocusHelper_Factory(jVar);
    }

    public static DasCancelPartyAccessibilityFocusHelper newInstance(DasCancelPartyManager dasCancelPartyManager) {
        return new DasCancelPartyAccessibilityFocusHelper(dasCancelPartyManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasCancelPartyAccessibilityFocusHelper m92get() {
        return newInstance((DasCancelPartyManager) this.partyManagerProvider.get());
    }
}
