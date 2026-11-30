package com.disney.wdpro.ma.orion.ui.party.change.ui;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.ui.common.ui.OrionFragment_MembersInjector;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyScreenConfig;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.choose_party.accessibility.helper.MAPartyAccessibilityGuestOnClickHelper;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionChangePartyFragment_MembersInjector implements sk0.b<OrionChangePartyFragment> {
    private final j<MAPartyAccessibilityGuestOnClickHelper> accessibilityOnClickHelperProvider;
    private final j<MAAssetTypeRendererFactory> assetTypeRenderersFactoryProvider;
    private final j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> bannerFactoryProvider;
    private final j<o> crashHelperProvider;
    private final j<MAHeaderHelper> navHeaderHelperProvider;
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final j<OrionPartyScreenConfig> screenConfigProvider;
    private final j<MAViewModelFactory<OrionChangePartyViewModel>> viewModelFactoryProvider;

    private OrionChangePartyFragment_MembersInjector(j<MAAssetTypeRendererFactory> jVar, j<MAHeaderHelper> jVar2, j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> jVar3, j<o> jVar4, j<MAViewModelFactory<OrionChangePartyViewModel>> jVar5, j<OrionPartyScreenConfig> jVar6, j<MAAssetTypeRendererFactory> jVar7, j<MAPartyAccessibilityGuestOnClickHelper> jVar8) {
        this.rendererFactoryProvider = jVar;
        this.navHeaderHelperProvider = jVar2;
        this.bannerFactoryProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.viewModelFactoryProvider = jVar5;
        this.screenConfigProvider = jVar6;
        this.assetTypeRenderersFactoryProvider = jVar7;
        this.accessibilityOnClickHelperProvider = jVar8;
    }

    public static sk0.b<OrionChangePartyFragment> create(j<MAAssetTypeRendererFactory> jVar, j<MAHeaderHelper> jVar2, j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> jVar3, j<o> jVar4, j<MAViewModelFactory<OrionChangePartyViewModel>> jVar5, j<OrionPartyScreenConfig> jVar6, j<MAAssetTypeRendererFactory> jVar7, j<MAPartyAccessibilityGuestOnClickHelper> jVar8) {
        return new OrionChangePartyFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static void injectAccessibilityOnClickHelper(OrionChangePartyFragment orionChangePartyFragment, MAPartyAccessibilityGuestOnClickHelper mAPartyAccessibilityGuestOnClickHelper) {
        orionChangePartyFragment.accessibilityOnClickHelper = mAPartyAccessibilityGuestOnClickHelper;
    }

    public static void injectAssetTypeRenderersFactory(OrionChangePartyFragment orionChangePartyFragment, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        orionChangePartyFragment.assetTypeRenderersFactory = mAAssetTypeRendererFactory;
    }

    public static void injectScreenConfig(OrionChangePartyFragment orionChangePartyFragment, OrionPartyScreenConfig orionPartyScreenConfig) {
        orionChangePartyFragment.screenConfig = orionPartyScreenConfig;
    }

    public static void injectViewModelFactory(OrionChangePartyFragment orionChangePartyFragment, MAViewModelFactory<OrionChangePartyViewModel> mAViewModelFactory) {
        orionChangePartyFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(OrionChangePartyFragment orionChangePartyFragment) {
        OrionFragment_MembersInjector.injectRendererFactory(orionChangePartyFragment, (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get());
        OrionFragment_MembersInjector.injectNavHeaderHelper(orionChangePartyFragment, (MAHeaderHelper) this.navHeaderHelperProvider.get());
        OrionFragment_MembersInjector.injectBannerFactory(orionChangePartyFragment, (BannerFactory) this.bannerFactoryProvider.get());
        OrionFragment_MembersInjector.injectCrashHelper(orionChangePartyFragment, (o) this.crashHelperProvider.get());
        injectViewModelFactory(orionChangePartyFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectScreenConfig(orionChangePartyFragment, (OrionPartyScreenConfig) this.screenConfigProvider.get());
        injectAssetTypeRenderersFactory(orionChangePartyFragment, (MAAssetTypeRendererFactory) this.assetTypeRenderersFactoryProvider.get());
        injectAccessibilityOnClickHelper(orionChangePartyFragment, (MAPartyAccessibilityGuestOnClickHelper) this.accessibilityOnClickHelperProvider.get());
    }
}
