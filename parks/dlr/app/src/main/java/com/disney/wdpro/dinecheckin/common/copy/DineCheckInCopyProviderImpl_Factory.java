package com.disney.wdpro.dinecheckin.common.copy;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInCopyProviderImpl_Factory implements tk0.e<DineCheckInCopyProviderImpl> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<DineCheckInCopyRepository> repositoryProvider;
    private final tk0.j<com.disney.wdpro.commons.x> timeProvider;

    private DineCheckInCopyProviderImpl_Factory(tk0.j<DineCheckInCopyRepository> jVar, tk0.j<Context> jVar2, tk0.j<com.disney.wdpro.commons.x> jVar3) {
        this.repositoryProvider = jVar;
        this.contextProvider = jVar2;
        this.timeProvider = jVar3;
    }

    public static DineCheckInCopyProviderImpl_Factory create(tk0.j<DineCheckInCopyRepository> jVar, tk0.j<Context> jVar2, tk0.j<com.disney.wdpro.commons.x> jVar3) {
        return new DineCheckInCopyProviderImpl_Factory(jVar, jVar2, jVar3);
    }

    public static DineCheckInCopyProviderImpl newInstance(DineCheckInCopyRepository dineCheckInCopyRepository, Context context, com.disney.wdpro.commons.x xVar) {
        return new DineCheckInCopyProviderImpl(dineCheckInCopyRepository, context, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineCheckInCopyProviderImpl m24get() {
        return newInstance((DineCheckInCopyRepository) this.repositoryProvider.get(), (Context) this.contextProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get());
    }
}
