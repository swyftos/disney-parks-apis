package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.profile_ui.avatar_selector.presentation.view.AvatarSelectorFragment;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public abstract class ProfileUIInjectorModule_ContributeAvatarSelectorFragment {

    public interface AvatarSelectorFragmentSubcomponent extends dagger.android.b<AvatarSelectorFragment> {

        public interface Factory extends dagger.android.b.a<AvatarSelectorFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ProfileUIInjectorModule_ContributeAvatarSelectorFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(AvatarSelectorFragmentSubcomponent.Factory factory);
}
