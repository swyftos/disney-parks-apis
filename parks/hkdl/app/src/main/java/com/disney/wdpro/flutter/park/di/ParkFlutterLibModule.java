package com.disney.wdpro.flutter.park.di;

import com.disney.wdpro.commons.deeplink.x;
import com.disney.wdpro.dash.dash_secure.DashSecureConfig;
import com.disney.wdpro.flutter.park.badging.NotificationCenterBadgeManager;
import com.disney.wdpro.flutter.park.badging.NotificationCenterBadgeManagerImpl;
import com.disney.wdpro.flutter.park.badging.NotificationCenterDocumentsChangeListener;
import com.disney.wdpro.flutter.park.dao.CBNotificationsDAO;
import com.disney.wdpro.flutter.park.models.MessageStateDTO;
import com.disney.wdpro.flutter.park.models.NotificationDTO;
import com.disney.wdpro.flutter.park.models.NotificationListingDTO;
import hp.h;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kp.d;
import ln0.i;
import ln0.m;
import ln0.n;
import ln0.w;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rJ7\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\b\b\u0001\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J7\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00162\b\b\u0001\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u001b\u0010\u0019J7\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00162\b\b\u0001\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u001d\u0010\u0019J\u0019\u0010 \u001a\u00020\u001f2\b\b\u0001\u0010\u001e\u001a\u00020\u000eH\u0007¢\u0006\u0004\b \u0010!J\u0017\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/disney/wdpro/flutter/park/di/ParkFlutterLibModule;", "", "<init>", "()V", "Lcom/disney/wdpro/flutter/park/di/ParkFlutterLibDeeplinkProvider;", "provider", "Lcom/disney/wdpro/commons/deeplink/x;", "provideFlutterEntryPointDeeplinks", "(Lcom/disney/wdpro/flutter/park/di/ParkFlutterLibDeeplinkProvider;)Lcom/disney/wdpro/commons/deeplink/x;", "Lcom/disney/wdpro/flutter/park/badging/NotificationCenterDocumentsChangeListener;", "collectionChangeListener", "Lep/n;", "provideNotificationCenterDocumentsChangeListener", "(Lcom/disney/wdpro/flutter/park/badging/NotificationCenterDocumentsChangeListener;)Lep/n;", "Lep/w;", "publicDB", "Lep/m;", "dbManager", "Lcom/disney/wdpro/dash/dash_secure/b;", "dashSecureConfig", "Lkp/d;", "cbAuthStorage", "Lhp/h;", "Lcom/disney/wdpro/flutter/park/models/NotificationListingDTO;", "provideNotificationListingPrivateDao", "(Lep/w;Lep/m;Lcom/disney/wdpro/dash/dash_secure/b;Lkp/d;)Lhp/h;", "Lcom/disney/wdpro/flutter/park/models/NotificationDTO;", "providePrivateNotificationDao", "Lcom/disney/wdpro/flutter/park/models/MessageStateDTO;", "provideMessageStateDao", "finderDB", "Lcom/disney/wdpro/flutter/park/dao/CBNotificationsDAO;", "provideNotificationsDao", "(Lep/w;)Lcom/disney/wdpro/flutter/park/dao/CBNotificationsDAO;", "Lcom/disney/wdpro/flutter/park/badging/NotificationCenterBadgeManagerImpl;", "notificationCenterBadgeManager", "Lcom/disney/wdpro/flutter/park/badging/NotificationCenterBadgeManager;", "provideNotificationCenterBadgeManager", "(Lcom/disney/wdpro/flutter/park/badging/NotificationCenterBadgeManagerImpl;)Lcom/disney/wdpro/flutter/park/badging/NotificationCenterBadgeManager;", "Companion", "flutter-park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ParkFlutterLibModule {
    public static final String EMPTY_VAL = "";
    public static final String NOTIFICATIONS_DOC_ID = "notifications";

    @Singleton
    public final x provideFlutterEntryPointDeeplinks(ParkFlutterLibDeeplinkProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return provider;
    }

    @Singleton
    public final h<MessageStateDTO> provideMessageStateDao(@Named("finderDB") w publicDB, m dbManager, DashSecureConfig dashSecureConfig, d cbAuthStorage) {
        Intrinsics.checkNotNullParameter(publicDB, "publicDB");
        Intrinsics.checkNotNullParameter(dbManager, "dbManager");
        Intrinsics.checkNotNullParameter(dashSecureConfig, "dashSecureConfig");
        Intrinsics.checkNotNullParameter(cbAuthStorage, "cbAuthStorage");
        i iVarF = publicDB.F(i.a.USERDATA);
        Intrinsics.checkNotNullExpressionValue(iVarF, "getCBChannelByName(...)");
        return new h<>("", iVarF, MessageStateDTO.class, dbManager, dashSecureConfig, null, cbAuthStorage);
    }

    @Singleton
    public final NotificationCenterBadgeManager provideNotificationCenterBadgeManager(NotificationCenterBadgeManagerImpl notificationCenterBadgeManager) {
        Intrinsics.checkNotNullParameter(notificationCenterBadgeManager, "notificationCenterBadgeManager");
        return notificationCenterBadgeManager;
    }

    @Singleton
    public final n provideNotificationCenterDocumentsChangeListener(NotificationCenterDocumentsChangeListener collectionChangeListener) {
        Intrinsics.checkNotNullParameter(collectionChangeListener, "collectionChangeListener");
        return collectionChangeListener;
    }

    @Singleton
    public final h<NotificationListingDTO> provideNotificationListingPrivateDao(@Named("finderDB") w publicDB, m dbManager, DashSecureConfig dashSecureConfig, d cbAuthStorage) {
        Intrinsics.checkNotNullParameter(publicDB, "publicDB");
        Intrinsics.checkNotNullParameter(dbManager, "dbManager");
        Intrinsics.checkNotNullParameter(dashSecureConfig, "dashSecureConfig");
        Intrinsics.checkNotNullParameter(cbAuthStorage, "cbAuthStorage");
        i iVarF = publicDB.F(i.a.DASH_SECURE);
        Intrinsics.checkNotNullExpressionValue(iVarF, "getCBChannelByName(...)");
        return new h<>("notifications", iVarF, NotificationListingDTO.class, dbManager, dashSecureConfig, null, cbAuthStorage);
    }

    @Singleton
    public final CBNotificationsDAO provideNotificationsDao(@Named("finderDB") w finderDB) {
        Intrinsics.checkNotNullParameter(finderDB, "finderDB");
        i iVarF = finderDB.F(i.a.NOTIFICATION_CENTER);
        Intrinsics.checkNotNullExpressionValue(iVarF, "getCBChannelByName(...)");
        return new CBNotificationsDAO(finderDB, iVarF);
    }

    @Singleton
    public final h<NotificationDTO> providePrivateNotificationDao(@Named("finderDB") w publicDB, m dbManager, DashSecureConfig dashSecureConfig, d cbAuthStorage) {
        Intrinsics.checkNotNullParameter(publicDB, "publicDB");
        Intrinsics.checkNotNullParameter(dbManager, "dbManager");
        Intrinsics.checkNotNullParameter(dashSecureConfig, "dashSecureConfig");
        Intrinsics.checkNotNullParameter(cbAuthStorage, "cbAuthStorage");
        i iVarF = publicDB.F(i.a.DASH_SECURE);
        Intrinsics.checkNotNullExpressionValue(iVarF, "getCBChannelByName(...)");
        return new h<>("notifications", iVarF, NotificationDTO.class, dbManager, dashSecureConfig, null, cbAuthStorage);
    }
}
