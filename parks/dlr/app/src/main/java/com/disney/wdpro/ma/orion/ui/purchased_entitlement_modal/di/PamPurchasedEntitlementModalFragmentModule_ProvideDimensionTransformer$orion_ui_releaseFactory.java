package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.di;

import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class PamPurchasedEntitlementModalFragmentModule_ProvideDimensionTransformer$orion_ui_releaseFactory implements e<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> {
    private final PamPurchasedEntitlementModalFragmentModule module;

    private PamPurchasedEntitlementModalFragmentModule_ProvideDimensionTransformer$orion_ui_releaseFactory(PamPurchasedEntitlementModalFragmentModule pamPurchasedEntitlementModalFragmentModule) {
        this.module = pamPurchasedEntitlementModalFragmentModule;
    }

    public static PamPurchasedEntitlementModalFragmentModule_ProvideDimensionTransformer$orion_ui_releaseFactory create(PamPurchasedEntitlementModalFragmentModule pamPurchasedEntitlementModalFragmentModule) {
        return new PamPurchasedEntitlementModalFragmentModule_ProvideDimensionTransformer$orion_ui_releaseFactory(pamPurchasedEntitlementModalFragmentModule);
    }

    public static MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> provideDimensionTransformer$orion_ui_release(PamPurchasedEntitlementModalFragmentModule pamPurchasedEntitlementModalFragmentModule) {
        return (MADimensionSpecTransformer) i.e(pamPurchasedEntitlementModalFragmentModule.provideDimensionTransformer$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> m801get() {
        return provideDimensionTransformer$orion_ui_release(this.module);
    }
}
