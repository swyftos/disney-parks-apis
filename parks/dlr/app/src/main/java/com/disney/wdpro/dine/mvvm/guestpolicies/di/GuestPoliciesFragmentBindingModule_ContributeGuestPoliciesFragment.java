package com.disney.wdpro.dine.mvvm.guestpolicies.di;

import com.disney.wdpro.dine.mvvm.guestpolicies.GuestPoliciesFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public abstract class GuestPoliciesFragmentBindingModule_ContributeGuestPoliciesFragment {

    public interface GuestPoliciesFragmentSubcomponent extends b<GuestPoliciesFragment> {

        public interface Factory extends b.a<GuestPoliciesFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private GuestPoliciesFragmentBindingModule_ContributeGuestPoliciesFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(GuestPoliciesFragmentSubcomponent.Factory factory);
}
