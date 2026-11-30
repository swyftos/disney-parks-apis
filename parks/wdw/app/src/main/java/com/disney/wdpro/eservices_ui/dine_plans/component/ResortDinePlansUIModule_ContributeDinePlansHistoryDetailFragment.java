package com.disney.wdpro.eservices_ui.dine_plans.component;

import com.disney.wdpro.eservices_ui.dine_plans.history.DinePlansHistoryDetailFragment;
import dagger.android.b;

/* JADX INFO: loaded from: classes37.dex */
public abstract class ResortDinePlansUIModule_ContributeDinePlansHistoryDetailFragment {

    public interface DinePlansHistoryDetailFragmentSubcomponent extends b<DinePlansHistoryDetailFragment> {

        public interface Factory extends b.a<DinePlansHistoryDetailFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ResortDinePlansUIModule_ContributeDinePlansHistoryDetailFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(DinePlansHistoryDetailFragmentSubcomponent.Factory factory);
}
