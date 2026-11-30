package com.disney.wdpro.flutter.park.di;

import com.disney.wdpro.flutter.park.fragments.NotificationCenterFragment;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public abstract class ParkFlutterLibUIModule_ContributesNotificationCenterFragment {

    public interface NotificationCenterFragmentSubcomponent extends cl0.b<NotificationCenterFragment> {

        public interface Factory extends cl0.b.a<NotificationCenterFragment> {
            /* synthetic */ cl0.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ParkFlutterLibUIModule_ContributesNotificationCenterFragment() {
    }

    abstract cl0.b.a<?> bindAndroidInjectorFactory(NotificationCenterFragmentSubcomponent.Factory factory);
}
