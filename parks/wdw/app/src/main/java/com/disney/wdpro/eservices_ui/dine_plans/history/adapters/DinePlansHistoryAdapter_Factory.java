package com.disney.wdpro.eservices_ui.dine_plans.history.adapters;

import android.content.Context;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class DinePlansHistoryAdapter_Factory implements e<DinePlansHistoryAdapter> {
    private final j<Context> contextProvider;
    private final j<DinePlansHistoryAdapterPresenter> presenterProvider;

    private DinePlansHistoryAdapter_Factory(j<DinePlansHistoryAdapterPresenter> jVar, j<Context> jVar2) {
        this.presenterProvider = jVar;
        this.contextProvider = jVar2;
    }

    public static DinePlansHistoryAdapter_Factory create(j<DinePlansHistoryAdapterPresenter> jVar, j<Context> jVar2) {
        return new DinePlansHistoryAdapter_Factory(jVar, jVar2);
    }

    public static DinePlansHistoryAdapter newInstance(DinePlansHistoryAdapterPresenter dinePlansHistoryAdapterPresenter, Context context) {
        return new DinePlansHistoryAdapter(dinePlansHistoryAdapterPresenter, context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DinePlansHistoryAdapter m17get() {
        return newInstance((DinePlansHistoryAdapterPresenter) this.presenterProvider.get(), (Context) this.contextProvider.get());
    }
}
