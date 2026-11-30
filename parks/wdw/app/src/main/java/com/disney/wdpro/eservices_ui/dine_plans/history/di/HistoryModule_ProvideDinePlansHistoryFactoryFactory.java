package com.disney.wdpro.eservices_ui.dine_plans.history.di;

import com.disney.wdpro.eservices_ui.dine_plans.history.factory.DinePlansHistoryFactory;
import com.disney.wdpro.eservices_ui.dine_plans.history.factory.DinePlansHistoryModelFactory;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class HistoryModule_ProvideDinePlansHistoryFactoryFactory implements e<DinePlansHistoryFactory> {
    private final j<DinePlansHistoryModelFactory> dinePlansHistoryModelFactoryProvider;
    private final HistoryModule module;

    private HistoryModule_ProvideDinePlansHistoryFactoryFactory(HistoryModule historyModule, j<DinePlansHistoryModelFactory> jVar) {
        this.module = historyModule;
        this.dinePlansHistoryModelFactoryProvider = jVar;
    }

    public static HistoryModule_ProvideDinePlansHistoryFactoryFactory create(HistoryModule historyModule, j<DinePlansHistoryModelFactory> jVar) {
        return new HistoryModule_ProvideDinePlansHistoryFactoryFactory(historyModule, jVar);
    }

    public static DinePlansHistoryFactory provideDinePlansHistoryFactory(HistoryModule historyModule, DinePlansHistoryModelFactory dinePlansHistoryModelFactory) {
        return (DinePlansHistoryFactory) i.e(historyModule.provideDinePlansHistoryFactory(dinePlansHistoryModelFactory));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DinePlansHistoryFactory m22get() {
        return provideDinePlansHistoryFactory(this.module, (DinePlansHistoryModelFactory) this.dinePlansHistoryModelFactoryProvider.get());
    }
}
