package com.baidu.mshield.x6.b;

import android.content.Context;
import android.content.SharedPreferences;
import com.baidu.mshield.ac.F;
import com.baidu.mshield.x6.f.f;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class c {
    public SharedPreferences a;
    public SharedPreferences.Editor b;

    public c(Context context) {
        try {
            SharedPreferences platformSharedSharedPreferences = F.getInstance().getPlatformSharedSharedPreferences(context);
            this.a = platformSharedSharedPreferences;
            this.b = platformSharedSharedPreferences.edit();
        } catch (Throwable th2) {
            f.b(th2);
        }
    }

    public void a(String str) {
        this.b.putString("xytk", str);
        this.b.commit();
    }

    public String b() {
        return this.a.getString("xytk", "");
    }

    public String c() {
        return this.a.getString("xytk2", "");
    }

    public void d(String str) {
        this.b.putString("xytkrt", str);
        this.b.commit();
    }

    public String e() {
        return this.a.getString("xytk_m", "");
    }

    public String f() {
        return this.a.getString("xytkrt", "");
    }

    public void b(String str) {
        this.b.putString("xytk2", str);
        this.b.commit();
    }

    public void c(String str) {
        this.b.putString("xytkrt2", str);
        this.b.commit();
    }

    public String a() {
        return this.a.getString("wmcudd", "");
    }

    public String d() {
        return this.a.getString("xytkrt2", "");
    }
}
