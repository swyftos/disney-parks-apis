package com.disney.wdpro.opp.dine.mvvm.cart.presentation.di;

import com.disney.wdpro.opp.dine.mvvm.inventory_check.data.api.InventoryBodyBuilder;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderCartFragmentModule_ProvideInventoryCheckBodyBuilderFactory implements e<InventoryBodyBuilder> {
    private final MobileOrderCartFragmentModule module;

    private MobileOrderCartFragmentModule_ProvideInventoryCheckBodyBuilderFactory(MobileOrderCartFragmentModule mobileOrderCartFragmentModule) {
        this.module = mobileOrderCartFragmentModule;
    }

    public static MobileOrderCartFragmentModule_ProvideInventoryCheckBodyBuilderFactory create(MobileOrderCartFragmentModule mobileOrderCartFragmentModule) {
        return new MobileOrderCartFragmentModule_ProvideInventoryCheckBodyBuilderFactory(mobileOrderCartFragmentModule);
    }

    public static InventoryBodyBuilder provideInventoryCheckBodyBuilder(MobileOrderCartFragmentModule mobileOrderCartFragmentModule) {
        return (InventoryBodyBuilder) i.e(mobileOrderCartFragmentModule.provideInventoryCheckBodyBuilder());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public InventoryBodyBuilder m61get() {
        return provideInventoryCheckBodyBuilder(this.module);
    }
}
