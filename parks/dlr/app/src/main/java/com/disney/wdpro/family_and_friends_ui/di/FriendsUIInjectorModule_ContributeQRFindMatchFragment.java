package com.disney.wdpro.family_and_friends_ui.di;

import com.disney.wdpro.family_and_friends_ui.ui.fragment.QRFindMatchFragment;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public abstract class FriendsUIInjectorModule_ContributeQRFindMatchFragment {

    public interface QRFindMatchFragmentSubcomponent extends dagger.android.b<QRFindMatchFragment> {

        public interface Factory extends dagger.android.b.a<QRFindMatchFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private FriendsUIInjectorModule_ContributeQRFindMatchFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(QRFindMatchFragmentSubcomponent.Factory factory);
}
