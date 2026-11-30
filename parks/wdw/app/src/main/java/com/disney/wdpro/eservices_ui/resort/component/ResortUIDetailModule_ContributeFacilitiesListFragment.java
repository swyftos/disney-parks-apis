package com.disney.wdpro.eservices_ui.resort.component;

import com.disney.wdpro.eservices_ui.resort.facility.FacilitiesListFragment;
import dagger.android.b;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ResortUIDetailModule_ContributeFacilitiesListFragment {

    public interface FacilitiesListFragmentSubcomponent extends b<FacilitiesListFragment> {

        public interface Factory extends b.a<FacilitiesListFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ResortUIDetailModule_ContributeFacilitiesListFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(FacilitiesListFragmentSubcomponent.Factory factory);
}
