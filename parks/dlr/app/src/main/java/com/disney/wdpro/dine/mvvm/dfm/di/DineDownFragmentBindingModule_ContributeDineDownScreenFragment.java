package com.disney.wdpro.dine.mvvm.dfm.di;

import com.disney.wdpro.dine.mvvm.dfm.DineDownScreenFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public abstract class DineDownFragmentBindingModule_ContributeDineDownScreenFragment {

    public interface DineDownScreenFragmentSubcomponent extends b<DineDownScreenFragment> {

        public interface Factory extends b.a<DineDownScreenFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private DineDownFragmentBindingModule_ContributeDineDownScreenFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(DineDownScreenFragmentSubcomponent.Factory factory);
}
