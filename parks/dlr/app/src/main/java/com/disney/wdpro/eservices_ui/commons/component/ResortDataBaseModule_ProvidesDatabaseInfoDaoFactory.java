package com.disney.wdpro.eservices_ui.commons.component;

import com.disney.wdpro.eservices_ui.commons.config.DatabaseInfoDao;
import com.disney.wdpro.eservices_ui.commons.config.ResortDatabase;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortDataBaseModule_ProvidesDatabaseInfoDaoFactory implements e<DatabaseInfoDao> {
    private final j<ResortDatabase> dbProvider;
    private final ResortDataBaseModule module;

    private ResortDataBaseModule_ProvidesDatabaseInfoDaoFactory(ResortDataBaseModule resortDataBaseModule, j<ResortDatabase> jVar) {
        this.module = resortDataBaseModule;
        this.dbProvider = jVar;
    }

    public static ResortDataBaseModule_ProvidesDatabaseInfoDaoFactory create(ResortDataBaseModule resortDataBaseModule, j<ResortDatabase> jVar) {
        return new ResortDataBaseModule_ProvidesDatabaseInfoDaoFactory(resortDataBaseModule, jVar);
    }

    public static DatabaseInfoDao providesDatabaseInfoDao(ResortDataBaseModule resortDataBaseModule, ResortDatabase resortDatabase) {
        return (DatabaseInfoDao) i.e(resortDataBaseModule.providesDatabaseInfoDao(resortDatabase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DatabaseInfoDao m23get() {
        return providesDatabaseInfoDao(this.module, (ResortDatabase) this.dbProvider.get());
    }
}
