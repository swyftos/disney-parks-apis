package com.disney.chassis_device_info.chassis_device_info;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import com.couchbase.lite.internal.core.C4Constants;
import io.flutter.plugin.common.EventChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/chassis_device_info/chassis_device_info/PowerSaveModeBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "events", "Lio/flutter/plugin/common/EventChannel$EventSink;", "powerManager", "Landroid/os/PowerManager;", "<init>", "(Lio/flutter/plugin/common/EventChannel$EventSink;Landroid/os/PowerManager;)V", "onReceive", C4Constants.LogDomain.DEFAULT, "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "chassis_device_info_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class PowerSaveModeBroadcastReceiver extends BroadcastReceiver {
    private final EventChannel.EventSink events;
    private final PowerManager powerManager;

    public PowerSaveModeBroadcastReceiver(EventChannel.EventSink eventSink, PowerManager powerManager) {
        Intrinsics.checkNotNullParameter(eventSink, "events");
        Intrinsics.checkNotNullParameter(powerManager, "powerManager");
        this.events = eventSink;
        this.powerManager = powerManager;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        this.events.success(Boolean.valueOf(this.powerManager.isPowerSaveMode()));
    }
}
