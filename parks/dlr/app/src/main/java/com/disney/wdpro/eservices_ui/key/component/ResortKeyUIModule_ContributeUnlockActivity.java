package com.disney.wdpro.eservices_ui.key.component;

import com.disney.wdpro.eservices_ui.key.ui.activities.UnlockActivity;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public abstract class ResortKeyUIModule_ContributeUnlockActivity {

    public interface UnlockActivitySubcomponent extends dagger.android.b<UnlockActivity> {

        public interface Factory extends dagger.android.b.a<UnlockActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ResortKeyUIModule_ContributeUnlockActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(UnlockActivitySubcomponent.Factory factory);
}
