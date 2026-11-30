package com.baidu.sec.privacy.b;

import android.content.Context;
import com.baidu.sec.privacy.c;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class b {
    public static Context a;
    public static boolean b;
    public static com.baidu.sec.privacy.a c;
    public static c d;
    public static boolean e;

    public static void a(Context context, String str, com.baidu.sec.privacy.a aVar) {
        c = aVar;
        a(context, str);
    }

    public static com.baidu.sec.privacy.a b() {
        return c;
    }

    public static c c() {
        return d;
    }

    public static boolean d() {
        return e;
    }

    public static void a(Context context, String str) {
        if (b) {
            return;
        }
        try {
            e = false;
            a(context, str, false, null);
        } catch (Throwable th2) {
            com.baidu.sec.privacy.f.c.a(th2);
        }
    }

    public static void a(Context context, String str, boolean z, c cVar) {
        if (b) {
            return;
        }
        try {
            b = true;
            a = context.getApplicationContext();
            d = cVar;
            e = z;
            com.baidu.sec.privacy.d.b.a(str, z, cVar);
            com.baidu.sec.privacy.d.a.b(str);
        } catch (Throwable th2) {
            com.baidu.sec.privacy.f.c.a(th2);
        }
    }

    public static a a(Context context) {
        return com.baidu.sec.privacy.e.a.a(context);
    }

    public static Context a() {
        return a;
    }

    public static void a(boolean z) {
        try {
            com.baidu.sec.privacy.f.c.a(z);
        } catch (Throwable th2) {
            com.baidu.sec.privacy.f.c.a(th2);
        }
    }
}
