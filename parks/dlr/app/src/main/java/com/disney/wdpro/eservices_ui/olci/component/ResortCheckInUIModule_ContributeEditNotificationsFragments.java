package com.disney.wdpro.eservices_ui.olci.component;

import com.disney.wdpro.eservices_ui.olci.ui.fragments.EditNotificationsFragment;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public abstract class ResortCheckInUIModule_ContributeEditNotificationsFragments {

    public interface EditNotificationsFragmentSubcomponent extends dagger.android.b<EditNotificationsFragment> {

        public interface Factory extends dagger.android.b.a<EditNotificationsFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ResortCheckInUIModule_ContributeEditNotificationsFragments() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(EditNotificationsFragmentSubcomponent.Factory factory);
}
