package com.disney.wdpro.flutter.park.di;

import com.disney.wdpro.flutter.park.badging.NotificationCenterBadgeManager;
import com.disney.wdpro.flutter.park.badging.NotificationCenterBadgeManagerImpl;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class ParkFlutterLibModule_ProvideNotificationCenterBadgeManagerFactory implements e<NotificationCenterBadgeManager> {
    private final ParkFlutterLibModule module;
    private final j<NotificationCenterBadgeManagerImpl> notificationCenterBadgeManagerProvider;

    private ParkFlutterLibModule_ProvideNotificationCenterBadgeManagerFactory(ParkFlutterLibModule parkFlutterLibModule, j<NotificationCenterBadgeManagerImpl> jVar) {
        this.module = parkFlutterLibModule;
        this.notificationCenterBadgeManagerProvider = jVar;
    }

    public static ParkFlutterLibModule_ProvideNotificationCenterBadgeManagerFactory create(ParkFlutterLibModule parkFlutterLibModule, j<NotificationCenterBadgeManagerImpl> jVar) {
        return new ParkFlutterLibModule_ProvideNotificationCenterBadgeManagerFactory(parkFlutterLibModule, jVar);
    }

    public static NotificationCenterBadgeManager provideNotificationCenterBadgeManager(ParkFlutterLibModule parkFlutterLibModule, NotificationCenterBadgeManagerImpl notificationCenterBadgeManagerImpl) {
        return (NotificationCenterBadgeManager) i.e(parkFlutterLibModule.provideNotificationCenterBadgeManager(notificationCenterBadgeManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NotificationCenterBadgeManager m267get() {
        return provideNotificationCenterBadgeManager(this.module, (NotificationCenterBadgeManagerImpl) this.notificationCenterBadgeManagerProvider.get());
    }
}
