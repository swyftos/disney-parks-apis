package com.disney.wdpro.opp.dine.mvvm.balance.domain.use_case;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class BuildListDinePlanBalanceUseCaseImpl_Factory implements e<BuildListDinePlanBalanceUseCaseImpl> {
    private final j<OppSession> oppSessionProvider;
    private final j<MobileOrderCopyProvider> remoteCopyProvider;
    private final j<x> timeProvider;

    private BuildListDinePlanBalanceUseCaseImpl_Factory(j<OppSession> jVar, j<x> jVar2, j<MobileOrderCopyProvider> jVar3) {
        this.oppSessionProvider = jVar;
        this.timeProvider = jVar2;
        this.remoteCopyProvider = jVar3;
    }

    public static BuildListDinePlanBalanceUseCaseImpl_Factory create(j<OppSession> jVar, j<x> jVar2, j<MobileOrderCopyProvider> jVar3) {
        return new BuildListDinePlanBalanceUseCaseImpl_Factory(jVar, jVar2, jVar3);
    }

    public static BuildListDinePlanBalanceUseCaseImpl newInstance(OppSession oppSession, x xVar, MobileOrderCopyProvider mobileOrderCopyProvider) {
        return new BuildListDinePlanBalanceUseCaseImpl(oppSession, xVar, mobileOrderCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BuildListDinePlanBalanceUseCaseImpl m29get() {
        return newInstance((OppSession) this.oppSessionProvider.get(), (x) this.timeProvider.get(), (MobileOrderCopyProvider) this.remoteCopyProvider.get());
    }
}
