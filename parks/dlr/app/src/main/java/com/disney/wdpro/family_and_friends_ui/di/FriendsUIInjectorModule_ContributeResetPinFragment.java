package com.disney.wdpro.family_and_friends_ui.di;

import com.disney.wdpro.family_and_friends_ui.ui.fragment.ResetPinFragment;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public abstract class FriendsUIInjectorModule_ContributeResetPinFragment {

    public interface ResetPinFragmentSubcomponent extends dagger.android.b<ResetPinFragment> {

        public interface Factory extends dagger.android.b.a<ResetPinFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private FriendsUIInjectorModule_ContributeResetPinFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(ResetPinFragmentSubcomponent.Factory factory);
}
