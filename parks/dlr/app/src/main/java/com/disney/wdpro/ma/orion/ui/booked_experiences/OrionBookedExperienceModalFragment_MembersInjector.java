package com.disney.wdpro.ma.orion.ui.booked_experiences;

import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionBookedExperienceModalFragment_MembersInjector implements sk0.b<OrionBookedExperienceModalFragment> {
    private final tk0.j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> pixelDimensionTransformerProvider;
    private final tk0.j<MAViewModelFactory<OrionBookedExperienceModalViewModel>> viewModelFactoryProvider;

    private OrionBookedExperienceModalFragment_MembersInjector(tk0.j<MAViewModelFactory<OrionBookedExperienceModalViewModel>> jVar, tk0.j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> jVar2) {
        this.viewModelFactoryProvider = jVar;
        this.pixelDimensionTransformerProvider = jVar2;
    }

    public static sk0.b<OrionBookedExperienceModalFragment> create(tk0.j<MAViewModelFactory<OrionBookedExperienceModalViewModel>> jVar, tk0.j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> jVar2) {
        return new OrionBookedExperienceModalFragment_MembersInjector(jVar, jVar2);
    }

    public static void injectPixelDimensionTransformer(OrionBookedExperienceModalFragment orionBookedExperienceModalFragment, MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer) {
        orionBookedExperienceModalFragment.pixelDimensionTransformer = mADimensionSpecTransformer;
    }

    public static void injectViewModelFactory(OrionBookedExperienceModalFragment orionBookedExperienceModalFragment, MAViewModelFactory<OrionBookedExperienceModalViewModel> mAViewModelFactory) {
        orionBookedExperienceModalFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(OrionBookedExperienceModalFragment orionBookedExperienceModalFragment) {
        injectViewModelFactory(orionBookedExperienceModalFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectPixelDimensionTransformer(orionBookedExperienceModalFragment, (MADimensionSpecTransformer) this.pixelDimensionTransformerProvider.get());
    }
}
