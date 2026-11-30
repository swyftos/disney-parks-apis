package com.disney.wdpro.flutter.park.di;

import com.disney.wdpro.commons.deeplink.a0;
import com.disney.wdpro.dash.couchbase.m;
import com.disney.wdpro.dash.couchbase.n;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dash.dao.i;
import com.disney.wdpro.dash.dash_secure.e;
import com.disney.wdpro.dash.util.d;
import com.disney.wdpro.flutter.park.badging.NotificationCenterBadgeManager;
import com.disney.wdpro.flutter.park.badging.NotificationCenterBadgeManagerImpl;
import com.disney.wdpro.flutter.park.badging.NotificationCenterDocumentsChangeListener;
import com.disney.wdpro.flutter.park.dao.CBNotificationsDAO;
import com.disney.wdpro.flutter.park.models.MessageStateDTO;
import com.disney.wdpro.flutter.park.models.NotificationDTO;
import com.disney.wdpro.flutter.park.models.NotificationListingDTO;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rJ7\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\b\b\u0001\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J7\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00162\b\b\u0001\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u001b\u0010\u0019J7\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00162\b\b\u0001\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u001d\u0010\u0019J\u0019\u0010 \u001a\u00020\u001f2\b\b\u0001\u0010\u001e\u001a\u00020\u000eH\u0007¢\u0006\u0004\b \u0010!J\u0017\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/disney/wdpro/flutter/park/di/ParkFlutterLibModule;", "", "<init>", "()V", "Lcom/disney/wdpro/flutter/park/di/ParkFlutterLibDeeplinkProvider;", "provider", "Lcom/disney/wdpro/commons/deeplink/a0;", "provideFlutterEntryPointDeeplinks", "(Lcom/disney/wdpro/flutter/park/di/ParkFlutterLibDeeplinkProvider;)Lcom/disney/wdpro/commons/deeplink/a0;", "Lcom/disney/wdpro/flutter/park/badging/NotificationCenterDocumentsChangeListener;", "collectionChangeListener", "Lcom/disney/wdpro/dash/couchbase/n;", "provideNotificationCenterDocumentsChangeListener", "(Lcom/disney/wdpro/flutter/park/badging/NotificationCenterDocumentsChangeListener;)Lcom/disney/wdpro/dash/couchbase/n;", "Lcom/disney/wdpro/dash/couchbase/w;", "publicDB", "Lcom/disney/wdpro/dash/couchbase/m;", "dbManager", "Lcom/disney/wdpro/dash/dash_secure/e;", "dashSecureConfig", "Lcom/disney/wdpro/dash/util/d;", "cbAuthStorage", "Lcom/disney/wdpro/dash/dao/i;", "Lcom/disney/wdpro/flutter/park/models/NotificationListingDTO;", "provideNotificationListingPrivateDao", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/m;Lcom/disney/wdpro/dash/dash_secure/e;Lcom/disney/wdpro/dash/util/d;)Lcom/disney/wdpro/dash/dao/i;", "Lcom/disney/wdpro/flutter/park/models/NotificationDTO;", "providePrivateNotificationDao", "Lcom/disney/wdpro/flutter/park/models/MessageStateDTO;", "provideMessageStateDao", "finderDB", "Lcom/disney/wdpro/flutter/park/dao/CBNotificationsDAO;", "provideNotificationsDao", "(Lcom/disney/wdpro/dash/couchbase/w;)Lcom/disney/wdpro/flutter/park/dao/CBNotificationsDAO;", "Lcom/disney/wdpro/flutter/park/badging/NotificationCenterBadgeManagerImpl;", "notificationCenterBadgeManager", "Lcom/disney/wdpro/flutter/park/badging/NotificationCenterBadgeManager;", "provideNotificationCenterBadgeManager", "(Lcom/disney/wdpro/flutter/park/badging/NotificationCenterBadgeManagerImpl;)Lcom/disney/wdpro/flutter/park/badging/NotificationCenterBadgeManager;", "Companion", "flutter-park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ParkFlutterLibModule {

    @NotNull
    public static final String EMPTY_VAL = "";

    @NotNull
    public static final String NOTIFICATIONS_DOC_ID = "notifications";

    @Singleton
    @NotNull
    public final a0 provideFlutterEntryPointDeeplinks(@NotNull ParkFlutterLibDeeplinkProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return provider;
    }

    @Singleton
    @NotNull
    public final i<MessageStateDTO> provideMessageStateDao(@Named("finderDB") @NotNull w publicDB, @NotNull m dbManager, @NotNull e dashSecureConfig, @NotNull d cbAuthStorage) {
        Intrinsics.checkNotNullParameter(publicDB, "publicDB");
        Intrinsics.checkNotNullParameter(dbManager, "dbManager");
        Intrinsics.checkNotNullParameter(dashSecureConfig, "dashSecureConfig");
        Intrinsics.checkNotNullParameter(cbAuthStorage, "cbAuthStorage");
        com.disney.wdpro.dash.couchbase.i iVarF = publicDB.F(com.disney.wdpro.dash.couchbase.i.a.USERDATA);
        Intrinsics.checkNotNullExpressionValue(iVarF, "getCBChannelByName(...)");
        return new i<>("", iVarF, MessageStateDTO.class, dbManager, dashSecureConfig, (Function2) null, cbAuthStorage);
    }

    @Singleton
    @NotNull
    public final NotificationCenterBadgeManager provideNotificationCenterBadgeManager(@NotNull NotificationCenterBadgeManagerImpl notificationCenterBadgeManager) {
        Intrinsics.checkNotNullParameter(notificationCenterBadgeManager, "notificationCenterBadgeManager");
        return notificationCenterBadgeManager;
    }

    @Singleton
    @NotNull
    public final n provideNotificationCenterDocumentsChangeListener(@NotNull NotificationCenterDocumentsChangeListener collectionChangeListener) {
        Intrinsics.checkNotNullParameter(collectionChangeListener, "collectionChangeListener");
        return collectionChangeListener;
    }

    @Singleton
    @NotNull
    public final i<NotificationListingDTO> provideNotificationListingPrivateDao(@Named("finderDB") @NotNull w publicDB, @NotNull m dbManager, @NotNull e dashSecureConfig, @NotNull d cbAuthStorage) {
        Intrinsics.checkNotNullParameter(publicDB, "publicDB");
        Intrinsics.checkNotNullParameter(dbManager, "dbManager");
        Intrinsics.checkNotNullParameter(dashSecureConfig, "dashSecureConfig");
        Intrinsics.checkNotNullParameter(cbAuthStorage, "cbAuthStorage");
        com.disney.wdpro.dash.couchbase.i iVarF = publicDB.F(com.disney.wdpro.dash.couchbase.i.a.DASH_SECURE);
        Intrinsics.checkNotNullExpressionValue(iVarF, "getCBChannelByName(...)");
        return new i<>("notifications", iVarF, NotificationListingDTO.class, dbManager, dashSecureConfig, (Function2) null, cbAuthStorage);
    }

    @Singleton
    @NotNull
    public final CBNotificationsDAO provideNotificationsDao(@Named("finderDB") @NotNull w finderDB) {
        Intrinsics.checkNotNullParameter(finderDB, "finderDB");
        com.disney.wdpro.dash.couchbase.i iVarF = finderDB.F(com.disney.wdpro.dash.couchbase.i.a.NOTIFICATION_CENTER);
        Intrinsics.checkNotNullExpressionValue(iVarF, "getCBChannelByName(...)");
        return new CBNotificationsDAO(finderDB, iVarF);
    }

    @Singleton
    @NotNull
    public final i<NotificationDTO> providePrivateNotificationDao(@Named("finderDB") @NotNull w publicDB, @NotNull m dbManager, @NotNull e dashSecureConfig, @NotNull d cbAuthStorage) {
        Intrinsics.checkNotNullParameter(publicDB, "publicDB");
        Intrinsics.checkNotNullParameter(dbManager, "dbManager");
        Intrinsics.checkNotNullParameter(dashSecureConfig, "dashSecureConfig");
        Intrinsics.checkNotNullParameter(cbAuthStorage, "cbAuthStorage");
        com.disney.wdpro.dash.couchbase.i iVarF = publicDB.F(com.disney.wdpro.dash.couchbase.i.a.DASH_SECURE);
        Intrinsics.checkNotNullExpressionValue(iVarF, "getCBChannelByName(...)");
        return new i<>("notifications", iVarF, NotificationDTO.class, dbManager, dashSecureConfig, (Function2) null, cbAuthStorage);
    }
}
