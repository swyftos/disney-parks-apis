package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience;

import com.disney.wdpro.ma.orion.ui.common.debug.SomethingWentWrongDebugHelper;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsModifyExperienceFragment_MembersInjector implements sk0.b<OrionFlexModsModifyExperienceFragment> {
    private final tk0.j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> bannerFactoryProvider;
    private final tk0.j<MAHeaderHelper> headerHelperProvider;
    private final tk0.j<SomethingWentWrongDebugHelper> somethingWentWrongDebugHelperProvider;
    private final tk0.j<MAViewModelFactory<OrionFlexModsModifyExperienceFragmentViewModel>> viewModelFactoryProvider;

    private OrionFlexModsModifyExperienceFragment_MembersInjector(tk0.j<MAViewModelFactory<OrionFlexModsModifyExperienceFragmentViewModel>> jVar, tk0.j<MAHeaderHelper> jVar2, tk0.j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> jVar3, tk0.j<SomethingWentWrongDebugHelper> jVar4) {
        this.viewModelFactoryProvider = jVar;
        this.headerHelperProvider = jVar2;
        this.bannerFactoryProvider = jVar3;
        this.somethingWentWrongDebugHelperProvider = jVar4;
    }

    public static sk0.b<OrionFlexModsModifyExperienceFragment> create(tk0.j<MAViewModelFactory<OrionFlexModsModifyExperienceFragmentViewModel>> jVar, tk0.j<MAHeaderHelper> jVar2, tk0.j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> jVar3, tk0.j<SomethingWentWrongDebugHelper> jVar4) {
        return new OrionFlexModsModifyExperienceFragment_MembersInjector(jVar, jVar2, jVar3, jVar4);
    }

    public static void injectBannerFactory(OrionFlexModsModifyExperienceFragment orionFlexModsModifyExperienceFragment, BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource> bannerFactory) {
        orionFlexModsModifyExperienceFragment.bannerFactory = bannerFactory;
    }

    public static void injectHeaderHelper(OrionFlexModsModifyExperienceFragment orionFlexModsModifyExperienceFragment, MAHeaderHelper mAHeaderHelper) {
        orionFlexModsModifyExperienceFragment.headerHelper = mAHeaderHelper;
    }

    public static void injectSomethingWentWrongDebugHelper(OrionFlexModsModifyExperienceFragment orionFlexModsModifyExperienceFragment, SomethingWentWrongDebugHelper somethingWentWrongDebugHelper) {
        orionFlexModsModifyExperienceFragment.somethingWentWrongDebugHelper = somethingWentWrongDebugHelper;
    }

    public static void injectViewModelFactory(OrionFlexModsModifyExperienceFragment orionFlexModsModifyExperienceFragment, MAViewModelFactory<OrionFlexModsModifyExperienceFragmentViewModel> mAViewModelFactory) {
        orionFlexModsModifyExperienceFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(OrionFlexModsModifyExperienceFragment orionFlexModsModifyExperienceFragment) {
        injectViewModelFactory(orionFlexModsModifyExperienceFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectHeaderHelper(orionFlexModsModifyExperienceFragment, (MAHeaderHelper) this.headerHelperProvider.get());
        injectBannerFactory(orionFlexModsModifyExperienceFragment, (BannerFactory) this.bannerFactoryProvider.get());
        injectSomethingWentWrongDebugHelper(orionFlexModsModifyExperienceFragment, (SomethingWentWrongDebugHelper) this.somethingWentWrongDebugHelperProvider.get());
    }
}
