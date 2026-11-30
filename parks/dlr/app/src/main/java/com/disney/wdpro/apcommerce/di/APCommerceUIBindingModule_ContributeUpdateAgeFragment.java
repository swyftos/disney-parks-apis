package com.disney.wdpro.apcommerce.di;

import com.disney.wdpro.apcommerce.ui.fragments.UpdateAgeFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class APCommerceUIBindingModule_ContributeUpdateAgeFragment {

    public interface UpdateAgeFragmentSubcomponent extends b<UpdateAgeFragment> {

        public interface Factory extends b.a<UpdateAgeFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private APCommerceUIBindingModule_ContributeUpdateAgeFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(UpdateAgeFragmentSubcomponent.Factory factory);
}
