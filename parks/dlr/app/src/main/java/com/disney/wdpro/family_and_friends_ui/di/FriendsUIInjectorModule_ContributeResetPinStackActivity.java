package com.disney.wdpro.family_and_friends_ui.di;

import com.disney.wdpro.family_and_friends_ui.ui.fragment.ResetPinStackActivity;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public abstract class FriendsUIInjectorModule_ContributeResetPinStackActivity {

    public interface ResetPinStackActivitySubcomponent extends dagger.android.b<ResetPinStackActivity> {

        public interface Factory extends dagger.android.b.a<ResetPinStackActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private FriendsUIInjectorModule_ContributeResetPinStackActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(ResetPinStackActivitySubcomponent.Factory factory);
}
