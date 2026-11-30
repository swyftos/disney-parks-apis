package com.disney.wdpro.flutter.park.di;

import android.content.Context;
import android.net.Uri;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.deeplink.y;
import com.disney.wdpro.commons.deeplink.z;
import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/flutter/park/di/ParkFlutterLibDeeplinkProvider;", "Lcom/disney/wdpro/commons/deeplink/b;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "<init>", "(Landroid/content/Context;)V", "Landroid/content/Context;", "flutter-park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ParkFlutterLibDeeplinkProvider extends com.disney.wdpro.commons.deeplink.b {
    private final Context context;

    @Inject
    public ParkFlutterLibDeeplinkProvider(Context context) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        this.context = context;
        register(y.NOTIFICATION_CENTER.getLink(), new Function1() { // from class: com.disney.wdpro.flutter.park.di.b
            public final Object invoke(Object obj) {
                return ParkFlutterLibDeeplinkProvider._init_$lambda$0(this.a, (Uri) obj);
            }
        });
        register(y.NOTIFICATION_CENTER_DETAILS.getLink(), new Function1() { // from class: com.disney.wdpro.flutter.park.di.c
            public final Object invoke(Object obj) {
                return ParkFlutterLibDeeplinkProvider._init_$lambda$1(this.a, (Uri) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry _init_$lambda$0(ParkFlutterLibDeeplinkProvider parkFlutterLibDeeplinkProvider, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "it");
        return new IntentNavigationEntry.b(NotificationCenterActivity.INSTANCE.newIntent(parkFlutterLibDeeplinkProvider.context)).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry _init_$lambda$1(ParkFlutterLibDeeplinkProvider parkFlutterLibDeeplinkProvider, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return new IntentNavigationEntry.b(NotificationCenterActivity.INSTANCE.newIntentWithId(parkFlutterLibDeeplinkProvider.context, uri.getQueryParameter(z.INSTANCE.a()))).build();
    }
}
