package com.disney.wdpro.ma.orion.ui.party.cancel.ui;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.ui.common.ui.OrionFragment_MembersInjector;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.choose_party.accessibility.helper.MAPartyAccessibilityGuestOnClickHelper;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionCancelPartyFragment_MembersInjector implements sk0.b<OrionCancelPartyFragment> {
    private final j<MAPartyAccessibilityGuestOnClickHelper> accessibilityOnClickHelperProvider;
    private final j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> bannerFactoryProvider;
    private final j<o> crashHelperProvider;
    private final j<MAHeaderHelper> navHeaderHelperProvider;
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final j<MAViewModelFactory<OrionCancelPartyViewModel>> viewModelFactoryProvider;

    private OrionCancelPartyFragment_MembersInjector(j<MAAssetTypeRendererFactory> jVar, j<MAHeaderHelper> jVar2, j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> jVar3, j<o> jVar4, j<MAViewModelFactory<OrionCancelPartyViewModel>> jVar5, j<MAPartyAccessibilityGuestOnClickHelper> jVar6) {
        this.rendererFactoryProvider = jVar;
        this.navHeaderHelperProvider = jVar2;
        this.bannerFactoryProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.viewModelFactoryProvider = jVar5;
        this.accessibilityOnClickHelperProvider = jVar6;
    }

    public static sk0.b<OrionCancelPartyFragment> create(j<MAAssetTypeRendererFactory> jVar, j<MAHeaderHelper> jVar2, j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> jVar3, j<o> jVar4, j<MAViewModelFactory<OrionCancelPartyViewModel>> jVar5, j<MAPartyAccessibilityGuestOnClickHelper> jVar6) {
        return new OrionCancelPartyFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static void injectAccessibilityOnClickHelper(OrionCancelPartyFragment orionCancelPartyFragment, MAPartyAccessibilityGuestOnClickHelper mAPartyAccessibilityGuestOnClickHelper) {
        orionCancelPartyFragment.accessibilityOnClickHelper = mAPartyAccessibilityGuestOnClickHelper;
    }

    public static void injectViewModelFactory(OrionCancelPartyFragment orionCancelPartyFragment, MAViewModelFactory<OrionCancelPartyViewModel> mAViewModelFactory) {
        orionCancelPartyFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(OrionCancelPartyFragment orionCancelPartyFragment) {
        OrionFragment_MembersInjector.injectRendererFactory(orionCancelPartyFragment, (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get());
        OrionFragment_MembersInjector.injectNavHeaderHelper(orionCancelPartyFragment, (MAHeaderHelper) this.navHeaderHelperProvider.get());
        OrionFragment_MembersInjector.injectBannerFactory(orionCancelPartyFragment, (BannerFactory) this.bannerFactoryProvider.get());
        OrionFragment_MembersInjector.injectCrashHelper(orionCancelPartyFragment, (o) this.crashHelperProvider.get());
        injectViewModelFactory(orionCancelPartyFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectAccessibilityOnClickHelper(orionCancelPartyFragment, (MAPartyAccessibilityGuestOnClickHelper) this.accessibilityOnClickHelperProvider.get());
    }
}
