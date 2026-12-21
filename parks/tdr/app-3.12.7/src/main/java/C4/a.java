package C4;

import A4.l;
import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Boolean f998b;

    public static synchronized boolean a(Context context) {
        Boolean bool;
        Context applicationContext = context.getApplicationContext();
        Context context2 = f997a;
        if (context2 != null && (bool = f998b) != null && context2 == applicationContext) {
            return bool.booleanValue();
        }
        f998b = null;
        if (l.h()) {
            f998b = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
        } else {
            try {
                context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                f998b = Boolean.TRUE;
            } catch (ClassNotFoundException unused) {
                f998b = Boolean.FALSE;
            }
        }
        f997a = applicationContext;
        return f998b.booleanValue();
    }
}
