package com.disney.wdpro.eservices_ui.dine_plans.history.adapters;

import com.disney.wdpro.eservices_ui.dine_plans.history.factory.DinePlansHistoryFactory;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class DinePlansHistoryAdapterPresenter_Factory implements e<DinePlansHistoryAdapterPresenter> {
    private final j<DinePlansHistoryFactory> factoryProvider;

    private DinePlansHistoryAdapterPresenter_Factory(j<DinePlansHistoryFactory> jVar) {
        this.factoryProvider = jVar;
    }

    public static DinePlansHistoryAdapterPresenter_Factory create(j<DinePlansHistoryFactory> jVar) {
        return new DinePlansHistoryAdapterPresenter_Factory(jVar);
    }

    public static DinePlansHistoryAdapterPresenter newInstance(DinePlansHistoryFactory dinePlansHistoryFactory) {
        return new DinePlansHistoryAdapterPresenter(dinePlansHistoryFactory);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DinePlansHistoryAdapterPresenter m16get() {
        return newInstance((DinePlansHistoryFactory) this.factoryProvider.get());
    }
}
