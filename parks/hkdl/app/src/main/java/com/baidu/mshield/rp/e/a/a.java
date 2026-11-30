package com.baidu.mshield.rp.e.a;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mshield.utility.d;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class a {
    public Context a;

    public a(Context context) {
        this.a = context;
    }

    public boolean a(String str, String str2, String str3) {
        String str4;
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        com.baidu.mshield.b.c.a.b("report from" + str3);
        com.baidu.mshield.b.c.a.b("sj-trigger report" + str);
        try {
            if (TextUtils.isEmpty(str2)) {
                str4 = null;
            } else {
                str4 = "&topic=" + str2;
            }
            String str5 = str4;
            String str6 = com.baidu.mshield.utility.a.f(this.a) + "p/1/r";
            com.baidu.mshield.b.c.a.b("sj-trigger report" + str6);
            String strA = d.a(this.a, str6, str, false, false, str5);
            return !TextUtils.isEmpty(strA) && new JSONObject(strA).getInt("response") == 1;
        } catch (Throwable th2) {
            com.baidu.mshield.utility.a.a(th2);
            return true;
        }
    }

    public void a() {
        try {
            JSONObject jSONObject = new JSONObject(d.a(this.a, com.baidu.mshield.utility.a.f(this.a) + "p/1/rs", false, true)).getJSONObject("c");
            com.baidu.mshield.sharedpreferences.a aVarA = com.baidu.mshield.sharedpreferences.a.a(this.a);
            int iOptInt = jSONObject.optInt("n");
            if (iOptInt > 0) {
                aVarA.i(iOptInt);
            }
            int iOptInt2 = jSONObject.optInt("i");
            if (iOptInt2 > 0) {
                aVarA.m(iOptInt2);
            }
            int iOptInt3 = jSONObject.optInt("i2");
            if (iOptInt3 > 0) {
                aVarA.l(iOptInt3);
            }
            int iOptInt4 = jSONObject.optInt("w");
            if (iOptInt4 > 0) {
                aVarA.h(iOptInt4);
            }
            if (jSONObject.optInt("s1") > 0) {
                aVarA.j(jSONObject.optInt("s1"));
            }
            int iOptInt5 = jSONObject.optInt("s2");
            if (iOptInt5 > 0) {
                aVarA.f(iOptInt5);
            }
            int iOptInt6 = jSONObject.optInt("t");
            if (iOptInt6 > 0) {
                aVarA.k(iOptInt6);
            }
            int iOptInt7 = jSONObject.optInt("l1");
            if (iOptInt7 > 0) {
                aVarA.n(iOptInt7);
            }
            int iOptInt8 = jSONObject.optInt("l2");
            if (iOptInt8 > 0) {
                aVarA.o(iOptInt8);
            }
        } catch (Throwable th2) {
            com.baidu.mshield.utility.a.a(th2);
        }
    }
}
