package com.disney.wdpro.ma.orion.ui.genie_intro.v2;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.ui.common.debug.SomethingWentWrongDebugHelper;
import com.disney.wdpro.ma.orion.ui.genie_intro.analytics.OrionGenieIntroAnalyticsHelper;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.peptasia.MAPeptasiaHexToPeptasiaIconMapper;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADrawableSpecButtonDelegateAdapter;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2IntroFragment_MembersInjector implements sk0.b<OrionGeniePlusV2IntroFragment> {
    private final tk0.j<OrionGenieIntroAnalyticsHelper> analyticsHelperProvider;
    private final tk0.j<o> crashHelperProvider;
    private final tk0.j<MADefaultImageLoader> imageLoaderProvider;
    private final tk0.j<MADrawableSpecButtonDelegateAdapter> maDrawableSpecButtonDelegateAdapterProvider;
    private final tk0.j<MAPeptasiaHexToPeptasiaIconMapper> peptasiaIconMapperProvider;
    private final tk0.j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final tk0.j<MAHeaderHelper> snowballHeaderHelperProvider;
    private final tk0.j<SomethingWentWrongDebugHelper> somethingWentWrongDebugHelperProvider;
    private final tk0.j<MAViewModelFactory<OrionGeniePlusV2IntroViewModel>> viewModelFactoryProvider;

    private OrionGeniePlusV2IntroFragment_MembersInjector(tk0.j<MAViewModelFactory<OrionGeniePlusV2IntroViewModel>> jVar, tk0.j<MADefaultImageLoader> jVar2, tk0.j<MAPeptasiaHexToPeptasiaIconMapper> jVar3, tk0.j<MAAssetTypeRendererFactory> jVar4, tk0.j<MAHeaderHelper> jVar5, tk0.j<MADrawableSpecButtonDelegateAdapter> jVar6, tk0.j<o> jVar7, tk0.j<SomethingWentWrongDebugHelper> jVar8, tk0.j<OrionGenieIntroAnalyticsHelper> jVar9) {
        this.viewModelFactoryProvider = jVar;
        this.imageLoaderProvider = jVar2;
        this.peptasiaIconMapperProvider = jVar3;
        this.rendererFactoryProvider = jVar4;
        this.snowballHeaderHelperProvider = jVar5;
        this.maDrawableSpecButtonDelegateAdapterProvider = jVar6;
        this.crashHelperProvider = jVar7;
        this.somethingWentWrongDebugHelperProvider = jVar8;
        this.analyticsHelperProvider = jVar9;
    }

    public static sk0.b<OrionGeniePlusV2IntroFragment> create(tk0.j<MAViewModelFactory<OrionGeniePlusV2IntroViewModel>> jVar, tk0.j<MADefaultImageLoader> jVar2, tk0.j<MAPeptasiaHexToPeptasiaIconMapper> jVar3, tk0.j<MAAssetTypeRendererFactory> jVar4, tk0.j<MAHeaderHelper> jVar5, tk0.j<MADrawableSpecButtonDelegateAdapter> jVar6, tk0.j<o> jVar7, tk0.j<SomethingWentWrongDebugHelper> jVar8, tk0.j<OrionGenieIntroAnalyticsHelper> jVar9) {
        return new OrionGeniePlusV2IntroFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static void injectAnalyticsHelper(OrionGeniePlusV2IntroFragment orionGeniePlusV2IntroFragment, OrionGenieIntroAnalyticsHelper orionGenieIntroAnalyticsHelper) {
        orionGeniePlusV2IntroFragment.analyticsHelper = orionGenieIntroAnalyticsHelper;
    }

    public static void injectCrashHelper(OrionGeniePlusV2IntroFragment orionGeniePlusV2IntroFragment, o oVar) {
        orionGeniePlusV2IntroFragment.crashHelper = oVar;
    }

    public static void injectImageLoader(OrionGeniePlusV2IntroFragment orionGeniePlusV2IntroFragment, MADefaultImageLoader mADefaultImageLoader) {
        orionGeniePlusV2IntroFragment.imageLoader = mADefaultImageLoader;
    }

    public static void injectMaDrawableSpecButtonDelegateAdapter(OrionGeniePlusV2IntroFragment orionGeniePlusV2IntroFragment, MADrawableSpecButtonDelegateAdapter mADrawableSpecButtonDelegateAdapter) {
        orionGeniePlusV2IntroFragment.maDrawableSpecButtonDelegateAdapter = mADrawableSpecButtonDelegateAdapter;
    }

    public static void injectPeptasiaIconMapper(OrionGeniePlusV2IntroFragment orionGeniePlusV2IntroFragment, MAPeptasiaHexToPeptasiaIconMapper mAPeptasiaHexToPeptasiaIconMapper) {
        orionGeniePlusV2IntroFragment.peptasiaIconMapper = mAPeptasiaHexToPeptasiaIconMapper;
    }

    public static void injectRendererFactory(OrionGeniePlusV2IntroFragment orionGeniePlusV2IntroFragment, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        orionGeniePlusV2IntroFragment.rendererFactory = mAAssetTypeRendererFactory;
    }

    public static void injectSnowballHeaderHelper(OrionGeniePlusV2IntroFragment orionGeniePlusV2IntroFragment, MAHeaderHelper mAHeaderHelper) {
        orionGeniePlusV2IntroFragment.snowballHeaderHelper = mAHeaderHelper;
    }

    public static void injectSomethingWentWrongDebugHelper(OrionGeniePlusV2IntroFragment orionGeniePlusV2IntroFragment, SomethingWentWrongDebugHelper somethingWentWrongDebugHelper) {
        orionGeniePlusV2IntroFragment.somethingWentWrongDebugHelper = somethingWentWrongDebugHelper;
    }

    public static void injectViewModelFactory(OrionGeniePlusV2IntroFragment orionGeniePlusV2IntroFragment, MAViewModelFactory<OrionGeniePlusV2IntroViewModel> mAViewModelFactory) {
        orionGeniePlusV2IntroFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(OrionGeniePlusV2IntroFragment orionGeniePlusV2IntroFragment) {
        injectViewModelFactory(orionGeniePlusV2IntroFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectImageLoader(orionGeniePlusV2IntroFragment, (MADefaultImageLoader) this.imageLoaderProvider.get());
        injectPeptasiaIconMapper(orionGeniePlusV2IntroFragment, (MAPeptasiaHexToPeptasiaIconMapper) this.peptasiaIconMapperProvider.get());
        injectRendererFactory(orionGeniePlusV2IntroFragment, (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get());
        injectSnowballHeaderHelper(orionGeniePlusV2IntroFragment, (MAHeaderHelper) this.snowballHeaderHelperProvider.get());
        injectMaDrawableSpecButtonDelegateAdapter(orionGeniePlusV2IntroFragment, (MADrawableSpecButtonDelegateAdapter) this.maDrawableSpecButtonDelegateAdapterProvider.get());
        injectCrashHelper(orionGeniePlusV2IntroFragment, (o) this.crashHelperProvider.get());
        injectSomethingWentWrongDebugHelper(orionGeniePlusV2IntroFragment, (SomethingWentWrongDebugHelper) this.somethingWentWrongDebugHelperProvider.get());
        injectAnalyticsHelper(orionGeniePlusV2IntroFragment, (OrionGenieIntroAnalyticsHelper) this.analyticsHelperProvider.get());
    }
}
