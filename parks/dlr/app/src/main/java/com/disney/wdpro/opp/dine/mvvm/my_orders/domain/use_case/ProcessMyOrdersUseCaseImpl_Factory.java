package com.disney.wdpro.opp.dine.mvvm.my_orders.domain.use_case;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class ProcessMyOrdersUseCaseImpl_Factory implements e<ProcessMyOrdersUseCaseImpl> {
    private final j<MobileOrderCopyProvider> copyProvider;
    private final j<OppTimeFormatter> oppTimeFormatterProvider;
    private final j<x> timeProvider;

    private ProcessMyOrdersUseCaseImpl_Factory(j<OppTimeFormatter> jVar, j<x> jVar2, j<MobileOrderCopyProvider> jVar3) {
        this.oppTimeFormatterProvider = jVar;
        this.timeProvider = jVar2;
        this.copyProvider = jVar3;
    }

    public static ProcessMyOrdersUseCaseImpl_Factory create(j<OppTimeFormatter> jVar, j<x> jVar2, j<MobileOrderCopyProvider> jVar3) {
        return new ProcessMyOrdersUseCaseImpl_Factory(jVar, jVar2, jVar3);
    }

    public static ProcessMyOrdersUseCaseImpl newInstance(OppTimeFormatter oppTimeFormatter, x xVar, MobileOrderCopyProvider mobileOrderCopyProvider) {
        return new ProcessMyOrdersUseCaseImpl(oppTimeFormatter, xVar, mobileOrderCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProcessMyOrdersUseCaseImpl m242get() {
        return newInstance((OppTimeFormatter) this.oppTimeFormatterProvider.get(), (x) this.timeProvider.get(), (MobileOrderCopyProvider) this.copyProvider.get());
    }
}
