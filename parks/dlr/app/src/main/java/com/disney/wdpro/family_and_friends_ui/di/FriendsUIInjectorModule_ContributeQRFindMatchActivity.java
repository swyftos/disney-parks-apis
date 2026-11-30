package com.disney.wdpro.family_and_friends_ui.di;

import com.disney.wdpro.family_and_friends_ui.ui.activity.QRFindMatchActivity;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public abstract class FriendsUIInjectorModule_ContributeQRFindMatchActivity {

    public interface QRFindMatchActivitySubcomponent extends dagger.android.b<QRFindMatchActivity> {

        public interface Factory extends dagger.android.b.a<QRFindMatchActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private FriendsUIInjectorModule_ContributeQRFindMatchActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(QRFindMatchActivitySubcomponent.Factory factory);
}
