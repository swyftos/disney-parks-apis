package com.disney.wdpro.commerce.admissionsoverview.di;

import com.disney.wdpro.commerce.admissionsoverview.ui.fragments.AdmissionsOverviewFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public abstract class AdmissionsOverviewBindingModule_ContributeAdmissionsOverviewFragment {

    public interface AdmissionsOverviewFragmentSubcomponent extends b<AdmissionsOverviewFragment> {

        public interface Factory extends b.a<AdmissionsOverviewFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private AdmissionsOverviewBindingModule_ContributeAdmissionsOverviewFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(AdmissionsOverviewFragmentSubcomponent.Factory factory);
}
