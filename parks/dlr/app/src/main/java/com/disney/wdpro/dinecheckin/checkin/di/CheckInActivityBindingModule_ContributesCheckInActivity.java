package com.disney.wdpro.dinecheckin.checkin.di;

import com.disney.wdpro.dinecheckin.checkin.CheckInActivity;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public abstract class CheckInActivityBindingModule_ContributesCheckInActivity {

    public interface CheckInActivitySubcomponent extends b<CheckInActivity> {

        public interface Factory extends b.a<CheckInActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CheckInActivityBindingModule_ContributesCheckInActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(CheckInActivitySubcomponent.Factory factory);
}
