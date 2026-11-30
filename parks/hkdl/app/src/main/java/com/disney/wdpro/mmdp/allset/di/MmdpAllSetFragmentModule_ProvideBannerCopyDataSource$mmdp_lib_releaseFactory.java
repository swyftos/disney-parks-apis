package com.disney.wdpro.mmdp.allset.di;

import com.disney.wdpro.ma.support.banner.datasource.BannerMessagesDataSource;
import com.disney.wdpro.mmdp.errors.banner.MmdpErrorBannerMessagesDataSource;
import com.disney.wdpro.mmdp.errors.banner.MmdpUiErrors;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpAllSetFragmentModule_ProvideBannerCopyDataSource$mmdp_lib_releaseFactory implements e<BannerMessagesDataSource<MmdpUiErrors>> {
    private final j<MmdpErrorBannerMessagesDataSource> dataSourceProvider;
    private final MmdpAllSetFragmentModule module;

    private MmdpAllSetFragmentModule_ProvideBannerCopyDataSource$mmdp_lib_releaseFactory(MmdpAllSetFragmentModule mmdpAllSetFragmentModule, j<MmdpErrorBannerMessagesDataSource> jVar) {
        this.module = mmdpAllSetFragmentModule;
        this.dataSourceProvider = jVar;
    }

    public static MmdpAllSetFragmentModule_ProvideBannerCopyDataSource$mmdp_lib_releaseFactory create(MmdpAllSetFragmentModule mmdpAllSetFragmentModule, j<MmdpErrorBannerMessagesDataSource> jVar) {
        return new MmdpAllSetFragmentModule_ProvideBannerCopyDataSource$mmdp_lib_releaseFactory(mmdpAllSetFragmentModule, jVar);
    }

    public static BannerMessagesDataSource<MmdpUiErrors> provideBannerCopyDataSource$mmdp_lib_release(MmdpAllSetFragmentModule mmdpAllSetFragmentModule, MmdpErrorBannerMessagesDataSource mmdpErrorBannerMessagesDataSource) {
        return (BannerMessagesDataSource) i.e(mmdpAllSetFragmentModule.provideBannerCopyDataSource$mmdp_lib_release(mmdpErrorBannerMessagesDataSource));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BannerMessagesDataSource<MmdpUiErrors> m5get() {
        return provideBannerCopyDataSource$mmdp_lib_release(this.module, (MmdpErrorBannerMessagesDataSource) this.dataSourceProvider.get());
    }
}
