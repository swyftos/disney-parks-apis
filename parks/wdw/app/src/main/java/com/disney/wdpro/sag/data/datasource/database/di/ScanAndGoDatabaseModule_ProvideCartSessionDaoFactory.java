package com.disney.wdpro.sag.data.datasource.database.di;

import com.disney.wdpro.sag.data.datasource.database.ScanAndGoDatabase;
import com.disney.wdpro.sag.data.datasource.database.bag.CartSessionDao;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class ScanAndGoDatabaseModule_ProvideCartSessionDaoFactory implements e<CartSessionDao> {
    private final j<ScanAndGoDatabase> databaseProvider;
    private final ScanAndGoDatabaseModule module;

    private ScanAndGoDatabaseModule_ProvideCartSessionDaoFactory(ScanAndGoDatabaseModule scanAndGoDatabaseModule, j<ScanAndGoDatabase> jVar) {
        this.module = scanAndGoDatabaseModule;
        this.databaseProvider = jVar;
    }

    public static ScanAndGoDatabaseModule_ProvideCartSessionDaoFactory create(ScanAndGoDatabaseModule scanAndGoDatabaseModule, j<ScanAndGoDatabase> jVar) {
        return new ScanAndGoDatabaseModule_ProvideCartSessionDaoFactory(scanAndGoDatabaseModule, jVar);
    }

    public static CartSessionDao provideCartSessionDao(ScanAndGoDatabaseModule scanAndGoDatabaseModule, ScanAndGoDatabase scanAndGoDatabase) {
        return (CartSessionDao) i.e(scanAndGoDatabaseModule.provideCartSessionDao(scanAndGoDatabase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CartSessionDao m66get() {
        return provideCartSessionDao(this.module, (ScanAndGoDatabase) this.databaseProvider.get());
    }
}
