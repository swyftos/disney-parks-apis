package com.disney.wdpro.dine.mvvm.modify.party.di;

import com.disney.wdpro.dine.mvvm.modify.party.UpdatePartyFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public abstract class UpdatePartyFragmentBindingModule_ContributeUpdatePartyFragment {

    public interface UpdatePartyFragmentSubcomponent extends b<UpdatePartyFragment> {

        public interface Factory extends b.a<UpdatePartyFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private UpdatePartyFragmentBindingModule_ContributeUpdatePartyFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(UpdatePartyFragmentSubcomponent.Factory factory);
}
