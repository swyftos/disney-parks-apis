package com.disney.wdpro.ma.orion.ui.terms_and_condition.di;

import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionTermsAndConditionsFragmentModule_ProvideDimensionTransformer$orion_ui_releaseFactory implements e<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> {
    private final OrionTermsAndConditionsFragmentModule module;

    private OrionTermsAndConditionsFragmentModule_ProvideDimensionTransformer$orion_ui_releaseFactory(OrionTermsAndConditionsFragmentModule orionTermsAndConditionsFragmentModule) {
        this.module = orionTermsAndConditionsFragmentModule;
    }

    public static OrionTermsAndConditionsFragmentModule_ProvideDimensionTransformer$orion_ui_releaseFactory create(OrionTermsAndConditionsFragmentModule orionTermsAndConditionsFragmentModule) {
        return new OrionTermsAndConditionsFragmentModule_ProvideDimensionTransformer$orion_ui_releaseFactory(orionTermsAndConditionsFragmentModule);
    }

    public static MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> provideDimensionTransformer$orion_ui_release(OrionTermsAndConditionsFragmentModule orionTermsAndConditionsFragmentModule) {
        return (MADimensionSpecTransformer) i.e(orionTermsAndConditionsFragmentModule.provideDimensionTransformer$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> m959get() {
        return provideDimensionTransformer$orion_ui_release(this.module);
    }
}
