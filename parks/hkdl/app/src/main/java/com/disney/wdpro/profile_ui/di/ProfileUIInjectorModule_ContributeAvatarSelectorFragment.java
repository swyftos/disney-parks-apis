package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.profile_ui.avatar_selector.presentation.view.AvatarSelectorFragment;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public abstract class ProfileUIInjectorModule_ContributeAvatarSelectorFragment {

    public interface AvatarSelectorFragmentSubcomponent extends cl0.b<AvatarSelectorFragment> {

        public interface Factory extends cl0.b.a<AvatarSelectorFragment> {
            /* synthetic */ cl0.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ProfileUIInjectorModule_ContributeAvatarSelectorFragment() {
    }

    abstract cl0.b.a<?> bindAndroidInjectorFactory(AvatarSelectorFragmentSubcomponent.Factory factory);
}
