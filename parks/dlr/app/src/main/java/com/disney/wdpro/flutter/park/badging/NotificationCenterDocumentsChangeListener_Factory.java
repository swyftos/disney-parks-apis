package com.disney.wdpro.flutter.park.badging;

import com.disney.wdpro.dash.util.d;
import javax.inject.Provider;
import kotlinx.coroutines.l0;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class NotificationCenterDocumentsChangeListener_Factory implements e<NotificationCenterDocumentsChangeListener> {
    private final j<d> cbAuthStorageProvider;
    private final j<l0> coroutineDispatcherProvider;
    private final j<NotificationCenterBadgeManager> notificationCenterBadgeManagerProvider;

    private NotificationCenterDocumentsChangeListener_Factory(j<NotificationCenterBadgeManager> jVar, j<d> jVar2, j<l0> jVar3) {
        this.notificationCenterBadgeManagerProvider = jVar;
        this.cbAuthStorageProvider = jVar2;
        this.coroutineDispatcherProvider = jVar3;
    }

    public static NotificationCenterDocumentsChangeListener_Factory create(j<NotificationCenterBadgeManager> jVar, j<d> jVar2, j<l0> jVar3) {
        return new NotificationCenterDocumentsChangeListener_Factory(jVar, jVar2, jVar3);
    }

    public static NotificationCenterDocumentsChangeListener newInstance(Provider<NotificationCenterBadgeManager> provider, Provider<d> provider2, l0 l0Var) {
        return new NotificationCenterDocumentsChangeListener(provider, provider2, l0Var);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NotificationCenterDocumentsChangeListener m154get() {
        return newInstance(this.notificationCenterBadgeManagerProvider, this.cbAuthStorageProvider, (l0) this.coroutineDispatcherProvider.get());
    }
}
