package com.disney.wdpro.sag.di;

import com.disney.wdpro.sag.product_price.ProductPriceBottomDialogFragment;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public abstract class ScanAndGoAbstractModule_ContributesProductPriceBottomDialogFragment {

    public interface ProductPriceBottomDialogFragmentSubcomponent extends dagger.android.b<ProductPriceBottomDialogFragment> {

        public interface Factory extends dagger.android.b.a<ProductPriceBottomDialogFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ScanAndGoAbstractModule_ContributesProductPriceBottomDialogFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(ProductPriceBottomDialogFragmentSubcomponent.Factory factory);
}
