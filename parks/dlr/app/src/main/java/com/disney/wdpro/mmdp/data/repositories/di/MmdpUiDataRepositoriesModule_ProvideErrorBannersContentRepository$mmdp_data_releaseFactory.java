package com.disney.wdpro.mmdp.data.repositories.di;

import com.disney.wdpro.mmdp.data.repositories.content.common.MmdpCouchbaseErrorMessageContentRepository;
import com.disney.wdpro.mmdp.data.repositories.content.common.MmdpErrorMessagesContentRepository;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpUiDataRepositoriesModule_ProvideErrorBannersContentRepository$mmdp_data_releaseFactory implements e<MmdpErrorMessagesContentRepository> {
    private final j<MmdpCouchbaseErrorMessageContentRepository> errorMessagesContentProvider;
    private final MmdpUiDataRepositoriesModule module;

    private MmdpUiDataRepositoriesModule_ProvideErrorBannersContentRepository$mmdp_data_releaseFactory(MmdpUiDataRepositoriesModule mmdpUiDataRepositoriesModule, j<MmdpCouchbaseErrorMessageContentRepository> jVar) {
        this.module = mmdpUiDataRepositoriesModule;
        this.errorMessagesContentProvider = jVar;
    }

    public static MmdpUiDataRepositoriesModule_ProvideErrorBannersContentRepository$mmdp_data_releaseFactory create(MmdpUiDataRepositoriesModule mmdpUiDataRepositoriesModule, j<MmdpCouchbaseErrorMessageContentRepository> jVar) {
        return new MmdpUiDataRepositoriesModule_ProvideErrorBannersContentRepository$mmdp_data_releaseFactory(mmdpUiDataRepositoriesModule, jVar);
    }

    public static MmdpErrorMessagesContentRepository provideErrorBannersContentRepository$mmdp_data_release(MmdpUiDataRepositoriesModule mmdpUiDataRepositoriesModule, MmdpCouchbaseErrorMessageContentRepository mmdpCouchbaseErrorMessageContentRepository) {
        return (MmdpErrorMessagesContentRepository) i.e(mmdpUiDataRepositoriesModule.provideErrorBannersContentRepository$mmdp_data_release(mmdpCouchbaseErrorMessageContentRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpErrorMessagesContentRepository m103get() {
        return provideErrorBannersContentRepository$mmdp_data_release(this.module, (MmdpCouchbaseErrorMessageContentRepository) this.errorMessagesContentProvider.get());
    }
}
