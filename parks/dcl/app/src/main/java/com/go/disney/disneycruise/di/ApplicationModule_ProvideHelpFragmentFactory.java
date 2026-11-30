package com.go.disney.disneycruise.di;

import androidx.fragment.app.Fragment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class ApplicationModule_ProvideHelpFragmentFactory implements Factory<Fragment> {
    public static Fragment provideHelpFragment(ApplicationModule applicationModule) {
        return (Fragment) Preconditions.checkNotNullFromProvides(applicationModule.provideHelpFragment());
    }
}
