package com.disney.wdpro.eservices_ui.commons.component;

import com.disney.wdpro.eservices_ui.commons.config.ResortCardDao;
import com.disney.wdpro.eservices_ui.commons.config.ResortDatabase;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes36.dex */
public final class ResortDataBaseModule_ProvidesResortCardDaoFactory implements e<ResortCardDao> {
    private final j<ResortDatabase> dbProvider;
    private final ResortDataBaseModule module;

    private ResortDataBaseModule_ProvidesResortCardDaoFactory(ResortDataBaseModule resortDataBaseModule, j<ResortDatabase> jVar) {
        this.module = resortDataBaseModule;
        this.dbProvider = jVar;
    }

    public static ResortDataBaseModule_ProvidesResortCardDaoFactory create(ResortDataBaseModule resortDataBaseModule, j<ResortDatabase> jVar) {
        return new ResortDataBaseModule_ProvidesResortCardDaoFactory(resortDataBaseModule, jVar);
    }

    public static ResortCardDao providesResortCardDao(ResortDataBaseModule resortDataBaseModule, ResortDatabase resortDatabase) {
        return (ResortCardDao) i.e(resortDataBaseModule.providesResortCardDao(resortDatabase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortCardDao m283get() {
        return providesResortCardDao(this.module, (ResortDatabase) this.dbProvider.get());
    }
}
