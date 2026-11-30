package com.disney.wdpro.family_and_friends_ui.di;

import com.disney.wdpro.family_and_friends_ui.ui.activity.AddGuestActivity;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public abstract class FriendsUIInjectorModule_ContributeAddGuestActivity {

    public interface AddGuestActivitySubcomponent extends dagger.android.b<AddGuestActivity> {

        public interface Factory extends dagger.android.b.a<AddGuestActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private FriendsUIInjectorModule_ContributeAddGuestActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(AddGuestActivitySubcomponent.Factory factory);
}
