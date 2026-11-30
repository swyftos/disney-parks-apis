package com.disney.wdpro.eservices_ui.commons.component;

import com.disney.wdpro.eservices_ui.commons.config.DatabaseInfoDao;
import com.disney.wdpro.eservices_ui.commons.config.ResortDatabase;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes36.dex */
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
    public DatabaseInfoDao m282get() {
        return providesDatabaseInfoDao(this.module, (ResortDatabase) this.dbProvider.get());
    }
}
