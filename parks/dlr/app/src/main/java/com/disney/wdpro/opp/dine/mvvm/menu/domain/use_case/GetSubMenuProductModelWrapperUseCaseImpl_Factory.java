package com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case;

import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class GetSubMenuProductModelWrapperUseCaseImpl_Factory implements e<GetSubMenuProductModelWrapperUseCaseImpl> {
    private final j<MobileOrderCopyProvider> copyProvider;
    private final j<OppSession> oppSessionProvider;

    private GetSubMenuProductModelWrapperUseCaseImpl_Factory(j<OppSession> jVar, j<MobileOrderCopyProvider> jVar2) {
        this.oppSessionProvider = jVar;
        this.copyProvider = jVar2;
    }

    public static GetSubMenuProductModelWrapperUseCaseImpl_Factory create(j<OppSession> jVar, j<MobileOrderCopyProvider> jVar2) {
        return new GetSubMenuProductModelWrapperUseCaseImpl_Factory(jVar, jVar2);
    }

    public static GetSubMenuProductModelWrapperUseCaseImpl newInstance(OppSession oppSession, MobileOrderCopyProvider mobileOrderCopyProvider) {
        return new GetSubMenuProductModelWrapperUseCaseImpl(oppSession, mobileOrderCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetSubMenuProductModelWrapperUseCaseImpl m222get() {
        return newInstance((OppSession) this.oppSessionProvider.get(), (MobileOrderCopyProvider) this.copyProvider.get());
    }
}
