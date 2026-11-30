package com.disney.wdpro.flutter.park.di;

import com.disney.wdpro.flutter.park.fragments.NotificationCenterFragment;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public abstract class ParkFlutterLibUIModule_ContributesNotificationCenterFragment {

    public interface NotificationCenterFragmentSubcomponent extends dagger.android.b<NotificationCenterFragment> {

        public interface Factory extends dagger.android.b.a<NotificationCenterFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ParkFlutterLibUIModule_ContributesNotificationCenterFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(NotificationCenterFragmentSubcomponent.Factory factory);
}
