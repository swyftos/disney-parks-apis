package com.disney.wdpro.mmdp.data.repositories.content.common;

import android.content.Context;
import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicData;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDocument;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpCouchbaseErrorMessageContentRepository_Factory implements e<MmdpCouchbaseErrorMessageContentRepository> {
    private final j<Context> contextProvider;
    private final j<MmdpDynamicData<MmdpCMSDocument>> documentDaoProvider;

    private MmdpCouchbaseErrorMessageContentRepository_Factory(j<MmdpDynamicData<MmdpCMSDocument>> jVar, j<Context> jVar2) {
        this.documentDaoProvider = jVar;
        this.contextProvider = jVar2;
    }

    public static MmdpCouchbaseErrorMessageContentRepository_Factory create(j<MmdpDynamicData<MmdpCMSDocument>> jVar, j<Context> jVar2) {
        return new MmdpCouchbaseErrorMessageContentRepository_Factory(jVar, jVar2);
    }

    public static MmdpCouchbaseErrorMessageContentRepository newInstance(MmdpDynamicData<MmdpCMSDocument> mmdpDynamicData, Context context) {
        return new MmdpCouchbaseErrorMessageContentRepository(mmdpDynamicData, context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpCouchbaseErrorMessageContentRepository m87get() {
        return newInstance((MmdpDynamicData) this.documentDaoProvider.get(), (Context) this.contextProvider.get());
    }
}
