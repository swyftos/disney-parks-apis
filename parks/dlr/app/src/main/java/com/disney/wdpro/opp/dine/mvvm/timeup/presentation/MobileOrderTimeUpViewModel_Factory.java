package com.disney.wdpro.opp.dine.mvvm.timeup.presentation;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.restaurant.list.activity.ArrivalWindowErrorStateSession;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderTimeUpViewModel_Factory implements e<MobileOrderTimeUpViewModel> {
    private final j<ArrivalWindowErrorStateSession> arrivalWindowErrorStateSessionProvider;
    private final j<MobileOrderCopyProvider> copyProvider;
    private final j<OppAnalyticsHelper> oppAnalyticsHelperProvider;

    private MobileOrderTimeUpViewModel_Factory(j<OppAnalyticsHelper> jVar, j<MobileOrderCopyProvider> jVar2, j<ArrivalWindowErrorStateSession> jVar3) {
        this.oppAnalyticsHelperProvider = jVar;
        this.copyProvider = jVar2;
        this.arrivalWindowErrorStateSessionProvider = jVar3;
    }

    public static MobileOrderTimeUpViewModel_Factory create(j<OppAnalyticsHelper> jVar, j<MobileOrderCopyProvider> jVar2, j<ArrivalWindowErrorStateSession> jVar3) {
        return new MobileOrderTimeUpViewModel_Factory(jVar, jVar2, jVar3);
    }

    public static MobileOrderTimeUpViewModel newInstance(OppAnalyticsHelper oppAnalyticsHelper, MobileOrderCopyProvider mobileOrderCopyProvider, ArrivalWindowErrorStateSession arrivalWindowErrorStateSession) {
        return new MobileOrderTimeUpViewModel(oppAnalyticsHelper, mobileOrderCopyProvider, arrivalWindowErrorStateSession);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderTimeUpViewModel m323get() {
        return newInstance((OppAnalyticsHelper) this.oppAnalyticsHelperProvider.get(), (MobileOrderCopyProvider) this.copyProvider.get(), (ArrivalWindowErrorStateSession) this.arrivalWindowErrorStateSessionProvider.get());
    }
}
