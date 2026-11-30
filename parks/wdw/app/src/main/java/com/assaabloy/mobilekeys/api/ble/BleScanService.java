package com.assaabloy.mobilekeys.api.ble;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Process;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.MobileKeysApi;
import com.assaabloy.mobilekeys.api.ble.b.k;
import com.assaabloy.mobilekeys.api.ble.b.n;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.internal.l;
import com.assaabloy.mobilekeys.api.internal.o;
import com.assaabloy.mobilekeys.api.util.AndroidComponentUtil;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class BleScanService extends n {
    private static final Log4KeysLogger LOGGER;
    private static boolean isStopScanningTriggered;
    private final l<BleScanService> persistentServiceHelper = new l<>();

    static class ServiceStartUtil {
        private ServiceStartUtil() {
        }

        static void startBackground(Context context) {
            AndroidComponentUtil.toggleComponent(context, BleScanService.class, true);
            Intent intent = new Intent(context, (Class<?>) BleScanService.class);
            intent.putExtra(n.EXPLICIT_INTENT_KEY, true);
            k.b().d("BG", intent);
            context.startService(intent);
        }

        static void startForeground(Context context, Notification notification) {
            if (Build.VERSION.SDK_INT >= 31 && notification != null) {
                Notification.Builder.recoverBuilder(context, notification).setForegroundServiceBehavior(1);
            }
            AndroidComponentUtil.toggleComponent(context, BleScanService.class, true);
            Intent intent = new Intent(context, (Class<?>) BleScanService.class);
            intent.putExtra(n.FOREGROUND_NOTIFICATION, notification);
            intent.putExtra(n.EXPLICIT_INTENT_KEY, true);
            k.b().d("FG", intent);
            MobileKeysApi mobileKeysApi = MobileKeysApi.getInstance();
            if (mobileKeysApi.isInitialized()) {
                o oVar = (o) mobileKeysApi.getReaderConnectionController();
                if (oVar.isConnected()) {
                    BleScanService.LOGGER.debug("BLE connection is active, `start BLE service` request ignored and cancelling all `StopScanning` request");
                    oVar.a((Function0<Unit>) null);
                    return;
                }
            }
            context.startForegroundService(intent);
        }
    }

    static {
        Intrinsics.checkNotNullParameter(BleScanService.class, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            Object[] objArr = {BleScanService.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            if (objE == null) {
                objE = com.assaabloy.mobilekeys.api.internal.e.a(703 - ((byte) KeyEvent.getModifierMetaStateMask()), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 42, (char) (4770 - (Process.myPid() >> 22)), -1006623861, false, "b", new Class[]{Class.class});
            }
            LOGGER = (Log4KeysLogger) ((Method) objE).invoke(null, objArr);
            isStopScanningTriggered = false;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    public static void startForegroundScanning(Context context, Notification notification) {
        isStopScanningTriggered = false;
        ServiceStartUtil.startForeground(context, notification);
    }

    public static void startScanning(Context context) {
        isStopScanningTriggered = false;
        ServiceStartUtil.startBackground(context);
    }

    public static void stopScanning(Context context) {
        isStopScanningTriggered = true;
        n.internalStopScanning(context);
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.n, android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.n, android.app.Service
    public final void onCreate() {
        super.onCreate();
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.n, android.app.Service
    public final void onDestroy() {
        LOGGER.info("Service destroyed");
        if (!isStopScanningTriggered) {
            this.persistentServiceHelper.c(this, getNotification());
        }
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onTaskRemoved(Intent intent) {
        LOGGER.debug("onTaskRemoved(Intent)");
        if (!isStopScanningTriggered) {
            this.persistentServiceHelper.b(this, getNotification());
        }
        super.onTaskRemoved(intent);
    }
}
