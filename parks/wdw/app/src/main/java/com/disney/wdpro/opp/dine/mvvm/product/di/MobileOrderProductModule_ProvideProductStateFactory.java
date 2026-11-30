package com.disney.wdpro.opp.dine.mvvm.product.di;

import com.disney.wdpro.opp.dine.mvvm.product.model.ProductState;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes15.dex */
public final class MobileOrderProductModule_ProvideProductStateFactory implements e<ProductState> {
    private final MobileOrderProductModule module;

    private MobileOrderProductModule_ProvideProductStateFactory(MobileOrderProductModule mobileOrderProductModule) {
        this.module = mobileOrderProductModule;
    }

    public static MobileOrderProductModule_ProvideProductStateFactory create(MobileOrderProductModule mobileOrderProductModule) {
        return new MobileOrderProductModule_ProvideProductStateFactory(mobileOrderProductModule);
    }

    public static ProductState provideProductState(MobileOrderProductModule mobileOrderProductModule) {
        return (ProductState) i.e(mobileOrderProductModule.provideProductState());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProductState m276get() {
        return provideProductState(this.module);
    }
}
