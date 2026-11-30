package com.disney.wdpro.eservices_ui.commons.manager.impl;

import com.disney.wdpro.eservices_ui.commons.manager.ReservationRetriever;
import com.disney.wdpro.eservices_ui.commons.utils.CommonNewRelicUtils;
import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortManagerImpl_Factory implements e<ResortManagerImpl> {
    private final j<CommonNewRelicUtils> commonNewRelicUtilsProvider;
    private final j<Executor> executorProvider;
    private final j<ReservationRetriever> reservationRetrieverProvider;

    private ResortManagerImpl_Factory(j<ReservationRetriever> jVar, j<CommonNewRelicUtils> jVar2, j<Executor> jVar3) {
        this.reservationRetrieverProvider = jVar;
        this.commonNewRelicUtilsProvider = jVar2;
        this.executorProvider = jVar3;
    }

    public static ResortManagerImpl_Factory create(j<ReservationRetriever> jVar, j<CommonNewRelicUtils> jVar2, j<Executor> jVar3) {
        return new ResortManagerImpl_Factory(jVar, jVar2, jVar3);
    }

    public static ResortManagerImpl newInstance(ReservationRetriever reservationRetriever, CommonNewRelicUtils commonNewRelicUtils, Executor executor) {
        return new ResortManagerImpl(reservationRetriever, commonNewRelicUtils, executor);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortManagerImpl m39get() {
        return newInstance((ReservationRetriever) this.reservationRetrieverProvider.get(), (CommonNewRelicUtils) this.commonNewRelicUtilsProvider.get(), (Executor) this.executorProvider.get());
    }
}
