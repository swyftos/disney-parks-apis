package com.disney.wdpro.eservices_ui.olci.component;

import androidx.lifecycle.r1;
import com.disney.wdpro.commons.monitor.v;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortCheckInModule_ProvidePetPolicyViewModelFactory implements e<r1> {
    private final ResortCheckInModule module;
    private final j<v> reachabilityMonitorProvider;

    private ResortCheckInModule_ProvidePetPolicyViewModelFactory(ResortCheckInModule resortCheckInModule, j<v> jVar) {
        this.module = resortCheckInModule;
        this.reachabilityMonitorProvider = jVar;
    }

    public static ResortCheckInModule_ProvidePetPolicyViewModelFactory create(ResortCheckInModule resortCheckInModule, j<v> jVar) {
        return new ResortCheckInModule_ProvidePetPolicyViewModelFactory(resortCheckInModule, jVar);
    }

    public static r1 providePetPolicyViewModel(ResortCheckInModule resortCheckInModule, v vVar) {
        return (r1) i.e(resortCheckInModule.providePetPolicyViewModel(vVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m120get() {
        return providePetPolicyViewModel(this.module, (v) this.reachabilityMonitorProvider.get());
    }
}
