package com.disney.wdpro.dine.mvvm.modify.party.di;

import com.disney.wdpro.dine.mvvm.modify.party.UpdatePartyActivity;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public abstract class UpdatePartyActivityBindingModule_ContributeUpdatePartyActivity {

    public interface UpdatePartyActivitySubcomponent extends b<UpdatePartyActivity> {

        public interface Factory extends b.a<UpdatePartyActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private UpdatePartyActivityBindingModule_ContributeUpdatePartyActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(UpdatePartyActivitySubcomponent.Factory factory);
}
