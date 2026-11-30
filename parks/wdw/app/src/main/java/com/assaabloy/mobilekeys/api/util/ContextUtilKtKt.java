package com.assaabloy.mobilekeys.api.util;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.DownloadManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.app.SearchManager;
import android.app.UiModeManager;
import android.app.job.JobScheduler;
import android.app.usage.NetworkStatsManager;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.location.LocationManager;
import android.media.AudioManager;
import android.media.MediaRouter;
import android.net.ConnectivityManager;
import android.net.wifi.WifiManager;
import android.os.BatteryManager;
import android.os.PowerManager;
import android.os.Process;
import android.os.Vibrator;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.view.LayoutInflater;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import com.assaabloy.mobilekeys.common.c.e.i;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class ContextUtilKtKt {
    public static final boolean isInForeground(@NotNull Context context) {
        Object objInvoke;
        Object next;
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, ResidentOffersDataFactory.EMPTY_STRING);
        ContextUtilKtKt$isInForeground$$inlined$systemService$1 contextUtilKtKt$isInForeground$$inlined$systemService$1 = new ContextUtilKtKt$isInForeground$$inlined$systemService$1(applicationContext);
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(ActivityManager.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(PowerManager.class))) {
            objInvoke = contextUtilKtKt$isInForeground$$inlined$systemService$1.invoke("power");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(WindowManager.class))) {
            objInvoke = contextUtilKtKt$isInForeground$$inlined$systemService$1.invoke("window");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(LayoutInflater.class))) {
            objInvoke = contextUtilKtKt$isInForeground$$inlined$systemService$1.invoke("layout_inflater");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(ActivityManager.class))) {
            objInvoke = contextUtilKtKt$isInForeground$$inlined$systemService$1.invoke("activity");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(AlarmManager.class))) {
            objInvoke = contextUtilKtKt$isInForeground$$inlined$systemService$1.invoke("alarm");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(NotificationManager.class))) {
            objInvoke = contextUtilKtKt$isInForeground$$inlined$systemService$1.invoke("notification");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(KeyguardManager.class))) {
            objInvoke = contextUtilKtKt$isInForeground$$inlined$systemService$1.invoke("keyguard");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(LocationManager.class))) {
            objInvoke = contextUtilKtKt$isInForeground$$inlined$systemService$1.invoke("location");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(SearchManager.class))) {
            objInvoke = contextUtilKtKt$isInForeground$$inlined$systemService$1.invoke("search");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Vibrator.class))) {
            objInvoke = contextUtilKtKt$isInForeground$$inlined$systemService$1.invoke("vibrator");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(ConnectivityManager.class))) {
            objInvoke = contextUtilKtKt$isInForeground$$inlined$systemService$1.invoke("connectivity");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(WifiManager.class))) {
            objInvoke = contextUtilKtKt$isInForeground$$inlined$systemService$1.invoke("wifi");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(AudioManager.class))) {
            objInvoke = contextUtilKtKt$isInForeground$$inlined$systemService$1.invoke("audio");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(MediaRouter.class))) {
            objInvoke = contextUtilKtKt$isInForeground$$inlined$systemService$1.invoke("media_router");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(TelephonyManager.class))) {
            objInvoke = contextUtilKtKt$isInForeground$$inlined$systemService$1.invoke("phone");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(InputMethodManager.class))) {
            objInvoke = contextUtilKtKt$isInForeground$$inlined$systemService$1.invoke("input_method");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(UiModeManager.class))) {
            objInvoke = contextUtilKtKt$isInForeground$$inlined$systemService$1.invoke("uimode");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(DownloadManager.class))) {
            objInvoke = contextUtilKtKt$isInForeground$$inlined$systemService$1.invoke("download");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(BluetoothManager.class))) {
            objInvoke = contextUtilKtKt$isInForeground$$inlined$systemService$1.invoke("bluetooth");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(BatteryManager.class))) {
            objInvoke = contextUtilKtKt$isInForeground$$inlined$systemService$1.invoke("batterymanager");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JobScheduler.class))) {
            objInvoke = contextUtilKtKt$isInForeground$$inlined$systemService$1.invoke("jobscheduler");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(SubscriptionManager.class))) {
            objInvoke = contextUtilKtKt$isInForeground$$inlined$systemService$1.invoke("telephony_subscription_service");
        } else {
            if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(NetworkStatsManager.class))) {
                String simpleName = Reflection.getOrCreateKotlinClass(ActivityManager.class).getSimpleName();
                Intrinsics.checkNotNull(simpleName);
                throw new i(simpleName);
            }
            objInvoke = contextUtilKtKt$isInForeground$$inlined$systemService$1.invoke("netstats");
        }
        if (objInvoke == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.app.ActivityManager");
        }
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) objInvoke).getRunningAppProcesses();
        if (runningAppProcesses != null) {
            Iterator<T> it = runningAppProcesses.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((ActivityManager.RunningAppProcessInfo) next).pid != Process.myPid());
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) next;
            if (runningAppProcessInfo != null && runningAppProcessInfo.importance <= 100) {
                return true;
            }
        }
        return false;
    }

    public static final /* synthetic */ <T> boolean isServiceRunning(Context context) {
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.reifiedOperationMarker(4, "T");
        return AndroidComponentUtil.isServiceRunning(context, Object.class);
    }

    public static final /* synthetic */ <T> void toggleComponent(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.reifiedOperationMarker(4, "T");
        AndroidComponentUtil.toggleComponent(context, Object.class, z);
    }
}
