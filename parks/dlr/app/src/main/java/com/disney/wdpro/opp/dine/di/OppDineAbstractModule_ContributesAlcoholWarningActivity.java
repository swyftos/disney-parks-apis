package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.opp.dine.mvvm.warning.presentation.MobileOrderAlcoholWarningActivity;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public abstract class OppDineAbstractModule_ContributesAlcoholWarningActivity {

    public interface MobileOrderAlcoholWarningActivitySubcomponent extends dagger.android.b<MobileOrderAlcoholWarningActivity> {

        public interface Factory extends dagger.android.b.a<MobileOrderAlcoholWarningActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private OppDineAbstractModule_ContributesAlcoholWarningActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(MobileOrderAlcoholWarningActivitySubcomponent.Factory factory);
}
