package com.baidu.xclient.gdid.g;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.b.a.c;
import com.baidu.mshield.b.f.d;
import com.baidu.mshield.b.f.e;
import com.baidu.xclient.gdid.f;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class b {
    public static String a;
    public String b = f.a;

    public b(Context context) {
    }

    public static synchronized b a(Context context) {
        return new b(context);
    }

    public final void b() {
        try {
            a = new String(d.a(Base64.decode(this.b, 0), com.baidu.mshield.b.f.a.a(16)));
        } catch (Throwable th2) {
            com.baidu.xclient.gdid.k.d.a(th2);
        }
    }

    public final String a() {
        if (TextUtils.isEmpty(a)) {
            b();
        }
        return a;
    }

    public String a(String str, String str2) {
        String str3 = com.baidu.xclient.gdid.d.c;
        String str4 = com.baidu.xclient.gdid.d.d;
        String strA = "";
        if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        StringBuilder sb = new StringBuilder();
        try {
            strA = a(str3, str4, jCurrentTimeMillis);
        } catch (Throwable th2) {
            com.baidu.xclient.gdid.k.d.a(th2);
        }
        sb.append(a());
        sb.append(str);
        sb.append(250);
        sb.append("/");
        sb.append(str3);
        sb.append("/");
        sb.append(jCurrentTimeMillis);
        sb.append("/");
        sb.append(strA);
        sb.append("?skey=");
        sb.append(str2);
        return sb.toString();
    }

    public String a(String str, String str2, long j) {
        try {
            return e.a(str + j + str2);
        } catch (Throwable th2) {
            com.baidu.xclient.gdid.k.d.a(th2);
            return "";
        }
    }

    public byte[] a(byte[] bArr, String str) {
        byte[] bArrA;
        try {
            bArrA = c.a(str.getBytes("utf-8"));
        } catch (Throwable th2) {
            com.baidu.xclient.gdid.k.d.a(th2);
            bArrA = null;
        }
        return d.b(bArrA, bArr);
    }
}
