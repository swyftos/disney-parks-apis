package co.ujet.android.common.util;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import com.adobe.marketing.mobile.internal.eventhub.SharedStateManager;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class ServiceUtil {
    public static boolean a(Context context, Class cls) {
        String str;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        ActivityManager activityManager = (ActivityManager) context.getApplicationContext().getSystemService("activity");
        if (activityManager == null) {
            return false;
        }
        for (ActivityManager.RunningServiceInfo runningServiceInfo : activityManager.getRunningServices(SharedStateManager.VERSION_LATEST)) {
            if (cls.getName().equals(runningServiceInfo.service.getClassName())) {
                String str2 = runningServiceInfo.process;
                ActivityManager activityManager2 = (ActivityManager) context.getApplicationContext().getSystemService("activity");
                if (activityManager2 != null && (runningAppProcesses = activityManager2.getRunningAppProcesses()) != null) {
                    int iMyPid = Process.myPid();
                    Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            str = null;
                            break;
                        }
                        ActivityManager.RunningAppProcessInfo next = it.next();
                        if (next.pid == iMyPid) {
                            str = next.processName;
                            break;
                        }
                    }
                } else {
                    str = null;
                    break;
                }
                if (str2.equals(str)) {
                    return true;
                }
            }
        }
        return false;
    }
}
