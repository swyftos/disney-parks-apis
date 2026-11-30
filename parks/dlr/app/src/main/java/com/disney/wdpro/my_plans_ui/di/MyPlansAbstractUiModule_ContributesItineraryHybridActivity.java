package com.disney.wdpro.my_plans_ui.di;

import com.disney.wdpro.my_plans_ui.ui.activity.ItineraryHybridActivity;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public abstract class MyPlansAbstractUiModule_ContributesItineraryHybridActivity {

    public interface ItineraryHybridActivitySubcomponent extends dagger.android.b<ItineraryHybridActivity> {

        public interface Factory extends dagger.android.b.a<ItineraryHybridActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private MyPlansAbstractUiModule_ContributesItineraryHybridActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(ItineraryHybridActivitySubcomponent.Factory factory);
}
