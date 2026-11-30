package com.disney.wdpro.dinecheckin.di;

import android.content.Context;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.deeplink.a0;
import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInActivity;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInFlowEntryPoint;
import com.disney.wdpro.dinecheckin.walkup.WalkUpListActivity;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/dinecheckin/di/DineCheckInDeepLinkModule;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/deeplink/a0;", "provideDeepLinkNavigationProvider", "(Landroid/content/Context;)Lcom/disney/wdpro/commons/deeplink/a0;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DineCheckInDeepLinkModule {
    public static final int $stable = 0;

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDeepLinkNavigationProvider$lambda$0(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return DinePreCheckInActivity.Companion.newNavigationEntry$default(DinePreCheckInActivity.INSTANCE, context, uri.getQueryParameter(CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID), null, CheckInFlowEntryPoint.PUSH_NOTIFICATION, null, 16, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDeepLinkNavigationProvider$lambda$1(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return DinePreCheckInActivity.INSTANCE.newNavigationEntry(context, null, uri.getQueryParameter(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID), CheckInFlowEntryPoint.QR_CODE, uri.getQueryParameter(CheckInConstantsKt.DEEP_LINK_PARAMETER_VERSION));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDeepLinkNavigationProvider$lambda$2(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return DinePreCheckInActivity.Companion.newNavigationEntry$default(DinePreCheckInActivity.INSTANCE, context, null, uri.getQueryParameter(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID), CheckInFlowEntryPoint.MOBILE_APP, null, 16, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDeepLinkNavigationProvider$lambda$3(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        int i = 0;
        try {
            String queryParameter = uri.getQueryParameter("partySize");
            if (queryParameter != null) {
                i = Integer.parseInt(queryParameter);
            }
        } catch (NumberFormatException unused) {
        }
        return WalkUpListActivity.Companion.newNavigationEntry$default(WalkUpListActivity.INSTANCE, context, null, Integer.valueOf(i), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDeepLinkNavigationProvider$lambda$4(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String queryParameter = uri.getQueryParameter(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
        if (queryParameter == null) {
            queryParameter = "";
        }
        String queryParameter2 = uri.getQueryParameter(CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER);
        return WalkUpListActivity.INSTANCE.newNavigationEntry(context, queryParameter, queryParameter2 != null ? queryParameter2 : "", uri.getQueryParameter(CheckInConstantsKt.DEEP_LINK_COMPLETION_DEEP_LINK));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDeepLinkNavigationProvider$lambda$5(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String queryParameter = uri.getQueryParameter(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
        if (queryParameter == null) {
            queryParameter = "";
        }
        String str = queryParameter;
        int i = 0;
        try {
            String queryParameter2 = uri.getQueryParameter("partySize");
            if (queryParameter2 != null) {
                i = Integer.parseInt(queryParameter2);
            }
        } catch (NumberFormatException unused) {
        }
        return WalkUpListActivity.INSTANCE.newNavigationEntry(context, str, Integer.valueOf(i), null, uri.getQueryParameter(CheckInConstantsKt.DEEP_LINK_COMPLETION_DEEP_LINK), WalkUpListActivity.WaitTimeEntryPoint.DEEP_LINK);
    }

    @NotNull
    public final a0 provideDeepLinkNavigationProvider(@NotNull final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        com.disney.wdpro.commons.deeplink.b bVar = new com.disney.wdpro.commons.deeplink.b();
        bVar.register(CheckInConstantsKt.DEEP_LINK_RESERVATION_CHECK_IN, new Function1() { // from class: com.disney.wdpro.dinecheckin.di.a
            public final Object invoke(Object obj) {
                return DineCheckInDeepLinkModule.provideDeepLinkNavigationProvider$lambda$0(context, (Uri) obj);
            }
        });
        bVar.register(CheckInConstantsKt.DEEP_LINK_PODIUM, new Function1() { // from class: com.disney.wdpro.dinecheckin.di.b
            public final Object invoke(Object obj) {
                return DineCheckInDeepLinkModule.provideDeepLinkNavigationProvider$lambda$1(context, (Uri) obj);
            }
        });
        bVar.register(CheckInConstantsKt.DEEP_LINK_DASHBOARD_CHECK_IN, new Function1() { // from class: com.disney.wdpro.dinecheckin.di.c
            public final Object invoke(Object obj) {
                return DineCheckInDeepLinkModule.provideDeepLinkNavigationProvider$lambda$2(context, (Uri) obj);
            }
        });
        bVar.register(CheckInConstantsKt.DEEP_LINK_RESERVATION_WALK_UP_LIST, new Function1() { // from class: com.disney.wdpro.dinecheckin.di.d
            public final Object invoke(Object obj) {
                return DineCheckInDeepLinkModule.provideDeepLinkNavigationProvider$lambda$3(context, (Uri) obj);
            }
        });
        bVar.register(CheckInConstantsKt.DEEP_LINK_RESERVATION_WALK_UP_CANCEL, new Function1() { // from class: com.disney.wdpro.dinecheckin.di.e
            public final Object invoke(Object obj) {
                return DineCheckInDeepLinkModule.provideDeepLinkNavigationProvider$lambda$4(context, (Uri) obj);
            }
        });
        bVar.register(CheckInConstantsKt.DEEP_LINK_WALK_UP_WAIT_TIME, new Function1() { // from class: com.disney.wdpro.dinecheckin.di.f
            public final Object invoke(Object obj) {
                return DineCheckInDeepLinkModule.provideDeepLinkNavigationProvider$lambda$5(context, (Uri) obj);
            }
        });
        return bVar;
    }
}
