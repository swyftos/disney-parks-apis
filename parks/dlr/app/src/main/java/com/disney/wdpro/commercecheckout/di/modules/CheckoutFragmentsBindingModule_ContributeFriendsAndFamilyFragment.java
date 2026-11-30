package com.disney.wdpro.commercecheckout.di.modules;

import com.disney.wdpro.commercecheckout.ui.fragments.FriendsAndFamilyFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public abstract class CheckoutFragmentsBindingModule_ContributeFriendsAndFamilyFragment {

    public interface FriendsAndFamilyFragmentSubcomponent extends b<FriendsAndFamilyFragment> {

        public interface Factory extends b.a<FriendsAndFamilyFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CheckoutFragmentsBindingModule_ContributeFriendsAndFamilyFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(FriendsAndFamilyFragmentSubcomponent.Factory factory);
}
