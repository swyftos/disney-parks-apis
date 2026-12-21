package com.disney.ix.container.unity.core.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.braze.models.inappmessage.InAppMessageBase;
import com.couchbase.lite.internal.core.C4Constants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: UnityNotificationService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\"\u0010\u0007\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u000f"}, d2 = {"Lcom/disney/ix/container/unity/core/service/UnityNotificationService;", "Landroid/app/Service;", "()V", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onStartCommand", "", "flags", "startId", "onTaskRemoved", "", "rootIntent", "Companion", "ix-container-unity-core_dclRelease"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
public final class UnityNotificationService extends Service {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    /* JADX INFO: compiled from: UnityNotificationService.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\b\b\u0001\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/ix/container/unity/core/service/UnityNotificationService$Companion;", "", "()V", "CHANNEL_ID", "", "CHANNEL_NAME", "CONTENT_TITLE", "ICON", "TAG", "TITLE", "start", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "title", "contentTitle", InAppMessageBase.ICON, "", "ix-container-unity-core_dclRelease"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @Instrumented
    @SourceDebugExtension({"SMAP\nUnityNotificationService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UnityNotificationService.kt\ncom/disney/ix/container/unity/core/service/UnityNotificationService$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,104:1\n1#2:105\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Intent start(Context context, String title, String contentTitle, int icon) {
            Object objM1381constructorimpl;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(contentTitle, "contentTitle");
            Intent intent = new Intent(context, (Class<?>) UnityNotificationService.class);
            intent.putExtra("SERVICE_TITLE", title);
            intent.putExtra("SERVICE_CONTENT_TITLE", contentTitle);
            intent.putExtra("SERVICE_ICON", icon);
            try {
                Result.Companion companion = Result.INSTANCE;
                objM1381constructorimpl = Result.m1381constructorimpl(context.startForegroundService(intent));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM1381constructorimpl = Result.m1381constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM1384exceptionOrNullimpl = Result.m1384exceptionOrNullimpl(objM1381constructorimpl);
            if (thM1384exceptionOrNullimpl != null) {
                LogInstrumentation.e("UnityService", "Failed to start service", thM1384exceptionOrNullimpl);
            }
            if (Result.m1384exceptionOrNullimpl(objM1381constructorimpl) == null) {
                return intent;
            }
            return null;
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (intent == null) {
            LogInstrumentation.e("UnityService", "No intent provided to service");
            return super.onStartCommand(null, flags, startId);
        }
        String stringExtra = intent.getStringExtra("SERVICE_TITLE");
        if (stringExtra == null) {
            LogInstrumentation.e("UnityService", "No title provided to service");
            return super.onStartCommand(intent, flags, startId);
        }
        String stringExtra2 = intent.getStringExtra("SERVICE_CONTENT_TITLE");
        if (stringExtra2 == null) {
            LogInstrumentation.e("UnityService", "No content title provided to service");
            return super.onStartCommand(intent, flags, startId);
        }
        int intExtra = intent.getIntExtra("SERVICE_ICON", -1);
        if (intExtra == -1) {
            LogInstrumentation.e("UnityService", "No icon provided to service");
            return super.onStartCommand(intent, flags, startId);
        }
        NotificationChannel notificationChannel = new NotificationChannel("UNITY_RUNNING_SERVICE", "Experience Running", 3);
        notificationChannel.enableVibration(false);
        notificationChannel.enableLights(false);
        Object systemService = getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).createNotificationChannel(notificationChannel);
        startForeground(1, new Notification.Builder(this, "UNITY_RUNNING_SERVICE").setContentTitle(stringExtra).setContentText(stringExtra2).setSmallIcon(intExtra).build(), 1);
        return super.onStartCommand(intent, flags, startId);
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent rootIntent) {
        super.onTaskRemoved(rootIntent);
        stopSelf();
    }
}
