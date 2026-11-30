package com.disney.wdpro.eservices_ui.key.component;

import com.disney.wdpro.eservices_ui.key.ui.activities.BaseUnlockActivity;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public abstract class ResortKeyUIModule_ContributeBaseUnlockActivity {

    public interface BaseUnlockActivitySubcomponent extends dagger.android.b<BaseUnlockActivity> {

        public interface Factory extends dagger.android.b.a<BaseUnlockActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ResortKeyUIModule_ContributeBaseUnlockActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(BaseUnlockActivitySubcomponent.Factory factory);
}
