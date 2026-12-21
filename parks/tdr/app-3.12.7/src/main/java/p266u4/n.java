package p266u4;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.gtm.zzav;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@VisibleForTesting
@SuppressLint({"StaticFieldLeak"})
public final class n {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile n f55026g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f55027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<Object> f55028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f55029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final j f55030d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile zzav f55031e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Thread.UncaughtExceptionHandler f55032f;

    @VisibleForTesting
    n(Context context) {
        Context applicationContext = context.getApplicationContext();
        C2608m.l(applicationContext);
        this.f55027a = applicationContext;
        this.f55030d = new j(this);
        this.f55028b = new CopyOnWriteArrayList();
        this.f55029c = new e();
    }

    public static n a(Context context) {
        C2608m.l(context);
        if (f55026g == null) {
            synchronized (n.class) {
                try {
                    if (f55026g == null) {
                        f55026g = new n(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f55026g;
    }

    public static void d() {
        if (!(Thread.currentThread() instanceof m)) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    public final zzav b() {
        if (this.f55031e == null) {
            synchronized (this) {
                try {
                    if (this.f55031e == null) {
                        zzav zzavVar = new zzav();
                        PackageManager packageManager = this.f55027a.getPackageManager();
                        String packageName = this.f55027a.getPackageName();
                        zzavVar.zzi(packageName);
                        zzavVar.zzj(packageManager.getInstallerPackageName(packageName));
                        String str = null;
                        try {
                            PackageInfo packageInfo = packageManager.getPackageInfo(this.f55027a.getPackageName(), 0);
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
                        this.f55031e = zzavVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f55031e;
    }

    public final void e(Runnable runnable) {
        C2608m.l(runnable);
        this.f55030d.submit(runnable);
    }

    public final void f(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f55032f = uncaughtExceptionHandler;
    }
}
