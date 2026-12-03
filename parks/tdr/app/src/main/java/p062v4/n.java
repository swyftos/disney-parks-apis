package p062v4;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.gtm.zzav;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@VisibleForTesting
@SuppressLint({"StaticFieldLeak"})
public final class n {
    private static volatile n g;
    private final Context a;
    private final List<Object> b;
    private final e c;
    private final j d;
    private volatile zzav e;
    private Thread.UncaughtExceptionHandler f;

    @VisibleForTesting
    n(Context context) {
        Context applicationContext = context.getApplicationContext();
        C0819m.l(applicationContext);
        this.a = applicationContext;
        this.d = new j(this);
        this.b = new CopyOnWriteArrayList();
        this.c = new e();
    }

    public static n a(Context context) {
        C0819m.l(context);
        if (g == null) {
            synchronized (n.class) {
                try {
                    if (g == null) {
                        g = new n(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return g;
    }

    public static void d() {
        if (!(Thread.currentThread() instanceof m)) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    public final zzav b() {
        if (this.e == null) {
            synchronized (this) {
                try {
                    if (this.e == null) {
                        zzav zzavVar = new zzav();
                        PackageManager packageManager = this.a.getPackageManager();
                        String packageName = this.a.getPackageName();
                        zzavVar.zzi(packageName);
                        zzavVar.zzj(packageManager.getInstallerPackageName(packageName));
                        String str = null;
                        try {
                            PackageInfo packageInfo = packageManager.getPackageInfo(this.a.getPackageName(), 0);
                            if (packageInfo != null) {
                                CharSequence applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                                if (!TextUtils.isEmpty(applicationLabel)) {
                                    packageName = applicationLabel.toString();
                                }
                                str = packageInfo.versionName;
                            }
                        } catch (PackageManager.NameNotFoundException unused) {
                            String strValueOf = String.valueOf(packageName);
                            Log.e("GAv4", strValueOf.length() != 0 ? "Error retrieving package info: appName set to ".concat(strValueOf) : new String("Error retrieving package info: appName set to "));
                        }
                        zzavVar.zzk(packageName);
                        zzavVar.zzl(str);
                        this.e = zzavVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.e;
    }

    public final void e(Runnable runnable) {
        C0819m.l(runnable);
        this.d.submit(runnable);
    }

    public final void f(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f = uncaughtExceptionHandler;
    }
}
