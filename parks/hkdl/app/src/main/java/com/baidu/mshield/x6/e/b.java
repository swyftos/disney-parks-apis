package com.baidu.mshield.x6.e;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mshield.x6.EngineImpl;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class b {
    public Context a;
    public com.baidu.mshield.x6.b.b b;

    public b(Context context) {
        this.a = context;
        this.b = new com.baidu.mshield.x6.b.b(this.a);
    }

    public void a() {
        try {
            String strR = this.b.r();
            String propertyByType = EngineImpl.getInstance(this.a).getPropertyByType("arid");
            TextUtils.isEmpty("");
            if (TextUtils.isEmpty(propertyByType)) {
                propertyByType = "";
            }
            if (TextUtils.isEmpty(strR)) {
                String strA = com.baidu.mshield.b.f.e.a("" + propertyByType);
                if (!TextUtils.isEmpty(strA)) {
                    this.b.c(strA);
                }
            } else {
                String strA2 = com.baidu.mshield.b.f.e.a("" + propertyByType);
                if (!TextUtils.equals(strR, strA2)) {
                    this.b.c(strA2);
                    h.a(this.a).a(3, true);
                }
            }
            this.b.c(true);
        } catch (Throwable th2) {
            com.baidu.mshield.x6.f.f.b(th2);
        }
    }
}
