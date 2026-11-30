package com.disney.hkdlprofile.di;

import cl0.b;
import com.disney.hkdlprofile.profile.views.ProfileViewQrCodeFragment;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public abstract class ProfileFragmentBuilderModule_ContributesProfileViewQrCodeFragment {

    public interface ProfileViewQrCodeFragmentSubcomponent extends b<ProfileViewQrCodeFragment> {

        public interface Factory extends b.a<ProfileViewQrCodeFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ProfileFragmentBuilderModule_ContributesProfileViewQrCodeFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ProfileViewQrCodeFragmentSubcomponent.Factory factory);
}
