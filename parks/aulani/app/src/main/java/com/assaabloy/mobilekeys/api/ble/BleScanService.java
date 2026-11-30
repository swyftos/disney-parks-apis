package com.assaabloy.mobilekeys.api.ble;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import com.assaabloy.mobilekeys.api.util.AndroidComponentUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import νεββρλνλοϕγώγθθ.άάρρρρρ;
import νεββρλνλοϕγώγθθ.αδαααδδ;
import νεββρλνλοϕγώγθθ.κϐκκϐκϐ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class BleScanService extends κϐκκϐκϐ {
    private static final Logger LOGGER = LoggerFactory.getLogger(BleScanService.class);
    private static boolean isStopScanningTriggered = false;
    private final αδαααδδ<BleScanService> persistentServiceHelper = new αδαααδδ<>();

    private static class ServiceStartUtil {
        private ServiceStartUtil() {
        }

        static void startBackground(Context context) throws Throwable {
            AndroidComponentUtil.toggleComponent(context, BleScanService.class, true);
            Intent intent = new Intent(context, (Class<?>) BleScanService.class);
            intent.putExtra("ExplicitIntent", true);
            άάρρρρρ.Х04250425Х0425Х0425.НН041D041D041DНН().Н041D041DН041DНН("BG", intent);
            context.startService(intent);
        }

        static void startForeground(Context context, Notification notification) throws Throwable {
            if (notification != null) {
                Notification.Builder.recoverBuilder(context, notification).setForegroundServiceBehavior(1);
            }
            AndroidComponentUtil.toggleComponent(context, BleScanService.class, true);
            Intent intent = new Intent(context, (Class<?>) BleScanService.class);
            intent.putExtra("ForegroundNotification", notification);
            intent.putExtra("ExplicitIntent", true);
            άάρρρρρ.Х04250425Х0425Х0425.НН041D041D041DНН().Н041D041DН041DНН("FG", intent);
            context.startForegroundService(intent);
        }
    }

    public static void startForegroundScanning(Context context, Notification notification) throws Throwable {
        isStopScanningTriggered = false;
        ServiceStartUtil.startForeground(context, notification);
    }

    public static void startScanning(Context context) throws Throwable {
        isStopScanningTriggered = false;
        ServiceStartUtil.startBackground(context);
    }

    public static void stopScanning(Context context) {
        isStopScanningTriggered = true;
        κϐκκϐκϐ.НН041DННН041D(context);
    }

    public void onCreate() {
        super.onCreate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDestroy() {
        if (!isStopScanningTriggered) {
            this.persistentServiceHelper.ї0457її0457її(this, Н041D041D041D041D041DН());
        }
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onTaskRemoved(Intent intent) {
        if (!isStopScanningTriggered) {
            this.persistentServiceHelper.її0457ї0457її(this, Н041D041D041D041D041DН());
        }
        super/*android.app.Service*/.onTaskRemoved(intent);
    }
}
