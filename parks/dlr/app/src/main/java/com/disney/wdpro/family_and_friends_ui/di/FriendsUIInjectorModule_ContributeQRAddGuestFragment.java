package com.disney.wdpro.family_and_friends_ui.di;

import com.disney.wdpro.family_and_friends_ui.ui.fragment.QRAddGuestFragment;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public abstract class FriendsUIInjectorModule_ContributeQRAddGuestFragment {

    public interface QRAddGuestFragmentSubcomponent extends dagger.android.b<QRAddGuestFragment> {

        public interface Factory extends dagger.android.b.a<QRAddGuestFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private FriendsUIInjectorModule_ContributeQRAddGuestFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(QRAddGuestFragmentSubcomponent.Factory factory);
}
