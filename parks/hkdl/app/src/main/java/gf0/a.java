package gf0;

import android.app.Application;
import android.content.pm.PackageManager;
import android.os.Build;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
class a extends d implements e {
    private final Application b;

    public a(Application application) {
        this.b = application;
    }

    private String h() {
        return this.b.getPackageName();
    }

    private String i() {
        try {
            PackageManager packageManager = this.b.getPackageManager();
            return packageManager.getApplicationLabel(packageManager.getApplicationInfo(this.b.getPackageName(), 0)).toString();
        } catch (PackageManager.NameNotFoundException unused) {
            return super.a().b();
        }
    }

    private String j() {
        try {
            return String.valueOf(this.b.getPackageManager().getPackageInfo(this.b.getPackageName(), 0).getLongVersionCode());
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    private String k() {
        try {
            return this.b.getPackageManager().getPackageInfo(this.b.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    @Override // gf0.d, gf0.e
    public jf0.a a() {
        hf0.e eVar = new hf0.e();
        eVar.e(h());
        eVar.g(j());
        eVar.f(i());
        eVar.h(k());
        jf0.a aVarI = eVar.i();
        return aVarI.a() == null ? super.a() : aVarI;
    }

    @Override // gf0.d, gf0.e
    public String b() {
        return "Android";
    }

    @Override // gf0.d, gf0.e
    public String c() {
        return Build.MANUFACTURER;
    }

    @Override // gf0.d, gf0.e
    public String d() {
        return "Android" + Build.VERSION.SDK_INT;
    }

    @Override // gf0.d, gf0.e
    public String e() {
        return Build.VERSION.RELEASE;
    }

    @Override // gf0.d, gf0.e
    public String f() {
        return Build.MODEL;
    }

    @Override // gf0.d, gf0.e
    public String getLocale() {
        return this.b.getResources().getConfiguration().getLocales().get(0).toLanguageTag();
    }
}
