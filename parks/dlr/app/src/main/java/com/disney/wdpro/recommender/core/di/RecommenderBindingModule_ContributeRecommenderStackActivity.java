package com.disney.wdpro.recommender.core.di;

import com.disney.wdpro.recommender.core.RecommenderStackActivity;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public abstract class RecommenderBindingModule_ContributeRecommenderStackActivity {

    public interface RecommenderStackActivitySubcomponent extends dagger.android.b<RecommenderStackActivity> {

        public interface Factory extends dagger.android.b.a<RecommenderStackActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private RecommenderBindingModule_ContributeRecommenderStackActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(RecommenderStackActivitySubcomponent.Factory factory);
}
