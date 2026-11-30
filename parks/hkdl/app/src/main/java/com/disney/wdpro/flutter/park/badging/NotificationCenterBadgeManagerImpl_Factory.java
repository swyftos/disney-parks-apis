package com.disney.wdpro.flutter.park.badging;

import com.disney.wdpro.flutter.park.dao.CBNotificationsDAO;
import com.disney.wdpro.flutter.park.models.MessageStateDTO;
import com.disney.wdpro.flutter.park.models.NotificationDTO;
import com.disney.wdpro.flutter.park.models.NotificationListingDTO;
import dl0.e;
import dl0.j;
import kotlinx.coroutines.l0;
import q70.h;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class NotificationCenterBadgeManagerImpl_Factory implements e<NotificationCenterBadgeManagerImpl> {
    private final j<h> badgeCounterRepositoryProvider;
    private final j<l0> coroutineDispatcherProvider;
    private final j<com.disney.wdpro.dash.dash_secure.h> dashSecureManagerProvider;
    private final j<hp.h<MessageStateDTO>> messageStateDaoProvider;
    private final j<CBNotificationsDAO> notificationsDaoProvider;
    private final j<hp.h<NotificationDTO>> privateNotificationsDaoProvider;
    private final j<hp.h<NotificationListingDTO>> userNotificationsDaoProvider;

    private NotificationCenterBadgeManagerImpl_Factory(j<hp.h<NotificationListingDTO>> jVar, j<CBNotificationsDAO> jVar2, j<hp.h<NotificationDTO>> jVar3, j<hp.h<MessageStateDTO>> jVar4, j<h> jVar5, j<com.disney.wdpro.dash.dash_secure.h> jVar6, j<l0> jVar7) {
        this.userNotificationsDaoProvider = jVar;
        this.notificationsDaoProvider = jVar2;
        this.privateNotificationsDaoProvider = jVar3;
        this.messageStateDaoProvider = jVar4;
        this.badgeCounterRepositoryProvider = jVar5;
        this.dashSecureManagerProvider = jVar6;
        this.coroutineDispatcherProvider = jVar7;
    }

    public static NotificationCenterBadgeManagerImpl_Factory create(j<hp.h<NotificationListingDTO>> jVar, j<CBNotificationsDAO> jVar2, j<hp.h<NotificationDTO>> jVar3, j<hp.h<MessageStateDTO>> jVar4, j<h> jVar5, j<com.disney.wdpro.dash.dash_secure.h> jVar6, j<l0> jVar7) {
        return new NotificationCenterBadgeManagerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static NotificationCenterBadgeManagerImpl newInstance(hp.h<NotificationListingDTO> hVar, CBNotificationsDAO cBNotificationsDAO, hp.h<NotificationDTO> hVar2, hp.h<MessageStateDTO> hVar3, h hVar4, com.disney.wdpro.dash.dash_secure.h hVar5, l0 l0Var) {
        return new NotificationCenterBadgeManagerImpl(hVar, cBNotificationsDAO, hVar2, hVar3, hVar4, hVar5, l0Var);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NotificationCenterBadgeManagerImpl m260get() {
        return newInstance((hp.h) this.userNotificationsDaoProvider.get(), (CBNotificationsDAO) this.notificationsDaoProvider.get(), (hp.h) this.privateNotificationsDaoProvider.get(), (hp.h) this.messageStateDaoProvider.get(), (h) this.badgeCounterRepositoryProvider.get(), (com.disney.wdpro.dash.dash_secure.h) this.dashSecureManagerProvider.get(), (l0) this.coroutineDispatcherProvider.get());
    }
}
