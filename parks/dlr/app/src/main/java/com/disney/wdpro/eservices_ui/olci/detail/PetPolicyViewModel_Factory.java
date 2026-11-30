package com.disney.wdpro.eservices_ui.olci.detail;

import com.disney.wdpro.commons.monitor.v;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class PetPolicyViewModel_Factory implements tk0.e<PetPolicyViewModel> {
    private final j<v> reachabilityMonitorProvider;

    private PetPolicyViewModel_Factory(j<v> jVar) {
        this.reachabilityMonitorProvider = jVar;
    }

    public static PetPolicyViewModel_Factory create(j<v> jVar) {
        return new PetPolicyViewModel_Factory(jVar);
    }

    public static PetPolicyViewModel newInstance(v vVar) {
        return new PetPolicyViewModel(vVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PetPolicyViewModel m236get() {
        return newInstance((v) this.reachabilityMonitorProvider.get());
    }
}
