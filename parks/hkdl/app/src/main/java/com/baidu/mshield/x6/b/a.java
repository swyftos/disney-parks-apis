package com.baidu.mshield.x6.b;

import android.content.Context;
import android.content.SharedPreferences;
import com.baidu.mshield.x6.f.f;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class a {
    public SharedPreferences a;

    public a(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("msgzpfc", 4);
            this.a = sharedPreferences;
            sharedPreferences.edit();
        } catch (Throwable th2) {
            f.b(th2);
        }
    }

    public String a(String str) {
        return this.a.getString(str, "");
    }
}
