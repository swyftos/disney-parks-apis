package com.disney.wdpro.dine.mvvm.booking.di;

import com.disney.wdpro.dine.mvvm.booking.DineFilterFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public abstract class DineFilterFragmentBindingModule_ContributeDineFilterFragment {

    public interface DineFilterFragmentSubcomponent extends b<DineFilterFragment> {

        public interface Factory extends b.a<DineFilterFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private DineFilterFragmentBindingModule_ContributeDineFilterFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(DineFilterFragmentSubcomponent.Factory factory);
}
