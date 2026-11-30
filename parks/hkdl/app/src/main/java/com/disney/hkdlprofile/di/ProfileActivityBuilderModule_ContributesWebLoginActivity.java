package com.disney.hkdlprofile.di;

import cl0.b;
import com.disney.hkdlprofile.weblogin.WebLoginActivity;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public abstract class ProfileActivityBuilderModule_ContributesWebLoginActivity {

    public interface WebLoginActivitySubcomponent extends b<WebLoginActivity> {

        public interface Factory extends b.a<WebLoginActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ProfileActivityBuilderModule_ContributesWebLoginActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(WebLoginActivitySubcomponent.Factory factory);
}
