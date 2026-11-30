package com.disney.wdpro.service.business;

import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class AgeBandManagerImpl_Factory implements tk0.e<AgeBandManagerImpl> {
    private final j<com.disney.wdpro.commons.policy.a> ageBandPolicyProvider;

    private AgeBandManagerImpl_Factory(j<com.disney.wdpro.commons.policy.a> jVar) {
        this.ageBandPolicyProvider = jVar;
    }

    public static AgeBandManagerImpl_Factory create(j<com.disney.wdpro.commons.policy.a> jVar) {
        return new AgeBandManagerImpl_Factory(jVar);
    }

    public static AgeBandManagerImpl newInstance(com.disney.wdpro.commons.policy.a aVar) {
        return new AgeBandManagerImpl(aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AgeBandManagerImpl m48get() {
        return newInstance((com.disney.wdpro.commons.policy.a) this.ageBandPolicyProvider.get());
    }
}
