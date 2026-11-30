package com.disney.wdpro.ma.orion.ui.confirmation.di;

import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPaymentConfirmedFragmentModule_ProvideDimensionTransformer$orion_ui_releaseFactory implements e<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> {
    private final OrionPaymentConfirmedFragmentModule module;

    private OrionPaymentConfirmedFragmentModule_ProvideDimensionTransformer$orion_ui_releaseFactory(OrionPaymentConfirmedFragmentModule orionPaymentConfirmedFragmentModule) {
        this.module = orionPaymentConfirmedFragmentModule;
    }

    public static OrionPaymentConfirmedFragmentModule_ProvideDimensionTransformer$orion_ui_releaseFactory create(OrionPaymentConfirmedFragmentModule orionPaymentConfirmedFragmentModule) {
        return new OrionPaymentConfirmedFragmentModule_ProvideDimensionTransformer$orion_ui_releaseFactory(orionPaymentConfirmedFragmentModule);
    }

    public static MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> provideDimensionTransformer$orion_ui_release(OrionPaymentConfirmedFragmentModule orionPaymentConfirmedFragmentModule) {
        return (MADimensionSpecTransformer) i.e(orionPaymentConfirmedFragmentModule.provideDimensionTransformer$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> m79get() {
        return provideDimensionTransformer$orion_ui_release(this.module);
    }
}
