package com.disney.wdpro.sag.data.datasource.database.di;

import com.disney.wdpro.sag.data.datasource.database.ScanAndGoDatabase;
import com.disney.wdpro.sag.data.datasource.database.orders.OrdersDao;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScanAndGoDatabaseModule_ProvideOrdersDaoFactory implements e<OrdersDao> {
    private final j<ScanAndGoDatabase> databaseProvider;
    private final ScanAndGoDatabaseModule module;

    private ScanAndGoDatabaseModule_ProvideOrdersDaoFactory(ScanAndGoDatabaseModule scanAndGoDatabaseModule, j<ScanAndGoDatabase> jVar) {
        this.module = scanAndGoDatabaseModule;
        this.databaseProvider = jVar;
    }

    public static ScanAndGoDatabaseModule_ProvideOrdersDaoFactory create(ScanAndGoDatabaseModule scanAndGoDatabaseModule, j<ScanAndGoDatabase> jVar) {
        return new ScanAndGoDatabaseModule_ProvideOrdersDaoFactory(scanAndGoDatabaseModule, jVar);
    }

    public static OrdersDao provideOrdersDao(ScanAndGoDatabaseModule scanAndGoDatabaseModule, ScanAndGoDatabase scanAndGoDatabase) {
        return (OrdersDao) i.e(scanAndGoDatabaseModule.provideOrdersDao(scanAndGoDatabase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrdersDao m166get() {
        return provideOrdersDao(this.module, (ScanAndGoDatabase) this.databaseProvider.get());
    }
}
