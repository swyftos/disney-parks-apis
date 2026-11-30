package com.disney.wdpro.mmdp.manage.di;

import com.disney.wdpro.ma.support.banner.datasource.BannerMessagesDataSource;
import com.disney.wdpro.mmdp.errors.banner.MmdpErrorBannerMessagesDataSource;
import com.disney.wdpro.mmdp.errors.banner.MmdpUiErrors;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpManagePassesModule_ProvideBannerCopyDataSource$mmdp_lib_releaseFactory implements e<BannerMessagesDataSource<MmdpUiErrors>> {
    private final j<MmdpErrorBannerMessagesDataSource> dataSourceProvider;
    private final MmdpManagePassesModule module;

    private MmdpManagePassesModule_ProvideBannerCopyDataSource$mmdp_lib_releaseFactory(MmdpManagePassesModule mmdpManagePassesModule, j<MmdpErrorBannerMessagesDataSource> jVar) {
        this.module = mmdpManagePassesModule;
        this.dataSourceProvider = jVar;
    }

    public static MmdpManagePassesModule_ProvideBannerCopyDataSource$mmdp_lib_releaseFactory create(MmdpManagePassesModule mmdpManagePassesModule, j<MmdpErrorBannerMessagesDataSource> jVar) {
        return new MmdpManagePassesModule_ProvideBannerCopyDataSource$mmdp_lib_releaseFactory(mmdpManagePassesModule, jVar);
    }

    public static BannerMessagesDataSource<MmdpUiErrors> provideBannerCopyDataSource$mmdp_lib_release(MmdpManagePassesModule mmdpManagePassesModule, MmdpErrorBannerMessagesDataSource mmdpErrorBannerMessagesDataSource) {
        return (BannerMessagesDataSource) i.e(mmdpManagePassesModule.provideBannerCopyDataSource$mmdp_lib_release(mmdpErrorBannerMessagesDataSource));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BannerMessagesDataSource<MmdpUiErrors> m231get() {
        return provideBannerCopyDataSource$mmdp_lib_release(this.module, (MmdpErrorBannerMessagesDataSource) this.dataSourceProvider.get());
    }
}
