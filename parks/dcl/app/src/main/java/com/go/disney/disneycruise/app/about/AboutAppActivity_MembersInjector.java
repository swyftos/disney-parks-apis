package com.go.disney.disneycruise.app.about;

import androidx.fragment.app.Fragment;
import dagger.MembersInjector;
import javax.inject.Named;

/* JADX INFO: loaded from: classes5.dex */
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
