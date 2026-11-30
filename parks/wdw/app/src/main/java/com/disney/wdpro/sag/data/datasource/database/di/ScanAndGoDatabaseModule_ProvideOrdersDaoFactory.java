package com.disney.wdpro.sag.data.datasource.database.di;

import com.disney.wdpro.sag.data.datasource.database.ScanAndGoDatabase;
import com.disney.wdpro.sag.data.datasource.database.orders.OrdersDao;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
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
    public OrdersDao m67get() {
        return provideOrdersDao(this.module, (ScanAndGoDatabase) this.databaseProvider.get());
    }
}
