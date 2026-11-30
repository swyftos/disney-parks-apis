package com.disney.wdpro.family_and_friends_ui.di;

import com.disney.wdpro.family_and_friends_ui.ui.fragment.ResetPinSwipeActivity;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public abstract class FriendsUIInjectorModule_ContributeResetPinSwipeActivity {

    public interface ResetPinSwipeActivitySubcomponent extends dagger.android.b<ResetPinSwipeActivity> {

        public interface Factory extends dagger.android.b.a<ResetPinSwipeActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private FriendsUIInjectorModule_ContributeResetPinSwipeActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(ResetPinSwipeActivitySubcomponent.Factory factory);
}
