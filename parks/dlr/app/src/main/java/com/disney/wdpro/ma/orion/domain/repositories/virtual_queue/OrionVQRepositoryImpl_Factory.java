package com.disney.wdpro.ma.orion.domain.repositories.virtual_queue;

import com.disney.wdpro.analytics.o;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionVQRepositoryImpl_Factory implements e<OrionVQRepositoryImpl> {
    private final j<o> crashHelperProvider;

    private OrionVQRepositoryImpl_Factory(j<o> jVar) {
        this.crashHelperProvider = jVar;
    }

    public static OrionVQRepositoryImpl_Factory create(j<o> jVar) {
        return new OrionVQRepositoryImpl_Factory(jVar);
    }

    public static OrionVQRepositoryImpl newInstance(o oVar) {
        return new OrionVQRepositoryImpl(oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionVQRepositoryImpl m112get() {
        return newInstance((o) this.crashHelperProvider.get());
    }
}
