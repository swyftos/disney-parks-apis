package com.disney.commerce.hkdlcommercelib.di;

import cl0.b;
import com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragment;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class CommerceFragmentBuilderModule_ContributesVoucherFragment {

    public interface VoucherFragmentSubcomponent extends b<VoucherFragment> {

        public interface Factory extends b.a<VoucherFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CommerceFragmentBuilderModule_ContributesVoucherFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(VoucherFragmentSubcomponent.Factory factory);
}
