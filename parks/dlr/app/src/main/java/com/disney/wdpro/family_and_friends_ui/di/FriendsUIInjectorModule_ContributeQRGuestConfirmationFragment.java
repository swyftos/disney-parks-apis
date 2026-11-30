package com.disney.wdpro.family_and_friends_ui.di;

import com.disney.wdpro.family_and_friends_ui.ui.fragment.QRGuestConfirmationFragment;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public abstract class FriendsUIInjectorModule_ContributeQRGuestConfirmationFragment {

    public interface QRGuestConfirmationFragmentSubcomponent extends dagger.android.b<QRGuestConfirmationFragment> {

        public interface Factory extends dagger.android.b.a<QRGuestConfirmationFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private FriendsUIInjectorModule_ContributeQRGuestConfirmationFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(QRGuestConfirmationFragmentSubcomponent.Factory factory);
}
