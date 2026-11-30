package com.disney.wdpro.mmdp.learnmore.di;

import com.disney.wdpro.ma.support.banner.datasource.BannerMessagesDataSource;
import com.disney.wdpro.mmdp.errors.banner.MmdpErrorBannerMessagesDataSource;
import com.disney.wdpro.mmdp.errors.banner.MmdpUiErrors;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpLearnMoreModule_ProvideBannerCopyDataSource$mmdp_lib_releaseFactory implements e<BannerMessagesDataSource<MmdpUiErrors>> {
    private final j<MmdpErrorBannerMessagesDataSource> dataSourceProvider;
    private final MmdpLearnMoreModule module;

    private MmdpLearnMoreModule_ProvideBannerCopyDataSource$mmdp_lib_releaseFactory(MmdpLearnMoreModule mmdpLearnMoreModule, j<MmdpErrorBannerMessagesDataSource> jVar) {
        this.module = mmdpLearnMoreModule;
        this.dataSourceProvider = jVar;
    }

    public static MmdpLearnMoreModule_ProvideBannerCopyDataSource$mmdp_lib_releaseFactory create(MmdpLearnMoreModule mmdpLearnMoreModule, j<MmdpErrorBannerMessagesDataSource> jVar) {
        return new MmdpLearnMoreModule_ProvideBannerCopyDataSource$mmdp_lib_releaseFactory(mmdpLearnMoreModule, jVar);
    }

    public static BannerMessagesDataSource<MmdpUiErrors> provideBannerCopyDataSource$mmdp_lib_release(MmdpLearnMoreModule mmdpLearnMoreModule, MmdpErrorBannerMessagesDataSource mmdpErrorBannerMessagesDataSource) {
        return (BannerMessagesDataSource) i.e(mmdpLearnMoreModule.provideBannerCopyDataSource$mmdp_lib_release(mmdpErrorBannerMessagesDataSource));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BannerMessagesDataSource<MmdpUiErrors> m209get() {
        return provideBannerCopyDataSource$mmdp_lib_release(this.module, (MmdpErrorBannerMessagesDataSource) this.dataSourceProvider.get());
    }
}
