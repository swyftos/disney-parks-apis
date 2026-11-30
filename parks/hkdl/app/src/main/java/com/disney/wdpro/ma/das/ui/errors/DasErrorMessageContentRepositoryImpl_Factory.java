package com.disney.wdpro.ma.das.ui.errors;

import android.content.Context;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasErrorMessageContentRepositoryImpl_Factory implements e<DasErrorMessageContentRepositoryImpl> {
    private final j<Context> contextProvider;
    private final j<MagicAccessDynamicData<DasCMSDocument>> documentDaoProvider;

    private DasErrorMessageContentRepositoryImpl_Factory(j<MagicAccessDynamicData<DasCMSDocument>> jVar, j<Context> jVar2) {
        this.documentDaoProvider = jVar;
        this.contextProvider = jVar2;
    }

    public static DasErrorMessageContentRepositoryImpl_Factory create(j<MagicAccessDynamicData<DasCMSDocument>> jVar, j<Context> jVar2) {
        return new DasErrorMessageContentRepositoryImpl_Factory(jVar, jVar2);
    }

    public static DasErrorMessageContentRepositoryImpl newInstance(MagicAccessDynamicData<DasCMSDocument> magicAccessDynamicData, Context context) {
        return new DasErrorMessageContentRepositoryImpl(magicAccessDynamicData, context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasErrorMessageContentRepositoryImpl m222get() {
        return newInstance((MagicAccessDynamicData) this.documentDaoProvider.get(), (Context) this.contextProvider.get());
    }
}
