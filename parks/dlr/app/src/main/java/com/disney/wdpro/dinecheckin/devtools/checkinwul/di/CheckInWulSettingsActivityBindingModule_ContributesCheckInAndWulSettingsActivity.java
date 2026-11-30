package com.disney.wdpro.dinecheckin.devtools.checkinwul.di;

import com.disney.wdpro.dinecheckin.devtools.checkinwul.CheckInAndWulSettingsActivity;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public abstract class CheckInWulSettingsActivityBindingModule_ContributesCheckInAndWulSettingsActivity {

    public interface CheckInAndWulSettingsActivitySubcomponent extends b<CheckInAndWulSettingsActivity> {

        public interface Factory extends b.a<CheckInAndWulSettingsActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CheckInWulSettingsActivityBindingModule_ContributesCheckInAndWulSettingsActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(CheckInAndWulSettingsActivitySubcomponent.Factory factory);
}
