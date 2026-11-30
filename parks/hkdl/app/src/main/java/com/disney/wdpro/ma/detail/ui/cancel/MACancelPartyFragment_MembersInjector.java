package com.disney.wdpro.ma.detail.ui.cancel;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.detail.ui.errors.MADetailsErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.detail.ui.errors.MADetailsErrors;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import dl0.j;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MACancelPartyFragment_MembersInjector implements bl0.b<MACancelPartyFragment> {
    private final j<BannerFactory<MADetailsErrors, MADetailsErrorBannerMsgsDataSource>> bannerFactoryProvider;
    private final j<n> crashHelperProvider;
    private final j<MagicAccessDynamicData<MADetailCMSDocument>> dynamicDataProvider;
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final j<MAViewModelFactory<MACancelPartyViewModel>> viewModelFactoryProvider;

    private MACancelPartyFragment_MembersInjector(j<MAViewModelFactory<MACancelPartyViewModel>> jVar, j<MAAssetTypeRendererFactory> jVar2, j<BannerFactory<MADetailsErrors, MADetailsErrorBannerMsgsDataSource>> jVar3, j<n> jVar4, j<MagicAccessDynamicData<MADetailCMSDocument>> jVar5) {
        this.viewModelFactoryProvider = jVar;
        this.rendererFactoryProvider = jVar2;
        this.bannerFactoryProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.dynamicDataProvider = jVar5;
    }

    public static bl0.b<MACancelPartyFragment> create(j<MAViewModelFactory<MACancelPartyViewModel>> jVar, j<MAAssetTypeRendererFactory> jVar2, j<BannerFactory<MADetailsErrors, MADetailsErrorBannerMsgsDataSource>> jVar3, j<n> jVar4, j<MagicAccessDynamicData<MADetailCMSDocument>> jVar5) {
        return new MACancelPartyFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static void injectBannerFactory(MACancelPartyFragment mACancelPartyFragment, BannerFactory<MADetailsErrors, MADetailsErrorBannerMsgsDataSource> bannerFactory) {
        mACancelPartyFragment.bannerFactory = bannerFactory;
    }

    public static void injectCrashHelper(MACancelPartyFragment mACancelPartyFragment, n nVar) {
        mACancelPartyFragment.crashHelper = nVar;
    }

    public static void injectDynamicData(MACancelPartyFragment mACancelPartyFragment, MagicAccessDynamicData<MADetailCMSDocument> magicAccessDynamicData) {
        mACancelPartyFragment.dynamicData = magicAccessDynamicData;
    }

    public static void injectRendererFactory(MACancelPartyFragment mACancelPartyFragment, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        mACancelPartyFragment.rendererFactory = mAAssetTypeRendererFactory;
    }

    public static void injectViewModelFactory(MACancelPartyFragment mACancelPartyFragment, MAViewModelFactory<MACancelPartyViewModel> mAViewModelFactory) {
        mACancelPartyFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(MACancelPartyFragment mACancelPartyFragment) {
        injectViewModelFactory(mACancelPartyFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectRendererFactory(mACancelPartyFragment, (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get());
        injectBannerFactory(mACancelPartyFragment, (BannerFactory) this.bannerFactoryProvider.get());
        injectCrashHelper(mACancelPartyFragment, (n) this.crashHelperProvider.get());
        injectDynamicData(mACancelPartyFragment, (MagicAccessDynamicData) this.dynamicDataProvider.get());
    }
}
