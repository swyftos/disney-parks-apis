package com.disney.wdpro.locationservices.location_core.battery;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.lifecycle.m0;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0010B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\nR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\fR\u0018\u0010\u000e\u001a\u00060\rR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/locationservices/location_core/battery/BatteryInfoLiveData;", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/locationservices/location_core/battery/BatteryInfo;", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "appContext", "<init>", "(Ljava/lang/ref/WeakReference;)V", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "onActive", "()V", "onInactive", "Ljava/lang/ref/WeakReference;", "Lcom/disney/wdpro/locationservices/location_core/battery/BatteryInfoLiveData$BatteryInfoReceiver;", "batteryInfoReceiver", "Lcom/disney/wdpro/locationservices/location_core/battery/BatteryInfoLiveData$BatteryInfoReceiver;", "BatteryInfoReceiver", "location-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BatteryInfoLiveData extends m0<BatteryInfo> {

    @NotNull
    private final WeakReference<Context> appContext;

    @NotNull
    private final BatteryInfoReceiver batteryInfoReceiver;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\tH\u0002¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/locationservices/location_core/battery/BatteryInfoLiveData$BatteryInfoReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "(Lcom/disney/wdpro/locationservices/location_core/battery/BatteryInfoLiveData;)V", "onReceive", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "getBatteryInfo", "Lcom/disney/wdpro/locationservices/location_core/battery/BatteryInfo;", "location-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class BatteryInfoReceiver extends BroadcastReceiver {
        public BatteryInfoReceiver() {
        }

        private final BatteryInfo getBatteryInfo(Intent intent) {
            return new BatteryInfo(intent.getIntExtra("level", -1) / intent.getIntExtra("scale", -1));
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(@Nullable Context context, @NotNull Intent intent) {
            Intrinsics.checkNotNullParameter(intent, "intent");
            if (Intrinsics.areEqual(intent.getAction(), "android.intent.action.BATTERY_CHANGED")) {
                BatteryInfoLiveData.this.postValue(getBatteryInfo(intent));
            }
        }
    }

    public BatteryInfoLiveData(@NotNull WeakReference<Context> weakReference) {
        Intrinsics.checkNotNullParameter(weakReference, "appContext");
        this.appContext = weakReference;
        this.batteryInfoReceiver = new BatteryInfoReceiver();
    }

    protected void onActive() {
        super.onActive();
        IntentFilter intentFilter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
        Context context = this.appContext.get();
        if (context != null) {
            context.registerReceiver(this.batteryInfoReceiver, intentFilter);
        }
    }

    protected void onInactive() {
        super.onInactive();
        Context context = this.appContext.get();
        if (context != null) {
            context.unregisterReceiver(this.batteryInfoReceiver);
        }
    }
}
