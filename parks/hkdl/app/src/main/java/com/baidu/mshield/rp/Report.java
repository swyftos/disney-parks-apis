package com.baidu.mshield.rp;

import android.content.Context;
import com.baidu.mshield.utility.b;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class Report {
    private static Report mReporter;
    private Context mContext;

    private Report(Context context) {
        this.mContext = context.getApplicationContext();
    }

    public static synchronized Report getInstance(Context context) {
        try {
            if (mReporter == null) {
                mReporter = new Report(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return mReporter;
    }

    public void fr() {
        try {
            b.a(this.mContext).a();
        } catch (Throwable th2) {
            com.baidu.mshield.utility.a.a(th2);
        }
    }

    public void i(String str, String str2, String str3, String str4, String str5) {
        try {
            com.baidu.mshield.utility.a.a(this.mContext, str, str2, str3, str4, str5);
        } catch (Throwable th2) {
            com.baidu.mshield.utility.a.a(th2);
        }
    }

    public void n() {
        try {
            b.a(this.mContext).c();
        } catch (Throwable th2) {
            com.baidu.mshield.utility.a.a(th2);
        }
    }

    public void r(boolean z) {
        try {
            b.a(this.mContext).a(z);
        } catch (Throwable th2) {
            com.baidu.mshield.utility.a.a(th2);
        }
    }

    public void s(String str) {
        try {
            com.baidu.mshield.b.c.a.b("send log : " + str);
            com.baidu.mshield.utility.a.b(this.mContext, str);
        } catch (Throwable th2) {
            com.baidu.mshield.utility.a.a(th2);
        }
    }

    public void sr(String str) {
        try {
            com.baidu.mshield.b.c.a.b("send log : " + str);
            b.a(this.mContext).a(str);
        } catch (Throwable th2) {
            com.baidu.mshield.utility.a.a(th2);
        }
    }

    public void w(String str) {
        try {
            com.baidu.mshield.utility.a.a(this.mContext, str);
        } catch (Throwable th2) {
            com.baidu.mshield.utility.a.a(th2);
        }
    }
}
