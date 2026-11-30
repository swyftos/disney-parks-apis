package com.disney.hkdlprofile.di;

import cl0.b;
import com.disney.hkdlprofile.login.views.LoginFragment;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public abstract class ProfileFragmentBuilderModule_ContributesLoginFragment {

    public interface LoginFragmentSubcomponent extends b<LoginFragment> {

        public interface Factory extends b.a<LoginFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ProfileFragmentBuilderModule_ContributesLoginFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(LoginFragmentSubcomponent.Factory factory);
}
