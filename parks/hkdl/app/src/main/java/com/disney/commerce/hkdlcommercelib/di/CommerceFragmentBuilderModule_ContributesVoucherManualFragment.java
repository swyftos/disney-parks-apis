package com.disney.commerce.hkdlcommercelib.di;

import cl0.b;
import com.disney.commerce.hkdlcommercelib.features.voucher.manual.VoucherManualFragment;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class CommerceFragmentBuilderModule_ContributesVoucherManualFragment {

    public interface VoucherManualFragmentSubcomponent extends b<VoucherManualFragment> {

        public interface Factory extends b.a<VoucherManualFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CommerceFragmentBuilderModule_ContributesVoucherManualFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(VoucherManualFragmentSubcomponent.Factory factory);
}
