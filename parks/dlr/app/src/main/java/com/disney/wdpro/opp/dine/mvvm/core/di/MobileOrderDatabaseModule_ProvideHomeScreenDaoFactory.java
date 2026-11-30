package com.disney.wdpro.opp.dine.mvvm.core.di;

import com.disney.wdpro.opp.dine.data.db.MobileOrderDatabase;
import com.disney.wdpro.opp.dine.mvvm.home.data.db.dao.HomeScreenDao;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderDatabaseModule_ProvideHomeScreenDaoFactory implements e<HomeScreenDao> {
    private final j<MobileOrderDatabase> databaseProvider;
    private final MobileOrderDatabaseModule module;

    private MobileOrderDatabaseModule_ProvideHomeScreenDaoFactory(MobileOrderDatabaseModule mobileOrderDatabaseModule, j<MobileOrderDatabase> jVar) {
        this.module = mobileOrderDatabaseModule;
        this.databaseProvider = jVar;
    }

    public static MobileOrderDatabaseModule_ProvideHomeScreenDaoFactory create(MobileOrderDatabaseModule mobileOrderDatabaseModule, j<MobileOrderDatabase> jVar) {
        return new MobileOrderDatabaseModule_ProvideHomeScreenDaoFactory(mobileOrderDatabaseModule, jVar);
    }

    public static HomeScreenDao provideHomeScreenDao(MobileOrderDatabaseModule mobileOrderDatabaseModule, MobileOrderDatabase mobileOrderDatabase) {
        return (HomeScreenDao) i.e(mobileOrderDatabaseModule.provideHomeScreenDao(mobileOrderDatabase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HomeScreenDao m90get() {
        return provideHomeScreenDao(this.module, (MobileOrderDatabase) this.databaseProvider.get());
    }
}
