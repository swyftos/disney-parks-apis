package com.disney.commerce.hkdlcommercelib.di;

import cl0.b;
import com.disney.commerce.hkdlcommercelib.features.mypurchase.guest.GuestQRCodeFragment;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class CommerceFragmentBuilderModule_ContributesGuestQRCodeFragment {

    public interface GuestQRCodeFragmentSubcomponent extends b<GuestQRCodeFragment> {

        public interface Factory extends b.a<GuestQRCodeFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CommerceFragmentBuilderModule_ContributesGuestQRCodeFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(GuestQRCodeFragmentSubcomponent.Factory factory);
}
