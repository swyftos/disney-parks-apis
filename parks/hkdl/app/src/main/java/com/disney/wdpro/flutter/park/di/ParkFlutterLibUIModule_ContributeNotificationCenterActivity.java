package com.disney.wdpro.flutter.park.di;

import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public abstract class ParkFlutterLibUIModule_ContributeNotificationCenterActivity {

    public interface NotificationCenterActivitySubcomponent extends cl0.b<NotificationCenterActivity> {

        public interface Factory extends cl0.b.a<NotificationCenterActivity> {
            /* synthetic */ cl0.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ParkFlutterLibUIModule_ContributeNotificationCenterActivity() {
    }

    abstract cl0.b.a<?> bindAndroidInjectorFactory(NotificationCenterActivitySubcomponent.Factory factory);
}
