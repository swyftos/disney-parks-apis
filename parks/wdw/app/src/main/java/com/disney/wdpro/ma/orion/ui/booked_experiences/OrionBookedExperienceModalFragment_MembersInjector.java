package com.disney.wdpro.ma.orion.ui.booked_experiences;

import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionBookedExperienceModalFragment_MembersInjector implements im0.b<OrionBookedExperienceModalFragment> {
    private final jm0.j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> pixelDimensionTransformerProvider;
    private final jm0.j<MAViewModelFactory<OrionBookedExperienceModalViewModel>> viewModelFactoryProvider;

    private OrionBookedExperienceModalFragment_MembersInjector(jm0.j<MAViewModelFactory<OrionBookedExperienceModalViewModel>> jVar, jm0.j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> jVar2) {
        this.viewModelFactoryProvider = jVar;
        this.pixelDimensionTransformerProvider = jVar2;
    }

    public static im0.b<OrionBookedExperienceModalFragment> create(jm0.j<MAViewModelFactory<OrionBookedExperienceModalViewModel>> jVar, jm0.j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> jVar2) {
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
