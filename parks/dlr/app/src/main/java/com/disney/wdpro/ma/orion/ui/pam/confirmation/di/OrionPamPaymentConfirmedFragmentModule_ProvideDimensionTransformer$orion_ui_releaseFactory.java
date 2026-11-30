package com.disney.wdpro.ma.orion.ui.pam.confirmation.di;

import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPamPaymentConfirmedFragmentModule_ProvideDimensionTransformer$orion_ui_releaseFactory implements e<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> {
    private final OrionPamPaymentConfirmedFragmentModule module;

    private OrionPamPaymentConfirmedFragmentModule_ProvideDimensionTransformer$orion_ui_releaseFactory(OrionPamPaymentConfirmedFragmentModule orionPamPaymentConfirmedFragmentModule) {
        this.module = orionPamPaymentConfirmedFragmentModule;
    }

    public static OrionPamPaymentConfirmedFragmentModule_ProvideDimensionTransformer$orion_ui_releaseFactory create(OrionPamPaymentConfirmedFragmentModule orionPamPaymentConfirmedFragmentModule) {
        return new OrionPamPaymentConfirmedFragmentModule_ProvideDimensionTransformer$orion_ui_releaseFactory(orionPamPaymentConfirmedFragmentModule);
    }

    public static MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> provideDimensionTransformer$orion_ui_release(OrionPamPaymentConfirmedFragmentModule orionPamPaymentConfirmedFragmentModule) {
        return (MADimensionSpecTransformer) i.e(orionPamPaymentConfirmedFragmentModule.provideDimensionTransformer$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> m539get() {
        return provideDimensionTransformer$orion_ui_release(this.module);
    }
}
