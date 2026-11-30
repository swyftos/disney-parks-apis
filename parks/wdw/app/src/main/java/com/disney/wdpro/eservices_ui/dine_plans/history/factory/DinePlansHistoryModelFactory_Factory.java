package com.disney.wdpro.eservices_ui.dine_plans.history.factory;

import android.content.Context;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class DinePlansHistoryModelFactory_Factory implements e<DinePlansHistoryModelFactory> {
    private final j<Context> contextProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;

    private DinePlansHistoryModelFactory_Factory(j<Context> jVar, j<DateTimeUtils> jVar2) {
        this.contextProvider = jVar;
        this.dateTimeUtilsProvider = jVar2;
    }

    public static DinePlansHistoryModelFactory_Factory create(j<Context> jVar, j<DateTimeUtils> jVar2) {
        return new DinePlansHistoryModelFactory_Factory(jVar, jVar2);
    }

    public static DinePlansHistoryModelFactory newInstance(Context context, DateTimeUtils dateTimeUtils) {
        return new DinePlansHistoryModelFactory(context, dateTimeUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DinePlansHistoryModelFactory m24get() {
        return newInstance((Context) this.contextProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get());
    }
}
