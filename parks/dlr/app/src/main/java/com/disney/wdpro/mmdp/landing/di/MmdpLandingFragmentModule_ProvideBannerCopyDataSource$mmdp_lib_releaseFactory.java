package com.disney.wdpro.mmdp.landing.di;

import com.disney.wdpro.ma.support.banner.datasource.BannerMessagesDataSource;
import com.disney.wdpro.mmdp.errors.banner.MmdpErrorBannerMessagesDataSource;
import com.disney.wdpro.mmdp.errors.banner.MmdpUiErrors;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpLandingFragmentModule_ProvideBannerCopyDataSource$mmdp_lib_releaseFactory implements e<BannerMessagesDataSource<MmdpUiErrors>> {
    private final j<MmdpErrorBannerMessagesDataSource> dataSourceProvider;
    private final MmdpLandingFragmentModule module;

    private MmdpLandingFragmentModule_ProvideBannerCopyDataSource$mmdp_lib_releaseFactory(MmdpLandingFragmentModule mmdpLandingFragmentModule, j<MmdpErrorBannerMessagesDataSource> jVar) {
        this.module = mmdpLandingFragmentModule;
        this.dataSourceProvider = jVar;
    }

    public static MmdpLandingFragmentModule_ProvideBannerCopyDataSource$mmdp_lib_releaseFactory create(MmdpLandingFragmentModule mmdpLandingFragmentModule, j<MmdpErrorBannerMessagesDataSource> jVar) {
        return new MmdpLandingFragmentModule_ProvideBannerCopyDataSource$mmdp_lib_releaseFactory(mmdpLandingFragmentModule, jVar);
    }

    public static BannerMessagesDataSource<MmdpUiErrors> provideBannerCopyDataSource$mmdp_lib_release(MmdpLandingFragmentModule mmdpLandingFragmentModule, MmdpErrorBannerMessagesDataSource mmdpErrorBannerMessagesDataSource) {
        return (BannerMessagesDataSource) i.e(mmdpLandingFragmentModule.provideBannerCopyDataSource$mmdp_lib_release(mmdpErrorBannerMessagesDataSource));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BannerMessagesDataSource<MmdpUiErrors> m192get() {
        return provideBannerCopyDataSource$mmdp_lib_release(this.module, (MmdpErrorBannerMessagesDataSource) this.dataSourceProvider.get());
    }
}
