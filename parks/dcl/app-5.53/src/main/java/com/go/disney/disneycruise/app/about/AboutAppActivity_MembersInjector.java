package com.go.disney.disneycruise.app.about;

import androidx.fragment.app.Fragment;
import dagger.MembersInjector;
import javax.inject.Named;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AboutAppActivity_MembersInjector implements MembersInjector<AboutAppActivity> {
    @Named("PrivacyFragment")
    public static void injectPrivacyFragment(AboutAppActivity aboutAppActivity, Fragment fragment) {
        aboutAppActivity.privacyFragment = fragment;
    }

    @Named("HelpFragment")
    public static void injectHelpFragment(AboutAppActivity aboutAppActivity, Fragment fragment) {
        aboutAppActivity.helpFragment = fragment;
    }
}
