package com.disney.wdpro.ma.orion.ui.di;

import com.disney.wdpro.ma.orion.ui.errors.OrionErrorMessageContentRepository;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrorMessageContentRepositoryImpl;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionErrorBannerDependenciesModule_ProvideErrorBannersContentRepository$orion_ui_releaseFactory implements tk0.e<OrionErrorMessageContentRepository> {
    private final tk0.j<OrionErrorMessageContentRepositoryImpl> errorMessagesContentProvider;
    private final OrionErrorBannerDependenciesModule module;

    private OrionErrorBannerDependenciesModule_ProvideErrorBannersContentRepository$orion_ui_releaseFactory(OrionErrorBannerDependenciesModule orionErrorBannerDependenciesModule, tk0.j<OrionErrorMessageContentRepositoryImpl> jVar) {
        this.module = orionErrorBannerDependenciesModule;
        this.errorMessagesContentProvider = jVar;
    }

    public static OrionErrorBannerDependenciesModule_ProvideErrorBannersContentRepository$orion_ui_releaseFactory create(OrionErrorBannerDependenciesModule orionErrorBannerDependenciesModule, tk0.j<OrionErrorMessageContentRepositoryImpl> jVar) {
        return new OrionErrorBannerDependenciesModule_ProvideErrorBannersContentRepository$orion_ui_releaseFactory(orionErrorBannerDependenciesModule, jVar);
    }

    public static OrionErrorMessageContentRepository provideErrorBannersContentRepository$orion_ui_release(OrionErrorBannerDependenciesModule orionErrorBannerDependenciesModule, OrionErrorMessageContentRepositoryImpl orionErrorMessageContentRepositoryImpl) {
        return (OrionErrorMessageContentRepository) tk0.i.e(orionErrorBannerDependenciesModule.provideErrorBannersContentRepository$orion_ui_release(orionErrorMessageContentRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionErrorMessageContentRepository m203get() {
        return provideErrorBannersContentRepository$orion_ui_release(this.module, (OrionErrorMessageContentRepositoryImpl) this.errorMessagesContentProvider.get());
    }
}
