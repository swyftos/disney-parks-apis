package com.baidu.xclient.gdid.k;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class a {
    public static String a(Context context) {
        try {
            String strC = com.baidu.mshield.b.b.a.c(context);
            return TextUtils.isEmpty(strC) ? com.baidu.mshield.b.b.a.b(context) : strC;
        } catch (Throwable th2) {
            d.a(th2);
            return "";
        }
    }
}
