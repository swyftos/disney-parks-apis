package com.disney.wdpro.commerce.admissionsoverview.di;

import com.disney.wdpro.commerce.admissionsoverview.ui.fragments.AdmissionOverviewBaseFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public abstract class AdmissionsOverviewBindingModule_ContributeAdmissionOverviewBaseFragment {

    public interface AdmissionOverviewBaseFragmentSubcomponent extends b<AdmissionOverviewBaseFragment> {

        public interface Factory extends b.a<AdmissionOverviewBaseFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private AdmissionsOverviewBindingModule_ContributeAdmissionOverviewBaseFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(AdmissionOverviewBaseFragmentSubcomponent.Factory factory);
}
