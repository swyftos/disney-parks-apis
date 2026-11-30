package com.disney.commerce.hkdlcommercelib.di;

import cl0.b;
import com.disney.commerce.hkdlcommercelib.features.voucher.camera.VoucherCameraFragment;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class CommerceFragmentBuilderModule_ContributesVoucherCameraFragment {

    public interface VoucherCameraFragmentSubcomponent extends b<VoucherCameraFragment> {

        public interface Factory extends b.a<VoucherCameraFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CommerceFragmentBuilderModule_ContributesVoucherCameraFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(VoucherCameraFragmentSubcomponent.Factory factory);
}
