package com.disney.wdpro.eservices_ui.olci.component;

import com.disney.wdpro.eservices_ui.olci.ui.fragments.EditArrivalFragment;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public abstract class ResortCheckInUIModule_ContributeEditArrivalFragment {

    public interface EditArrivalFragmentSubcomponent extends dagger.android.b<EditArrivalFragment> {

        public interface Factory extends dagger.android.b.a<EditArrivalFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ResortCheckInUIModule_ContributeEditArrivalFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(EditArrivalFragmentSubcomponent.Factory factory);
}
