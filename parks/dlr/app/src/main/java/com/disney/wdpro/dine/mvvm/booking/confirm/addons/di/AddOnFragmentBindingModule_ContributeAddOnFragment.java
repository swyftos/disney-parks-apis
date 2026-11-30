package com.disney.wdpro.dine.mvvm.booking.confirm.addons.di;

import com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public abstract class AddOnFragmentBindingModule_ContributeAddOnFragment {

    public interface AddOnFragmentSubcomponent extends b<AddOnFragment> {

        public interface Factory extends b.a<AddOnFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private AddOnFragmentBindingModule_ContributeAddOnFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(AddOnFragmentSubcomponent.Factory factory);
}
