package com.disney.wdpro.ma.das.ui.di;

import com.disney.wdpro.ma.das.ui.errors.DasErrorMessageContentRepository;
import com.disney.wdpro.ma.das.ui.errors.DasErrorMessageContentRepositoryImpl;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasErrorBannerDependenciesModule_ProvideErrorBannersContentRepository$ma_das_ui_releaseFactory implements e<DasErrorMessageContentRepository> {
    private final j<DasErrorMessageContentRepositoryImpl> errorMessagesContentRepoImplProvider;
    private final DasErrorBannerDependenciesModule module;

    private DasErrorBannerDependenciesModule_ProvideErrorBannersContentRepository$ma_das_ui_releaseFactory(DasErrorBannerDependenciesModule dasErrorBannerDependenciesModule, j<DasErrorMessageContentRepositoryImpl> jVar) {
        this.module = dasErrorBannerDependenciesModule;
        this.errorMessagesContentRepoImplProvider = jVar;
    }

    public static DasErrorBannerDependenciesModule_ProvideErrorBannersContentRepository$ma_das_ui_releaseFactory create(DasErrorBannerDependenciesModule dasErrorBannerDependenciesModule, j<DasErrorMessageContentRepositoryImpl> jVar) {
        return new DasErrorBannerDependenciesModule_ProvideErrorBannersContentRepository$ma_das_ui_releaseFactory(dasErrorBannerDependenciesModule, jVar);
    }

    public static DasErrorMessageContentRepository provideErrorBannersContentRepository$ma_das_ui_release(DasErrorBannerDependenciesModule dasErrorBannerDependenciesModule, DasErrorMessageContentRepositoryImpl dasErrorMessageContentRepositoryImpl) {
        return (DasErrorMessageContentRepository) i.e(dasErrorBannerDependenciesModule.provideErrorBannersContentRepository$ma_das_ui_release(dasErrorMessageContentRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasErrorMessageContentRepository m213get() {
        return provideErrorBannersContentRepository$ma_das_ui_release(this.module, (DasErrorMessageContentRepositoryImpl) this.errorMessagesContentRepoImplProvider.get());
    }
}
