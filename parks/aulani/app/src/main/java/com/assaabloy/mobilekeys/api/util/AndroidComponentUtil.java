package com.assaabloy.mobilekeys.api.util;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import νεββρλνλοϕγώγθθ.σσσύσσσ;
import νεββρλνλοϕγώγθθ.σσύσσσσ;
import νεββρλνλοϕγώγθθ.σύσσσσσ;
import νεββρλνλοϕγώγθθ.σύύσσσσ;
import νεββρλνλοϕγώγθθ.χχχχξχχ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class AndroidComponentUtil {
    private static final Logger LOGGER = LoggerFactory.getLogger(AndroidComponentUtil.class);

    private AndroidComponentUtil() {
    }

    public static boolean isComponentEnabled(Context context, Class cls) throws Throwable {
        try {
            return ((PackageManager) Class.forName(χχχχξχχ.ЏЏ040FЏ040F040F040F("ah\u001fi\u000f4A=,%.ybc0VJ)5\u0019z\u0011\u000f", (char) (σύύσσσσ.ѭ046Dѭ046D046Dѭ046D() ^ (-2116079653)), (char) (σύύσσσσ.ѭ046Dѭ046D046Dѭ046D() ^ (-2116079632)), (char) (σύσσσσσ.ѭѭѭ046Dѭѭ046D() ^ 831682821))).getMethod(χχχχξχχ.ЏЏ040FЏ040F040F040F("\b\u0005\u0013m}~\u0006z\u007f|cv\u0003tyv\u0003", (char) (σσύσσσσ.ѭѭ046D046Dѭѭ046D() ^ 402053411), (char) (σύύσσσσ.ѭ046Dѭ046D046Dѭ046D() ^ (-2116079684)), (char) (σύσσσσσ.ѭѭѭ046Dѭѭ046D() ^ 831682817)), new Class[0]).invoke(context, new Object[0])).getComponentEnabledSetting(new ComponentName(context, (Class<?>) cls)) == 1;
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    public static boolean isServiceRunning(Context context, Class cls) {
        Iterator<ActivityManager.RunningServiceInfo> it = ((ActivityManager) context.getSystemService("activity")).getRunningServices(Integer.MAX_VALUE).iterator();
        while (it.hasNext()) {
            if (cls.getName().equals(it.next().service.getClassName())) {
                return true;
            }
        }
        return false;
    }

    public static void toggleComponent(Context context, Class cls, boolean z) throws Throwable {
        try {
            ((PackageManager) Class.forName(χχχχξχχ.ЏЏ040FЏ040F040F040F(".!\u0016'# \u001af\u001b\n\b\u0011\u0001\r\u0012Nbqoxh~y", (char) (σύσσσσσ.ѭѭѭ046Dѭѭ046D() ^ 831682994), (char) (σύσσσσσ.ѭѭѭ046Dѭѭ046D() ^ 831682942), (char) (σύύσσσσ.ѭ046Dѭ046D046Dѭ046D() ^ (-2116079837)))).getMethod(χχχχξχχ.ЏЏЏЏ040F040F040F("\u007f~\u000fk}\u0001\n\u0001\b\u0007o\u0005\u0013\u0007\u000e\r\u001b", (char) (σσσύσσσ.ѭѭ046Dѭ046Dѭ046D() ^ 1672317619), (char) (σσσύσσσ.ѭѭ046Dѭ046Dѭ046D() ^ 1672317501)), new Class[0]).invoke(context, new Object[0])).setComponentEnabledSetting(new ComponentName(context, (Class<?>) cls), z ? 1 : 2, 1);
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }
}
