package com.disney.wdpro.dine.mvvm.booking.confirm.partymix.di;

import com.disney.wdpro.dine.mvvm.booking.confirm.partymix.PartyMixFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public abstract class PartyMixFragmentBindingModule_ContributePartyMixFragment {

    public interface PartyMixFragmentSubcomponent extends b<PartyMixFragment> {

        public interface Factory extends b.a<PartyMixFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PartyMixFragmentBindingModule_ContributePartyMixFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(PartyMixFragmentSubcomponent.Factory factory);
}
