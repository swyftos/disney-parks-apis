package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.di;

import com.disney.wdpro.opp.dine.mvvm.inventory_check.data.api.InventoryBodyBuilder;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderDinePlanCartFragmentModule_ProvideInventoryCheckBodyBuilderFactory implements e<InventoryBodyBuilder> {
    private final MobileOrderDinePlanCartFragmentModule module;

    private MobileOrderDinePlanCartFragmentModule_ProvideInventoryCheckBodyBuilderFactory(MobileOrderDinePlanCartFragmentModule mobileOrderDinePlanCartFragmentModule) {
        this.module = mobileOrderDinePlanCartFragmentModule;
    }

    public static MobileOrderDinePlanCartFragmentModule_ProvideInventoryCheckBodyBuilderFactory create(MobileOrderDinePlanCartFragmentModule mobileOrderDinePlanCartFragmentModule) {
        return new MobileOrderDinePlanCartFragmentModule_ProvideInventoryCheckBodyBuilderFactory(mobileOrderDinePlanCartFragmentModule);
    }

    public static InventoryBodyBuilder provideInventoryCheckBodyBuilder(MobileOrderDinePlanCartFragmentModule mobileOrderDinePlanCartFragmentModule) {
        return (InventoryBodyBuilder) i.e(mobileOrderDinePlanCartFragmentModule.provideInventoryCheckBodyBuilder());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public InventoryBodyBuilder m133get() {
        return provideInventoryCheckBodyBuilder(this.module);
    }
}
