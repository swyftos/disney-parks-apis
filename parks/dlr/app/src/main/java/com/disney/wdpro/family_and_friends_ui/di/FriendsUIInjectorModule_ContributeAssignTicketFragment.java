package com.disney.wdpro.family_and_friends_ui.di;

import com.disney.wdpro.family_and_friends_ui.ui.fragment.AssignTicketFragment;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public abstract class FriendsUIInjectorModule_ContributeAssignTicketFragment {

    public interface AssignTicketFragmentSubcomponent extends dagger.android.b<AssignTicketFragment> {

        public interface Factory extends dagger.android.b.a<AssignTicketFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private FriendsUIInjectorModule_ContributeAssignTicketFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(AssignTicketFragmentSubcomponent.Factory factory);
}
