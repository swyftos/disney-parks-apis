package com.disney.wdpro.mmdp.partyselection.di;

import com.disney.wdpro.ma.support.banner.datasource.BannerMessagesDataSource;
import com.disney.wdpro.mmdp.errors.banner.MmdpErrorBannerMessagesDataSource;
import com.disney.wdpro.mmdp.errors.banner.MmdpUiErrors;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpPartySelectionFragmentModule_ProvideBannerCopyDataSource$mmdp_lib_releaseFactory implements e<BannerMessagesDataSource<MmdpUiErrors>> {
    private final j<MmdpErrorBannerMessagesDataSource> dataSourceProvider;
    private final MmdpPartySelectionFragmentModule module;

    private MmdpPartySelectionFragmentModule_ProvideBannerCopyDataSource$mmdp_lib_releaseFactory(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule, j<MmdpErrorBannerMessagesDataSource> jVar) {
        this.module = mmdpPartySelectionFragmentModule;
        this.dataSourceProvider = jVar;
    }

    public static MmdpPartySelectionFragmentModule_ProvideBannerCopyDataSource$mmdp_lib_releaseFactory create(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule, j<MmdpErrorBannerMessagesDataSource> jVar) {
        return new MmdpPartySelectionFragmentModule_ProvideBannerCopyDataSource$mmdp_lib_releaseFactory(mmdpPartySelectionFragmentModule, jVar);
    }

    public static BannerMessagesDataSource<MmdpUiErrors> provideBannerCopyDataSource$mmdp_lib_release(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule, MmdpErrorBannerMessagesDataSource mmdpErrorBannerMessagesDataSource) {
        return (BannerMessagesDataSource) i.e(mmdpPartySelectionFragmentModule.provideBannerCopyDataSource$mmdp_lib_release(mmdpErrorBannerMessagesDataSource));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BannerMessagesDataSource<MmdpUiErrors> m260get() {
        return provideBannerCopyDataSource$mmdp_lib_release(this.module, (MmdpErrorBannerMessagesDataSource) this.dataSourceProvider.get());
    }
}
