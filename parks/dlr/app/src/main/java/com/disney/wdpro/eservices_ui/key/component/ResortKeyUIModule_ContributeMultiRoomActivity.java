package com.disney.wdpro.eservices_ui.key.component;

import com.disney.wdpro.eservices_ui.key.ui.activities.MultiRoomActivity;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public abstract class ResortKeyUIModule_ContributeMultiRoomActivity {

    public interface MultiRoomActivitySubcomponent extends dagger.android.b<MultiRoomActivity> {

        public interface Factory extends dagger.android.b.a<MultiRoomActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ResortKeyUIModule_ContributeMultiRoomActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(MultiRoomActivitySubcomponent.Factory factory);
}
