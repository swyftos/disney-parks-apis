package com.disney.wdpro.family_and_friends_ui.di;

import com.disney.wdpro.family_and_friends_ui.ui.fragment.ResetPinGuestPickerFragment;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public abstract class FriendsUIInjectorModule_ContributeResetPinGuestPickerFragment {

    public interface ResetPinGuestPickerFragmentSubcomponent extends dagger.android.b<ResetPinGuestPickerFragment> {

        public interface Factory extends dagger.android.b.a<ResetPinGuestPickerFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private FriendsUIInjectorModule_ContributeResetPinGuestPickerFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(ResetPinGuestPickerFragmentSubcomponent.Factory factory);
}
