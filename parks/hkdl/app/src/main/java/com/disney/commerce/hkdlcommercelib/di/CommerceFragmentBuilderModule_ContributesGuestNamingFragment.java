package com.disney.commerce.hkdlcommercelib.di;

import cl0.b;
import com.disney.commerce.hkdlcommercelib.features.mypurchase.guest.GuestNamingFragment;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class CommerceFragmentBuilderModule_ContributesGuestNamingFragment {

    public interface GuestNamingFragmentSubcomponent extends b<GuestNamingFragment> {

        public interface Factory extends b.a<GuestNamingFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CommerceFragmentBuilderModule_ContributesGuestNamingFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(GuestNamingFragmentSubcomponent.Factory factory);
}
