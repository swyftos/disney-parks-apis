package com.disney.commerce.hkdlcommercelib.di;

import cl0.b;
import com.disney.commerce.hkdlcommercelib.features.productdetail.ProductInformationSummaryFragment;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class CommerceFragmentBuilderModule_ContributesProductInformationSummaryFragment {

    public interface ProductInformationSummaryFragmentSubcomponent extends b<ProductInformationSummaryFragment> {

        public interface Factory extends b.a<ProductInformationSummaryFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CommerceFragmentBuilderModule_ContributesProductInformationSummaryFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ProductInformationSummaryFragmentSubcomponent.Factory factory);
}
