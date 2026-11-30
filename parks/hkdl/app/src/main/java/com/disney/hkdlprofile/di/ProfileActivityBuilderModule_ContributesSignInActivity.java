package com.disney.hkdlprofile.di;

import cl0.b;
import com.disney.hkdlprofile.login.views.SignInActivity;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public abstract class ProfileActivityBuilderModule_ContributesSignInActivity {

    public interface SignInActivitySubcomponent extends b<SignInActivity> {

        public interface Factory extends b.a<SignInActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ProfileActivityBuilderModule_ContributesSignInActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(SignInActivitySubcomponent.Factory factory);
}
