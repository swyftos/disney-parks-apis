package com.disney.wdpro.eservices_ui.commons.component;

import com.disney.wdpro.eservices_ui.commons.config.CtaLabelDao;
import com.disney.wdpro.eservices_ui.commons.config.ResortDatabase;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortDataBaseModule_ProvidesCtaLabelDaoFactory implements e<CtaLabelDao> {
    private final j<ResortDatabase> dbProvider;
    private final ResortDataBaseModule module;

    private ResortDataBaseModule_ProvidesCtaLabelDaoFactory(ResortDataBaseModule resortDataBaseModule, j<ResortDatabase> jVar) {
        this.module = resortDataBaseModule;
        this.dbProvider = jVar;
    }

    public static ResortDataBaseModule_ProvidesCtaLabelDaoFactory create(ResortDataBaseModule resortDataBaseModule, j<ResortDatabase> jVar) {
        return new ResortDataBaseModule_ProvidesCtaLabelDaoFactory(resortDataBaseModule, jVar);
    }

    public static CtaLabelDao providesCtaLabelDao(ResortDataBaseModule resortDataBaseModule, ResortDatabase resortDatabase) {
        return (CtaLabelDao) i.e(resortDataBaseModule.providesCtaLabelDao(resortDatabase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CtaLabelDao m22get() {
        return providesCtaLabelDao(this.module, (ResortDatabase) this.dbProvider.get());
    }
}
