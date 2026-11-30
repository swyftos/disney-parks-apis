package com.disney.wdpro.flutter.park.di;

import com.disney.wdpro.dash.couchbase.n;
import com.disney.wdpro.flutter.park.badging.NotificationCenterDocumentsChangeListener;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes4.dex */
public final class ParkFlutterLibModule_ProvideNotificationCenterDocumentsChangeListenerFactory implements e<n> {
    private final j<NotificationCenterDocumentsChangeListener> collectionChangeListenerProvider;
    private final ParkFlutterLibModule module;

    private ParkFlutterLibModule_ProvideNotificationCenterDocumentsChangeListenerFactory(ParkFlutterLibModule parkFlutterLibModule, j<NotificationCenterDocumentsChangeListener> jVar) {
        this.module = parkFlutterLibModule;
        this.collectionChangeListenerProvider = jVar;
    }

    public static ParkFlutterLibModule_ProvideNotificationCenterDocumentsChangeListenerFactory create(ParkFlutterLibModule parkFlutterLibModule, j<NotificationCenterDocumentsChangeListener> jVar) {
        return new ParkFlutterLibModule_ProvideNotificationCenterDocumentsChangeListenerFactory(parkFlutterLibModule, jVar);
    }

    public static n provideNotificationCenterDocumentsChangeListener(ParkFlutterLibModule parkFlutterLibModule, NotificationCenterDocumentsChangeListener notificationCenterDocumentsChangeListener) {
        return (n) i.e(parkFlutterLibModule.provideNotificationCenterDocumentsChangeListener(notificationCenterDocumentsChangeListener));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public n m161get() {
        return provideNotificationCenterDocumentsChangeListener(this.module, (NotificationCenterDocumentsChangeListener) this.collectionChangeListenerProvider.get());
    }
}
