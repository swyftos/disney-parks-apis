package com.disney.wdpro.dine.mvvm.modify.search.di;

import com.disney.wdpro.dine.mvvm.modify.search.ModifyReservationFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public abstract class ModifyReservationFragmentBindingModule_ContributeModifyReservationFragment {

    public interface ModifyReservationFragmentSubcomponent extends b<ModifyReservationFragment> {

        public interface Factory extends b.a<ModifyReservationFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ModifyReservationFragmentBindingModule_ContributeModifyReservationFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ModifyReservationFragmentSubcomponent.Factory factory);
}
