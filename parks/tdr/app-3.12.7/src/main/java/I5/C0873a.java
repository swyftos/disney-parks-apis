package I5;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

/* JADX INFO: renamed from: I5.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppData.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C0873a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f2815d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f2816e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f2817f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final F5.e f2818g;

    public C0873a(String str, String str2, String str3, String str4, String str5, String str6, F5.e eVar) {
        this.f2812a = str;
        this.f2813b = str2;
        this.f2814c = str3;
        this.f2815d = str4;
        this.f2816e = str5;
        this.f2817f = str6;
        this.f2818g = eVar;
    }

    public static C0873a a(Context context, v vVar, String str, String str2, F5.e eVar) throws PackageManager.NameNotFoundException {
        String packageName = context.getPackageName();
        String strG = vVar.g();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String string = Integer.toString(packageInfo.versionCode);
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = "0.0";
        }
        return new C0873a(str, str2, strG, packageName, string, str3, eVar);
    }
}
