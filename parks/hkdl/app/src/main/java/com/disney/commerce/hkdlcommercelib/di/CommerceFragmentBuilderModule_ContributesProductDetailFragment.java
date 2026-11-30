package com.disney.commerce.hkdlcommercelib.di;

import cl0.b;
import com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class CommerceFragmentBuilderModule_ContributesProductDetailFragment {

    public interface ProductDetailFragmentSubcomponent extends b<ProductDetailFragment> {

        public interface Factory extends b.a<ProductDetailFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CommerceFragmentBuilderModule_ContributesProductDetailFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ProductDetailFragmentSubcomponent.Factory factory);
}
