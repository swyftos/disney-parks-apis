package com.baidu.mshield;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class a {
    public SharedPreferences a;
    public SharedPreferences.Editor b;

    public a(Context context) {
        try {
            SharedPreferences sharedPreferencesC = com.baidu.mshield.sharedpreferences.a.a(context).c("msgzpfc");
            this.a = sharedPreferencesC;
            this.b = sharedPreferencesC.edit();
        } catch (Throwable th2) {
            com.baidu.mshield.b.c.a.c(th2.getMessage());
        }
    }

    public boolean a() {
        return this.a.getInt("cloud_sw", 0) == 1;
    }

    public int b() {
        return this.a.getInt("wm_in_ma_cco", 3);
    }

    public void a(String str, int i) {
        this.b.putInt("wm_in_cco" + str, i);
        this.b.commit();
    }

    public int a(String str) {
        return this.a.getInt("wm_in_cco" + str, 0);
    }
}
