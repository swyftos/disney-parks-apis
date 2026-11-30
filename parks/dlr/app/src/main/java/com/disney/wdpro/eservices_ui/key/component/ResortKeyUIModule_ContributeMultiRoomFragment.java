package com.disney.wdpro.eservices_ui.key.component;

import com.disney.wdpro.eservices_ui.key.ui.fragments.MultiRoomFragment;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public abstract class ResortKeyUIModule_ContributeMultiRoomFragment {

    public interface MultiRoomFragmentSubcomponent extends dagger.android.b<MultiRoomFragment> {

        public interface Factory extends dagger.android.b.a<MultiRoomFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ResortKeyUIModule_ContributeMultiRoomFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(MultiRoomFragmentSubcomponent.Factory factory);
}
