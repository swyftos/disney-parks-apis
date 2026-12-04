package L5;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

/* JADX INFO: renamed from: L5.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppData.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C0217a {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final I5.e g;

    public C0217a(String str, String str2, String str3, String str4, String str5, String str6, I5.e eVar) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = eVar;
    }

    public static C0217a a(Context context, v vVar, String str, String str2, I5.e eVar) throws PackageManager.NameNotFoundException {
        String packageName = context.getPackageName();
        String strG = vVar.g();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String string = Integer.toString(packageInfo.versionCode);
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = "0.0";
        }
        return new C0217a(str, str2, strG, packageName, string, str3, eVar);
    }
}
