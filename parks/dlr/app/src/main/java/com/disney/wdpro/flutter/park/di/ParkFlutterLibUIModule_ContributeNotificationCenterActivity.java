package com.disney.wdpro.flutter.park.di;

import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public abstract class ParkFlutterLibUIModule_ContributeNotificationCenterActivity {

    public interface NotificationCenterActivitySubcomponent extends dagger.android.b<NotificationCenterActivity> {

        public interface Factory extends dagger.android.b.a<NotificationCenterActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ParkFlutterLibUIModule_ContributeNotificationCenterActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(NotificationCenterActivitySubcomponent.Factory factory);
}
