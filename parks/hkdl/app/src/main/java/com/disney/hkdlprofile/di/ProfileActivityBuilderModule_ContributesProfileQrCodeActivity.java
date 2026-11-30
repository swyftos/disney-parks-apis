package com.disney.hkdlprofile.di;

import cl0.b;
import com.disney.hkdlprofile.profile.views.ProfileQrCodeActivity;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public abstract class ProfileActivityBuilderModule_ContributesProfileQrCodeActivity {

    public interface ProfileQrCodeActivitySubcomponent extends b<ProfileQrCodeActivity> {

        public interface Factory extends b.a<ProfileQrCodeActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ProfileActivityBuilderModule_ContributesProfileQrCodeActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ProfileQrCodeActivitySubcomponent.Factory factory);
}
