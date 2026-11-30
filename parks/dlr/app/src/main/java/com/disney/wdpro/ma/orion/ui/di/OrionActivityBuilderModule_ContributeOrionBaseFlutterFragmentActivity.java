package com.disney.wdpro.ma.orion.ui.di;

import com.disney.wdpro.ma.orion.ui.pam.activities.OrionBaseFlutterFragmentActivity;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public abstract class OrionActivityBuilderModule_ContributeOrionBaseFlutterFragmentActivity {

    public interface OrionBaseFlutterFragmentActivitySubcomponent extends dagger.android.b<OrionBaseFlutterFragmentActivity> {

        public interface Factory extends dagger.android.b.a<OrionBaseFlutterFragmentActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private OrionActivityBuilderModule_ContributeOrionBaseFlutterFragmentActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(OrionBaseFlutterFragmentActivitySubcomponent.Factory factory);
}
