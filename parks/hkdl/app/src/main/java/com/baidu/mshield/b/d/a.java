package com.baidu.mshield.b.d;

import android.content.Context;
import android.os.Handler;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class a {
    public b a;
    public Context b;

    public a(Context context, Handler handler) {
        try {
            this.b = context;
            this.a = new b(context, handler);
        } catch (Throwable th2) {
            com.baidu.mshield.b.c.a.a(th2);
        }
    }

    public String a() {
        return this.a.a();
    }

    public String a(String str, byte[] bArr) throws Throwable {
        if (str != null) {
            return !com.baidu.mshield.b.e.a.d(this.b) ? "" : this.a.a(str, bArr);
        }
        throw new IllegalArgumentException("postToServerForm request null");
    }
}
