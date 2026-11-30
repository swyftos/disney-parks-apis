package me0;

import android.app.Application;
import android.content.pm.PackageManager;
import android.os.Build;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
class a extends d implements e {
    private final Application b;

    public a(Application application) {
        this.b = application;
    }

    private String f() {
        return this.b.getPackageName();
    }

    private String g() {
        try {
            PackageManager packageManager = this.b.getPackageManager();
            return packageManager.getApplicationLabel(packageManager.getApplicationInfo(this.b.getPackageName(), 0)).toString();
        } catch (PackageManager.NameNotFoundException unused) {
            return super.a().b();
        }
    }

    private String h() {
        try {
            return String.valueOf(this.b.getPackageManager().getPackageInfo(this.b.getPackageName(), 0).getLongVersionCode());
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    private String i() {
        try {
            return this.b.getPackageManager().getPackageInfo(this.b.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    @Override // me0.d, me0.e
    public pe0.a a() {
        ne0.e eVar = new ne0.e();
        eVar.e(f());
        eVar.g(h());
        eVar.f(g());
        eVar.h(i());
        pe0.a aVarI = eVar.i();
        return aVarI.a() == null ? super.a() : aVarI;
    }

    @Override // me0.d, me0.e
    public String b() {
        return "Android";
    }

    @Override // me0.d, me0.e
    public String c() {
        return "Android" + Build.VERSION.SDK_INT;
    }

    @Override // me0.d, me0.e
    public String d() {
        return Build.VERSION.RELEASE;
    }

    @Override // me0.d, me0.e
    public String getLocale() {
        return this.b.getResources().getConfiguration().getLocales().get(0).toLanguageTag();
    }

    @Override // me0.d, me0.e
    public String getManufacturer() {
        return Build.MANUFACTURER;
    }

    @Override // me0.d, me0.e
    public String getModel() {
        return Build.MODEL;
    }
}
