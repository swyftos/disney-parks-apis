package com.disney.wdpro.ma.orion.ui.party.confirm.v1.ui;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.common.ui.OrionFragment_MembersInjector;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyScreenConfig;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.ui.viewmodel.OrionPartySelectionViewModel;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.choose_party.accessibility.helper.MAPartyAccessibilityGuestOnClickHelper;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPartySelectionFragment_MembersInjector implements sk0.b<OrionPartySelectionFragment> {
    private final j<MAPartyAccessibilityGuestOnClickHelper> accessibilityOnClickHelperProvider;
    private final j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> bannerFactoryProvider;
    private final j<o> crashHelperProvider;
    private final j<MAHeaderHelper> navHeaderHelperProvider;
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final j<OrionPartyScreenConfig> screenConfigProvider;
    private final j<x> timeProvider;
    private final j<MAViewModelFactory<OrionPartySelectionViewModel>> viewModelFactoryProvider;

    private OrionPartySelectionFragment_MembersInjector(j<MAAssetTypeRendererFactory> jVar, j<MAHeaderHelper> jVar2, j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> jVar3, j<o> jVar4, j<MAViewModelFactory<OrionPartySelectionViewModel>> jVar5, j<x> jVar6, j<OrionPartyScreenConfig> jVar7, j<MAPartyAccessibilityGuestOnClickHelper> jVar8) {
        this.rendererFactoryProvider = jVar;
        this.navHeaderHelperProvider = jVar2;
        this.bannerFactoryProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.viewModelFactoryProvider = jVar5;
        this.timeProvider = jVar6;
        this.screenConfigProvider = jVar7;
        this.accessibilityOnClickHelperProvider = jVar8;
    }

    public static sk0.b<OrionPartySelectionFragment> create(j<MAAssetTypeRendererFactory> jVar, j<MAHeaderHelper> jVar2, j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> jVar3, j<o> jVar4, j<MAViewModelFactory<OrionPartySelectionViewModel>> jVar5, j<x> jVar6, j<OrionPartyScreenConfig> jVar7, j<MAPartyAccessibilityGuestOnClickHelper> jVar8) {
        return new OrionPartySelectionFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static void injectAccessibilityOnClickHelper(OrionPartySelectionFragment orionPartySelectionFragment, MAPartyAccessibilityGuestOnClickHelper mAPartyAccessibilityGuestOnClickHelper) {
        orionPartySelectionFragment.accessibilityOnClickHelper = mAPartyAccessibilityGuestOnClickHelper;
    }

    public static void injectScreenConfig(OrionPartySelectionFragment orionPartySelectionFragment, OrionPartyScreenConfig orionPartyScreenConfig) {
        orionPartySelectionFragment.screenConfig = orionPartyScreenConfig;
    }

    public static void injectTime(OrionPartySelectionFragment orionPartySelectionFragment, x xVar) {
        orionPartySelectionFragment.time = xVar;
    }

    public static void injectViewModelFactory(OrionPartySelectionFragment orionPartySelectionFragment, MAViewModelFactory<OrionPartySelectionViewModel> mAViewModelFactory) {
        orionPartySelectionFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(OrionPartySelectionFragment orionPartySelectionFragment) {
        OrionFragment_MembersInjector.injectRendererFactory(orionPartySelectionFragment, (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get());
        OrionFragment_MembersInjector.injectNavHeaderHelper(orionPartySelectionFragment, (MAHeaderHelper) this.navHeaderHelperProvider.get());
        OrionFragment_MembersInjector.injectBannerFactory(orionPartySelectionFragment, (BannerFactory) this.bannerFactoryProvider.get());
        OrionFragment_MembersInjector.injectCrashHelper(orionPartySelectionFragment, (o) this.crashHelperProvider.get());
        injectViewModelFactory(orionPartySelectionFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectTime(orionPartySelectionFragment, (x) this.timeProvider.get());
        injectScreenConfig(orionPartySelectionFragment, (OrionPartyScreenConfig) this.screenConfigProvider.get());
        injectAccessibilityOnClickHelper(orionPartySelectionFragment, (MAPartyAccessibilityGuestOnClickHelper) this.accessibilityOnClickHelperProvider.get());
    }
}
