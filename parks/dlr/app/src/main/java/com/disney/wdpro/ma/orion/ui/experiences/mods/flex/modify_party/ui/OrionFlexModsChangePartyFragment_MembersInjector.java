package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.ui;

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
public final class OrionFlexModsChangePartyFragment_MembersInjector implements sk0.b<OrionFlexModsChangePartyFragment> {
    private final j<MAPartyAccessibilityGuestOnClickHelper> accessibilityOnClickHelperProvider;
    private final j<MAAssetTypeRendererFactory> assetTypeRenderersFactoryProvider;
    private final j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> bannerFactoryProvider;
    private final j<o> crashHelperProvider;
    private final j<MAHeaderHelper> navHeaderHelperProvider;
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final j<OrionPartyScreenConfig> screenConfigProvider;
    private final j<MAViewModelFactory<OrionFlexModsChangePartyViewModel>> viewModelFactoryProvider;

    private OrionFlexModsChangePartyFragment_MembersInjector(j<MAAssetTypeRendererFactory> jVar, j<MAHeaderHelper> jVar2, j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> jVar3, j<o> jVar4, j<MAViewModelFactory<OrionFlexModsChangePartyViewModel>> jVar5, j<OrionPartyScreenConfig> jVar6, j<MAAssetTypeRendererFactory> jVar7, j<MAPartyAccessibilityGuestOnClickHelper> jVar8) {
        this.rendererFactoryProvider = jVar;
        this.navHeaderHelperProvider = jVar2;
        this.bannerFactoryProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.viewModelFactoryProvider = jVar5;
        this.screenConfigProvider = jVar6;
        this.assetTypeRenderersFactoryProvider = jVar7;
        this.accessibilityOnClickHelperProvider = jVar8;
    }

    public static sk0.b<OrionFlexModsChangePartyFragment> create(j<MAAssetTypeRendererFactory> jVar, j<MAHeaderHelper> jVar2, j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> jVar3, j<o> jVar4, j<MAViewModelFactory<OrionFlexModsChangePartyViewModel>> jVar5, j<OrionPartyScreenConfig> jVar6, j<MAAssetTypeRendererFactory> jVar7, j<MAPartyAccessibilityGuestOnClickHelper> jVar8) {
        return new OrionFlexModsChangePartyFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static void injectAccessibilityOnClickHelper(OrionFlexModsChangePartyFragment orionFlexModsChangePartyFragment, MAPartyAccessibilityGuestOnClickHelper mAPartyAccessibilityGuestOnClickHelper) {
        orionFlexModsChangePartyFragment.accessibilityOnClickHelper = mAPartyAccessibilityGuestOnClickHelper;
    }

    public static void injectAssetTypeRenderersFactory(OrionFlexModsChangePartyFragment orionFlexModsChangePartyFragment, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        orionFlexModsChangePartyFragment.assetTypeRenderersFactory = mAAssetTypeRendererFactory;
    }

    public static void injectScreenConfig(OrionFlexModsChangePartyFragment orionFlexModsChangePartyFragment, OrionPartyScreenConfig orionPartyScreenConfig) {
        orionFlexModsChangePartyFragment.screenConfig = orionPartyScreenConfig;
    }

    public static void injectViewModelFactory(OrionFlexModsChangePartyFragment orionFlexModsChangePartyFragment, MAViewModelFactory<OrionFlexModsChangePartyViewModel> mAViewModelFactory) {
        orionFlexModsChangePartyFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(OrionFlexModsChangePartyFragment orionFlexModsChangePartyFragment) {
        OrionFragment_MembersInjector.injectRendererFactory(orionFlexModsChangePartyFragment, (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get());
        OrionFragment_MembersInjector.injectNavHeaderHelper(orionFlexModsChangePartyFragment, (MAHeaderHelper) this.navHeaderHelperProvider.get());
        OrionFragment_MembersInjector.injectBannerFactory(orionFlexModsChangePartyFragment, (BannerFactory) this.bannerFactoryProvider.get());
        OrionFragment_MembersInjector.injectCrashHelper(orionFlexModsChangePartyFragment, (o) this.crashHelperProvider.get());
        injectViewModelFactory(orionFlexModsChangePartyFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectScreenConfig(orionFlexModsChangePartyFragment, (OrionPartyScreenConfig) this.screenConfigProvider.get());
        injectAssetTypeRenderersFactory(orionFlexModsChangePartyFragment, (MAAssetTypeRendererFactory) this.assetTypeRenderersFactoryProvider.get());
        injectAccessibilityOnClickHelper(orionFlexModsChangePartyFragment, (MAPartyAccessibilityGuestOnClickHelper) this.accessibilityOnClickHelperProvider.get());
    }
}
