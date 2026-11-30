package com.disney.wdpro.eservices_ui.commons.component;

import com.disney.wdpro.eservices_ui.commons.config.ContentDetailDao;
import com.disney.wdpro.eservices_ui.commons.config.ResortDatabase;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes36.dex */
public final class ResortDataBaseModule_ProvidesContentDetailDaoFactory implements e<ContentDetailDao> {
    private final j<ResortDatabase> dbProvider;
    private final ResortDataBaseModule module;

    private ResortDataBaseModule_ProvidesContentDetailDaoFactory(ResortDataBaseModule resortDataBaseModule, j<ResortDatabase> jVar) {
        this.module = resortDataBaseModule;
        this.dbProvider = jVar;
    }

    public static ResortDataBaseModule_ProvidesContentDetailDaoFactory create(ResortDataBaseModule resortDataBaseModule, j<ResortDatabase> jVar) {
        return new ResortDataBaseModule_ProvidesContentDetailDaoFactory(resortDataBaseModule, jVar);
    }

    public static ContentDetailDao providesContentDetailDao(ResortDataBaseModule resortDataBaseModule, ResortDatabase resortDatabase) {
        return (ContentDetailDao) i.e(resortDataBaseModule.providesContentDetailDao(resortDatabase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ContentDetailDao m280get() {
        return providesContentDetailDao(this.module, (ResortDatabase) this.dbProvider.get());
    }
}
