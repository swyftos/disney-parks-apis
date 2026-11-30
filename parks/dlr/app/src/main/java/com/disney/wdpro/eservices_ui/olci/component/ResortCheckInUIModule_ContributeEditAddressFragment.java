package com.disney.wdpro.eservices_ui.olci.component;

import com.disney.wdpro.eservices_ui.olci.ui.fragments.EditAddressFragment;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public abstract class ResortCheckInUIModule_ContributeEditAddressFragment {

    public interface EditAddressFragmentSubcomponent extends dagger.android.b<EditAddressFragment> {

        public interface Factory extends dagger.android.b.a<EditAddressFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ResortCheckInUIModule_ContributeEditAddressFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(EditAddressFragmentSubcomponent.Factory factory);
}
