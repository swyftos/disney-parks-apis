package com.disney.commerce.hkdlcommercelib.di;

import cl0.b;
import com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class CommerceFragmentBuilderModule_ContributesVoucherInfoFragment {

    public interface VoucherInfoFragmentSubcomponent extends b<VoucherInfoFragment> {

        public interface Factory extends b.a<VoucherInfoFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CommerceFragmentBuilderModule_ContributesVoucherInfoFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(VoucherInfoFragmentSubcomponent.Factory factory);
}
