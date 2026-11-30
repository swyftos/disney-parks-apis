package com.disney.wdpro.ma.orion.ui.intro;

import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.peptasia.MAPeptasiaHexToPeptasiaIconMapper;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionSelectionIntroFragment_MembersInjector implements sk0.b<OrionSelectionIntroFragment> {
    private final j<MADefaultImageLoader> imageLoaderProvider;
    private final j<MAPeptasiaHexToPeptasiaIconMapper> peptasiaIconMapperProvider;
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final j<MAViewModelFactory<OrionSelectionIntroViewModel>> viewModelFactoryProvider;

    private OrionSelectionIntroFragment_MembersInjector(j<MAViewModelFactory<OrionSelectionIntroViewModel>> jVar, j<MADefaultImageLoader> jVar2, j<MAPeptasiaHexToPeptasiaIconMapper> jVar3, j<MAAssetTypeRendererFactory> jVar4) {
        this.viewModelFactoryProvider = jVar;
        this.imageLoaderProvider = jVar2;
        this.peptasiaIconMapperProvider = jVar3;
        this.rendererFactoryProvider = jVar4;
    }

    public static sk0.b<OrionSelectionIntroFragment> create(j<MAViewModelFactory<OrionSelectionIntroViewModel>> jVar, j<MADefaultImageLoader> jVar2, j<MAPeptasiaHexToPeptasiaIconMapper> jVar3, j<MAAssetTypeRendererFactory> jVar4) {
        return new OrionSelectionIntroFragment_MembersInjector(jVar, jVar2, jVar3, jVar4);
    }

    public static void injectImageLoader(OrionSelectionIntroFragment orionSelectionIntroFragment, MADefaultImageLoader mADefaultImageLoader) {
        orionSelectionIntroFragment.imageLoader = mADefaultImageLoader;
    }

    public static void injectPeptasiaIconMapper(OrionSelectionIntroFragment orionSelectionIntroFragment, MAPeptasiaHexToPeptasiaIconMapper mAPeptasiaHexToPeptasiaIconMapper) {
        orionSelectionIntroFragment.peptasiaIconMapper = mAPeptasiaHexToPeptasiaIconMapper;
    }

    public static void injectRendererFactory(OrionSelectionIntroFragment orionSelectionIntroFragment, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        orionSelectionIntroFragment.rendererFactory = mAAssetTypeRendererFactory;
    }

    public static void injectViewModelFactory(OrionSelectionIntroFragment orionSelectionIntroFragment, MAViewModelFactory<OrionSelectionIntroViewModel> mAViewModelFactory) {
        orionSelectionIntroFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(OrionSelectionIntroFragment orionSelectionIntroFragment) {
        injectViewModelFactory(orionSelectionIntroFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectImageLoader(orionSelectionIntroFragment, (MADefaultImageLoader) this.imageLoaderProvider.get());
        injectPeptasiaIconMapper(orionSelectionIntroFragment, (MAPeptasiaHexToPeptasiaIconMapper) this.peptasiaIconMapperProvider.get());
        injectRendererFactory(orionSelectionIntroFragment, (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get());
    }
}
