package com.disney.chassis_device_info.chassis_device_info;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.PowerManager;
import com.couchbase.lite.internal.core.C4Constants;
import io.flutter.plugin.common.EventChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0012\u0010\u0011\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u0006\u0010\u0012\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/chassis_device_info/chassis_device_info/BroadcastReceiverStreamHandler;", "Lio/flutter/plugin/common/EventChannel$StreamHandler;", "applicationContext", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "powerSaveModeBroadcastReceiver", "Landroid/content/BroadcastReceiver;", "powerManager", "Landroid/os/PowerManager;", "kotlin.jvm.PlatformType", "onListen", C4Constants.LogDomain.DEFAULT, "arguments", C4Constants.LogDomain.DEFAULT, "events", "Lio/flutter/plugin/common/EventChannel$EventSink;", "onCancel", "unregister", "chassis_device_info_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class BroadcastReceiverStreamHandler implements EventChannel.StreamHandler {

    @NotNull
    private final Context applicationContext;
    private final PowerManager powerManager;

    @Nullable
    private BroadcastReceiver powerSaveModeBroadcastReceiver;

    public BroadcastReceiverStreamHandler(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        this.applicationContext = context;
        this.powerManager = (PowerManager) context.getSystemService(PowerManager.class);
    }

    public void onCancel(@Nullable Object arguments) {
        unregister();
    }

    public void onListen(@Nullable Object arguments, @NotNull EventChannel.EventSink events) {
        Intrinsics.checkNotNullParameter(events, "events");
        PowerManager powerManager = this.powerManager;
        Intrinsics.checkNotNullExpressionValue(powerManager, "powerManager");
        PowerSaveModeBroadcastReceiver powerSaveModeBroadcastReceiver = new PowerSaveModeBroadcastReceiver(events, powerManager);
        this.powerSaveModeBroadcastReceiver = powerSaveModeBroadcastReceiver;
        this.applicationContext.registerReceiver(powerSaveModeBroadcastReceiver, new IntentFilter("android.os.action.POWER_SAVE_MODE_CHANGED"));
        events.success(Boolean.valueOf(this.powerManager.isPowerSaveMode()));
    }

    public final void unregister() {
        this.applicationContext.unregisterReceiver(this.powerSaveModeBroadcastReceiver);
    }
}
