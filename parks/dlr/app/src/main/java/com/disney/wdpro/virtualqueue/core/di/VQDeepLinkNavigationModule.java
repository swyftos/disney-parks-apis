package com.disney.wdpro.virtualqueue.core.di;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.deeplink.a0;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.core.VirtualQueueFoundationActivity;
import com.disney.wdpro.virtualqueue.core.VirtualQueueStackActivity;
import com.disney.wdpro.virtualqueue.service.model.GetPositionsResponse;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/di/VQDeepLinkNavigationModule;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/deeplink/a0;", "provideDeepLinkNavigationProvider$virtual_queue_lib_release", "(Landroid/content/Context;)Lcom/disney/wdpro/commons/deeplink/a0;", "provideDeepLinkNavigationProvider", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class VQDeepLinkNavigationModule {
    public static final int $stable = 0;

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDeepLinkNavigationProvider$lambda$0(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String queryParameter = uri.getQueryParameter(VirtualQueueConstants.PARK_ID_PARAM);
        String queryParameter2 = uri.getQueryParameter(VirtualQueueConstants.QUEUE_ID_PARAM);
        String queryParameter3 = uri.getQueryParameter("completionDeepLink");
        String queryParameter4 = uri.getQueryParameter(VirtualQueueConstants.SUPPRESS_OVERVIEW_PARAM);
        Intent intentPutExtra = VirtualQueueStackActivity.INSTANCE.createIntent(context).putExtra(VirtualQueueConstants.FLOW_PARAM, VirtualQueueConstants.FLOW_JOIN_QUEUE).putExtra(VirtualQueueConstants.PARK_ID_PARAM, queryParameter).putExtra(VirtualQueueConstants.QUEUE_ID_PARAM, queryParameter2).putExtra("completionDeepLink", queryParameter3).putExtra(VirtualQueueConstants.SUPPRESS_OVERVIEW_PARAM, queryParameter4).putExtra("isAnonymous", uri.getQueryParameter("isAnonymous")).putExtra("isPlanningPartyPreselectionEnabled", Boolean.parseBoolean(uri.getQueryParameter("isPlanningPartyPreselectionEnabled")));
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        return new IntentNavigationEntry.b(intentPutExtra).withLoginCheck().v(VirtualQueueConstants.FLOW_JOIN_QUEUE_ERROR_REQUEST_CODE).m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDeepLinkNavigationProvider$lambda$1(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String queryParameter = uri.getQueryParameter(VirtualQueueConstants.POSITION_ID_HASH_PARAM);
        Intent intentPutExtra = VirtualQueueStackActivity.INSTANCE.createIntent(context).putExtra(VirtualQueueConstants.FLOW_PARAM, VirtualQueueConstants.FLOW_LEAVE_PARTY).putExtra(VirtualQueueConstants.POSITION_ID_HASH_PARAM, queryParameter).putExtra("completionDeepLink", uri.getQueryParameter("completionDeepLink"));
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        return new IntentNavigationEntry.b(intentPutExtra).withLoginCheck().m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDeepLinkNavigationProvider$lambda$2(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intent intentPutExtra = VirtualQueueStackActivity.INSTANCE.createIntent(context).putExtra(VirtualQueueConstants.FLOW_PARAM, VirtualQueueConstants.FLOW_REDEEM).putExtra(VirtualQueueConstants.POSITION_ID_HASH_PARAM, uri.getQueryParameter(VirtualQueueConstants.POSITION_ID_HASH_PARAM));
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        return new IntentNavigationEntry.b(intentPutExtra).withLoginCheck().m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDeepLinkNavigationProvider$lambda$3(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String queryParameter = uri.getQueryParameter(VirtualQueueConstants.POSITION_ID_HASH_PARAM);
        Intent intentPutExtra = VirtualQueueFoundationActivity.INSTANCE.createIntent(context).putExtra(VirtualQueueConstants.FLOW_PARAM, VirtualQueueConstants.FLOW_DETAIL).putExtra(VirtualQueueConstants.POSITION_ID_HASH_PARAM, queryParameter).putExtra("completionDeepLink", uri.getQueryParameter("completionDeepLink"));
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        return new IntentNavigationEntry.b(intentPutExtra).withLoginCheck().m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDeepLinkNavigationProvider$lambda$4(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String queryParameter = uri.getQueryParameter("completionDeepLink");
        String queryParameter2 = uri.getQueryParameter(VirtualQueueConstants.JOIN_QUEUE_RESPONSE_JSON);
        Intent intentPutExtra = VirtualQueueStackActivity.INSTANCE.createIntent(context).putExtra(VirtualQueueConstants.FLOW_PARAM, VirtualQueueConstants.FLOW_CONFIRMATION).putExtra(VirtualQueueConstants.QUEUE_POSITION_PARAM, queryParameter2 != null ? (GetPositionsResponse) GsonInstrumentation.fromJson(new Gson(), queryParameter2, GetPositionsResponse.class) : null).putExtra("completionDeepLink", queryParameter).putExtra(VirtualQueueConstants.SUPPRESS_CLOSE_ON_CONFIRMATION, true);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        return new IntentNavigationEntry.b(intentPutExtra).withLoginCheck().m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDeepLinkNavigationProvider$lambda$5(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intent intentPutExtra = VirtualQueueStackActivity.INSTANCE.createIntent(context).putExtra(VirtualQueueConstants.FLOW_PARAM, VirtualQueueConstants.FLOW_HUB_LANDING).putExtra("completionDeepLink", uri.getQueryParameter("completionDeepLink")).putExtra(VirtualQueueConstants.HUB_ID_PARAM, uri.getQueryParameter(VirtualQueueConstants.HUB_ID_PARAM));
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        return new IntentNavigationEntry.b(intentPutExtra).withLoginCheck().m();
    }

    @Singleton
    @NotNull
    public final a0 provideDeepLinkNavigationProvider$virtual_queue_lib_release(@NotNull final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        com.disney.wdpro.commons.deeplink.b bVar = new com.disney.wdpro.commons.deeplink.b();
        bVar.register("virtualqueue/joinqueue", new Function1() { // from class: com.disney.wdpro.virtualqueue.core.di.a
            public final Object invoke(Object obj) {
                return VQDeepLinkNavigationModule.provideDeepLinkNavigationProvider$lambda$0(context, (Uri) obj);
            }
        });
        bVar.register("virtualqueue/leavequeue", new Function1() { // from class: com.disney.wdpro.virtualqueue.core.di.b
            public final Object invoke(Object obj) {
                return VQDeepLinkNavigationModule.provideDeepLinkNavigationProvider$lambda$1(context, (Uri) obj);
            }
        });
        bVar.register("virtualqueue/redeem", new Function1() { // from class: com.disney.wdpro.virtualqueue.core.di.c
            public final Object invoke(Object obj) {
                return VQDeepLinkNavigationModule.provideDeepLinkNavigationProvider$lambda$2(context, (Uri) obj);
            }
        });
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(VirtualQueueFoundationActivity.INSTANCE.createIntent(context)).withLoginCheck().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        bVar.register("virtualqueue/myqueues", intentNavigationEntryM);
        bVar.register("virtualqueue/detail", new Function1() { // from class: com.disney.wdpro.virtualqueue.core.di.d
            public final Object invoke(Object obj) {
                return VQDeepLinkNavigationModule.provideDeepLinkNavigationProvider$lambda$3(context, (Uri) obj);
            }
        });
        bVar.register("virtualqueue/confirmation", new Function1() { // from class: com.disney.wdpro.virtualqueue.core.di.e
            public final Object invoke(Object obj) {
                return VQDeepLinkNavigationModule.provideDeepLinkNavigationProvider$lambda$4(context, (Uri) obj);
            }
        });
        bVar.register("virtualqueue/hub", new Function1() { // from class: com.disney.wdpro.virtualqueue.core.di.f
            public final Object invoke(Object obj) {
                return VQDeepLinkNavigationModule.provideDeepLinkNavigationProvider$lambda$5(context, (Uri) obj);
            }
        });
        return bVar;
    }
}
