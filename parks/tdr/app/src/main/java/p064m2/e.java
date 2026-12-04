package p064m2;

import android.content.ComponentName;
import android.content.Context;
import p019d2.l;

/* JADX INFO: compiled from: PackageManagerHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f18249a = l.f("PackageManagerHelper");

    public static void a(Context context, Class<?> cls, boolean z4) {
        try {
            context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, cls.getName()), z4 ? 1 : 2, 1);
            l.c().a(f18249a, String.format("%s %s", cls.getName(), z4 ? "enabled" : "disabled"), new Throwable[0]);
        } catch (Exception e5) {
            l.c().a(f18249a, String.format("%s could not be %s", cls.getName(), z4 ? "enabled" : "disabled"), e5);
        }
    }
}
