package com.disney.wdpro.ma.detail.ui.errors;

import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class MADetailErrorModule_ProvideErrorBannersContentRepository$ma_detail_ui_releaseFactory implements e<MADetailsErrorMessageContentRepository> {
    private final j<MADetailsErrorMessageContentRepositoryImpl> errorMessageContentProvider;
    private final MADetailErrorModule module;

    private MADetailErrorModule_ProvideErrorBannersContentRepository$ma_detail_ui_releaseFactory(MADetailErrorModule mADetailErrorModule, j<MADetailsErrorMessageContentRepositoryImpl> jVar) {
        this.module = mADetailErrorModule;
        this.errorMessageContentProvider = jVar;
    }

    public static MADetailErrorModule_ProvideErrorBannersContentRepository$ma_detail_ui_releaseFactory create(MADetailErrorModule mADetailErrorModule, j<MADetailsErrorMessageContentRepositoryImpl> jVar) {
        return new MADetailErrorModule_ProvideErrorBannersContentRepository$ma_detail_ui_releaseFactory(mADetailErrorModule, jVar);
    }

    public static MADetailsErrorMessageContentRepository provideErrorBannersContentRepository$ma_detail_ui_release(MADetailErrorModule mADetailErrorModule, MADetailsErrorMessageContentRepositoryImpl mADetailsErrorMessageContentRepositoryImpl) {
        return (MADetailsErrorMessageContentRepository) i.e(mADetailErrorModule.provideErrorBannersContentRepository$ma_detail_ui_release(mADetailsErrorMessageContentRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADetailsErrorMessageContentRepository m143get() {
        return provideErrorBannersContentRepository$ma_detail_ui_release(this.module, (MADetailsErrorMessageContentRepositoryImpl) this.errorMessageContentProvider.get());
    }
}
