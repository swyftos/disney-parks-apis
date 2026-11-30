package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.opp.dine.activity.OppDineActivity;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public abstract class OppDineAbstractModule_ContributesOppDineActivity {

    public interface OppDineActivitySubcomponent extends dagger.android.b<OppDineActivity> {

        public interface Factory extends dagger.android.b.a<OppDineActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private OppDineAbstractModule_ContributesOppDineActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(OppDineActivitySubcomponent.Factory factory);
}
