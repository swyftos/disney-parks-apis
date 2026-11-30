package com.disney.wdpro.family_and_friends_ui.di;

import com.disney.wdpro.family_and_friends_ui.ui.fragment.AddFriendByQRCodeFragment;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public abstract class FriendsUIInjectorModule_ContributeAddFriendByQRCodeFragment {

    public interface AddFriendByQRCodeFragmentSubcomponent extends dagger.android.b<AddFriendByQRCodeFragment> {

        public interface Factory extends dagger.android.b.a<AddFriendByQRCodeFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private FriendsUIInjectorModule_ContributeAddFriendByQRCodeFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(AddFriendByQRCodeFragmentSubcomponent.Factory factory);
}
