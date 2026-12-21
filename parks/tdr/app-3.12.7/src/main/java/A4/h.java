package A4;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.google.android.apps.common.proguard.SideEffectFree;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Boolean f167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Boolean f168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Boolean f169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Boolean f170d;

    public static boolean a(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f170d == null) {
            boolean z10 = false;
            if (l.h() && packageManager.hasSystemFeature("android.hardware.type.automotive")) {
                z10 = true;
            }
            f170d = Boolean.valueOf(z10);
        }
        return f170d.booleanValue();
    }

    public static boolean b() {
        int i10 = com.google.android.gms.common.g.f26583a;
        return "user".equals(Build.TYPE);
    }

    @SideEffectFree
    @TargetApi(20)
    public static boolean c(Context context) {
        return g(context.getPackageManager());
    }

    @TargetApi(26)
    public static boolean d(Context context) {
        if (c(context) && !l.g()) {
            return true;
        }
        if (e(context)) {
            return !l.h() || l.k();
        }
        return false;
    }

    @TargetApi(21)
    public static boolean e(Context context) {
        if (f168b == null) {
            boolean z10 = false;
            if (l.f() && context.getPackageManager().hasSystemFeature("cn.google")) {
                z10 = true;
            }
            f168b = Boolean.valueOf(z10);
        }
        return f168b.booleanValue();
    }

    public static boolean f(Context context) {
        if (f169c == null) {
            boolean z10 = true;
            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.iot") && !context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                z10 = false;
            }
            f169c = Boolean.valueOf(z10);
        }
        return f169c.booleanValue();
    }

    @SideEffectFree
    @TargetApi(20)
    public static boolean g(PackageManager packageManager) {
        if (f167a == null) {
            boolean z10 = false;
            if (l.e() && packageManager.hasSystemFeature("android.hardware.type.watch")) {
                z10 = true;
            }
            f167a = Boolean.valueOf(z10);
        }
        return f167a.booleanValue();
    }
}
