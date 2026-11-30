package com.disney.wdpro.ma.das.ui.di;

import com.disney.wdpro.ma.das.ui.cancel.party_cancel.ui.DasCancelPartyFragment;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public abstract class DasCancelFragmentModule_ContributeDasCancelPartyFragment {

    public interface DasCancelPartyFragmentSubcomponent extends dagger.android.b<DasCancelPartyFragment> {

        public interface Factory extends dagger.android.b.a<DasCancelPartyFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private DasCancelFragmentModule_ContributeDasCancelPartyFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(DasCancelPartyFragmentSubcomponent.Factory factory);
}
