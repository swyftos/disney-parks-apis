package com.disney.wdpro.ma.das.ui.di;

import com.disney.wdpro.ma.das.ui.cancel.party_cancel.ui.DasCancelPartyFragment;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public abstract class DasCancelFragmentModule_ContributeDasCancelPartyFragment {

    public interface DasCancelPartyFragmentSubcomponent extends cl0.b<DasCancelPartyFragment> {

        public interface Factory extends cl0.b.a<DasCancelPartyFragment> {
            /* synthetic */ cl0.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private DasCancelFragmentModule_ContributeDasCancelPartyFragment() {
    }

    abstract cl0.b.a<?> bindAndroidInjectorFactory(DasCancelPartyFragmentSubcomponent.Factory factory);
}
