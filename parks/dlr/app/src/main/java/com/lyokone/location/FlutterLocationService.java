package com.lyokone.location;

import android.app.Activity;
import android.app.Service;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import androidx.core.app.ActivityCompat;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ue0.NotificationOptions;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 D2\u00020\u00012\u00020\u0002:\u0002\u001c\u0012B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\u0004J\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\r\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u0007J\r\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u0004J\r\u0010\u0014\u001a\u00020\u0005¢\u0006\u0004\b\u0014\u0010\u0007J\r\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\u0004J\r\u0010\u0016\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0004J#\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u00192\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J/\u0010(\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\"2\u000e\u0010%\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001a0$2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)R\u0018\u0010,\u001a\u00060*R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010+R\u0016\u0010.\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010-R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010/R\u0018\u00102\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u00101R(\u00108\u001a\u0004\u0018\u0001032\b\u00104\u001a\u0004\u0018\u0001038\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b5\u00107R$\u0010@\u001a\u0004\u0018\u0001098\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u0013\u0010C\u001a\u0004\u0018\u00010A8F¢\u0006\u0006\u001a\u0004\b:\u0010BR\u0013\u0010F\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\bD\u0010ER\u0011\u0010H\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bG\u0010E¨\u0006I"}, d2 = {"Lcom/lyokone/location/FlutterLocationService;", "Landroid/app/Service;", "Lio/flutter/plugin/common/PluginRegistry$RequestPermissionsResultListener;", "<init>", "()V", "", "m", "()Z", "", "onCreate", "Landroid/content/Intent;", "intent", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "onUnbind", "(Landroid/content/Intent;)Z", "onDestroy", "b", "j", "i", "d", "c", "Lue0/f;", "options", "", "", "", "a", "(Lue0/f;)Ljava/util/Map;", "Landroid/app/Activity;", "activity", "k", "(Landroid/app/Activity;)V", "", "requestCode", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)Z", "Lcom/lyokone/location/FlutterLocationService$b;", "Lcom/lyokone/location/FlutterLocationService$b;", "binder", "Z", "isForeground", "Landroid/app/Activity;", "Lue0/a;", "Lue0/a;", "backgroundNotification", "Lcom/lyokone/location/a;", "value", "e", "Lcom/lyokone/location/a;", "()Lcom/lyokone/location/a;", "location", "Lio/flutter/plugin/common/MethodChannel$Result;", "f", "Lio/flutter/plugin/common/MethodChannel$Result;", "getResult", "()Lio/flutter/plugin/common/MethodChannel$Result;", "l", "(Lio/flutter/plugin/common/MethodChannel$Result;)V", "result", "Lio/flutter/plugin/common/PluginRegistry$ActivityResultListener;", "()Lio/flutter/plugin/common/PluginRegistry$ActivityResultListener;", "locationActivityResultListener", "g", "()Lio/flutter/plugin/common/PluginRegistry$RequestPermissionsResultListener;", "locationRequestPermissionsResultListener", "h", "serviceRequestPermissionsResultListener", "location_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class FlutterLocationService extends Service implements PluginRegistry.RequestPermissionsResultListener {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final b binder = new b();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private boolean isForeground;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private Activity activity;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private ue0.a backgroundNotification;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    private a location;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    private MethodChannel.Result result;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/lyokone/location/FlutterLocationService$b;", "Landroid/os/Binder;", "<init>", "(Lcom/lyokone/location/FlutterLocationService;)V", "Lcom/lyokone/location/FlutterLocationService;", "a", "()Lcom/lyokone/location/FlutterLocationService;", "location_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class b extends Binder {
        public b() {
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final FlutterLocationService getA() {
            return FlutterLocationService.this;
        }
    }

    private final boolean m() {
        Activity activity = this.activity;
        if (activity != null) {
            return ActivityCompat.shouldShowRequestPermissionRationale(activity, "android.permission.ACCESS_BACKGROUND_LOCATION");
        }
        throw new ActivityNotFoundException();
    }

    @Nullable
    public final Map<String, Object> a(@NotNull NotificationOptions options) {
        Intrinsics.checkNotNullParameter(options, "options");
        ue0.a aVar = this.backgroundNotification;
        if (aVar != null) {
            aVar.f(options, this.isForeground);
        }
        if (this.isForeground) {
            return MapsKt.mapOf(new Pair[]{TuplesKt.to("channelId", "flutter_location_channel_01"), TuplesKt.to("notificationId", 75418)});
        }
        return null;
    }

    public final boolean b() {
        Activity activity = this.activity;
        if (activity != null) {
            return androidx.core.content.a.checkSelfPermission(activity, "android.permission.ACCESS_BACKGROUND_LOCATION") == 0;
        }
        throw new ActivityNotFoundException();
    }

    public final void c() {
        LogInstrumentation.d("FlutterLocationService", "Stop service in foreground.");
        stopForeground(1);
        this.isForeground = false;
    }

    public final void d() {
        if (this.isForeground) {
            LogInstrumentation.d("FlutterLocationService", "Service already in foreground mode.");
            return;
        }
        LogInstrumentation.d("FlutterLocationService", "Start service in foreground mode.");
        ue0.a aVar = this.backgroundNotification;
        Intrinsics.checkNotNull(aVar);
        startForeground(75418, aVar.a());
        this.isForeground = true;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final a getLocation() {
        return this.location;
    }

    @Nullable
    public final PluginRegistry.ActivityResultListener f() {
        return this.location;
    }

    @Nullable
    public final PluginRegistry.RequestPermissionsResultListener g() {
        return this.location;
    }

    @NotNull
    public final PluginRegistry.RequestPermissionsResultListener h() {
        return this;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getIsForeground() {
        return this.isForeground;
    }

    public final void j() {
        Activity activity = this.activity;
        if (activity == null) {
            throw new ActivityNotFoundException();
        }
        ActivityCompat.requestPermissions(activity, new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_BACKGROUND_LOCATION"}, 641);
    }

    public final void k(@Nullable Activity activity) {
        this.activity = activity;
        a aVar = this.location;
        if (aVar != null) {
            aVar.p(activity);
        }
    }

    public final void l(@Nullable MethodChannel.Result result) {
        this.result = result;
    }

    @Override // android.app.Service
    @NotNull
    public IBinder onBind(@Nullable Intent intent) {
        LogInstrumentation.d("FlutterLocationService", "Binding to location service.");
        return this.binder;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        LogInstrumentation.d("FlutterLocationService", "Creating service.");
        this.location = new a(getApplicationContext(), null);
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.backgroundNotification = new ue0.a(applicationContext, "flutter_location_channel_01", 75418);
    }

    @Override // android.app.Service
    public void onDestroy() {
        LogInstrumentation.d("FlutterLocationService", "Destroying service.");
        this.location = null;
        this.backgroundNotification = null;
        super.onDestroy();
    }

    public boolean onRequestPermissionsResult(int requestCode, @NotNull String[] permissions, @NotNull int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        if (requestCode == 641 && permissions.length == 2 && Intrinsics.areEqual(permissions[0], "android.permission.ACCESS_FINE_LOCATION") && Intrinsics.areEqual(permissions[1], "android.permission.ACCESS_BACKGROUND_LOCATION")) {
            if (grantResults[0] == 0 && grantResults[1] == 0) {
                d();
                MethodChannel.Result result = this.result;
                if (result != null) {
                    result.success(1);
                }
                this.result = null;
            } else {
                if (m()) {
                    MethodChannel.Result result2 = this.result;
                    if (result2 != null) {
                        result2.error("PERMISSION_DENIED", "Background location permission denied", (Object) null);
                    }
                } else {
                    MethodChannel.Result result3 = this.result;
                    if (result3 != null) {
                        result3.error("PERMISSION_DENIED_NEVER_ASK", "Background location permission denied forever - please open app settings", (Object) null);
                    }
                }
                this.result = null;
            }
        }
        return false;
    }

    @Override // android.app.Service
    public boolean onUnbind(@Nullable Intent intent) {
        LogInstrumentation.d("FlutterLocationService", "Unbinding from location service.");
        return super.onUnbind(intent);
    }
}
