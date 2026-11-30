package com.disney.wdpro.commerce.admissionsoverview.di;

import com.disney.wdpro.commerce.admissionsoverview.ui.activities.AdmissionsOverviewActivity;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public abstract class AdmissionsOverviewBindingModule_ContributeAdmissionsOverviewActivity {

    public interface AdmissionsOverviewActivitySubcomponent extends b<AdmissionsOverviewActivity> {

        public interface Factory extends b.a<AdmissionsOverviewActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private AdmissionsOverviewBindingModule_ContributeAdmissionsOverviewActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(AdmissionsOverviewActivitySubcomponent.Factory factory);
}
