package com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.di;

import com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.SeatingAreaFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public abstract class SeatingAreaFragmentBindingModule_ContributeSeatingAreaFragment {

    public interface SeatingAreaFragmentSubcomponent extends b<SeatingAreaFragment> {

        public interface Factory extends b.a<SeatingAreaFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private SeatingAreaFragmentBindingModule_ContributeSeatingAreaFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(SeatingAreaFragmentSubcomponent.Factory factory);
}
