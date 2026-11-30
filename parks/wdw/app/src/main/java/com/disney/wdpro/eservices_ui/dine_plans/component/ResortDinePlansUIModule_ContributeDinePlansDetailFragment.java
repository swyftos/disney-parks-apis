package com.disney.wdpro.eservices_ui.dine_plans.component;

import com.disney.wdpro.eservices_ui.dine_plans.detail.DinePlansDetailFragment;
import dagger.android.b;

/* JADX INFO: loaded from: classes37.dex */
public abstract class ResortDinePlansUIModule_ContributeDinePlansDetailFragment {

    public interface DinePlansDetailFragmentSubcomponent extends b<DinePlansDetailFragment> {

        public interface Factory extends b.a<DinePlansDetailFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ResortDinePlansUIModule_ContributeDinePlansDetailFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(DinePlansDetailFragmentSubcomponent.Factory factory);
}
