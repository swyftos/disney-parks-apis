package com.disney.wdpro.flutter.park.badging;

import com.disney.wdpro.dash.dash_secure.k;
import com.disney.wdpro.flutter.park.dao.CBNotificationsDAO;
import com.disney.wdpro.flutter.park.models.MessageStateDTO;
import com.disney.wdpro.flutter.park.models.NotificationDTO;
import com.disney.wdpro.flutter.park.models.NotificationListingDTO;
import com.disney.wdpro.support.badging.i;
import kotlinx.coroutines.l0;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class NotificationCenterBadgeManagerImpl_Factory implements e<NotificationCenterBadgeManagerImpl> {
    private final j<i> badgeCounterRepositoryProvider;
    private final j<l0> coroutineDispatcherProvider;
    private final j<k> dashSecureManagerProvider;
    private final j<com.disney.wdpro.dash.dao.i<MessageStateDTO>> messageStateDaoProvider;
    private final j<CBNotificationsDAO> notificationsDaoProvider;
    private final j<com.disney.wdpro.dash.dao.i<NotificationDTO>> privateNotificationsDaoProvider;
    private final j<com.disney.wdpro.dash.dao.i<NotificationListingDTO>> userNotificationsDaoProvider;

    private NotificationCenterBadgeManagerImpl_Factory(j<com.disney.wdpro.dash.dao.i<NotificationListingDTO>> jVar, j<CBNotificationsDAO> jVar2, j<com.disney.wdpro.dash.dao.i<NotificationDTO>> jVar3, j<com.disney.wdpro.dash.dao.i<MessageStateDTO>> jVar4, j<i> jVar5, j<k> jVar6, j<l0> jVar7) {
        this.userNotificationsDaoProvider = jVar;
        this.notificationsDaoProvider = jVar2;
        this.privateNotificationsDaoProvider = jVar3;
        this.messageStateDaoProvider = jVar4;
        this.badgeCounterRepositoryProvider = jVar5;
        this.dashSecureManagerProvider = jVar6;
        this.coroutineDispatcherProvider = jVar7;
    }

    public static NotificationCenterBadgeManagerImpl_Factory create(j<com.disney.wdpro.dash.dao.i<NotificationListingDTO>> jVar, j<CBNotificationsDAO> jVar2, j<com.disney.wdpro.dash.dao.i<NotificationDTO>> jVar3, j<com.disney.wdpro.dash.dao.i<MessageStateDTO>> jVar4, j<i> jVar5, j<k> jVar6, j<l0> jVar7) {
        return new NotificationCenterBadgeManagerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static NotificationCenterBadgeManagerImpl newInstance(com.disney.wdpro.dash.dao.i<NotificationListingDTO> iVar, CBNotificationsDAO cBNotificationsDAO, com.disney.wdpro.dash.dao.i<NotificationDTO> iVar2, com.disney.wdpro.dash.dao.i<MessageStateDTO> iVar3, i iVar4, k kVar, l0 l0Var) {
        return new NotificationCenterBadgeManagerImpl(iVar, cBNotificationsDAO, iVar2, iVar3, iVar4, kVar, l0Var);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NotificationCenterBadgeManagerImpl m153get() {
        return newInstance((com.disney.wdpro.dash.dao.i) this.userNotificationsDaoProvider.get(), (CBNotificationsDAO) this.notificationsDaoProvider.get(), (com.disney.wdpro.dash.dao.i) this.privateNotificationsDaoProvider.get(), (com.disney.wdpro.dash.dao.i) this.messageStateDaoProvider.get(), (i) this.badgeCounterRepositoryProvider.get(), (k) this.dashSecureManagerProvider.get(), (l0) this.coroutineDispatcherProvider.get());
    }
}
