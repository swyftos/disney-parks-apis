package com.threatmetrix.TrustDefender;

import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class gggdgd extends WebChromeClient {

    /* JADX INFO: renamed from: b04150415ЕЕЕ0415, reason: contains not printable characters */
    public static int f1330b041504150415 = 76;

    /* JADX INFO: renamed from: b0415Е0415ЕЕ0415, reason: contains not printable characters */
    public static int f1331b041504150415 = 1;

    /* JADX INFO: renamed from: bЕ04150415ЕЕ0415, reason: contains not printable characters */
    public static int f1332b041504150415 = 2;

    /* JADX INFO: renamed from: bЕЕ0415ЕЕ0415, reason: contains not printable characters */
    public static int f1333b04150415;

    /* JADX INFO: renamed from: b0415ЕЕЕЕ0415, reason: contains not printable characters */
    private final kmkkkk f1334b04150415;

    /* JADX INFO: renamed from: bЕ0415ЕЕЕ0415, reason: contains not printable characters */
    private final String f1335b04150415 = kkmkkk.m1514b041D041D041D(gggdgd.class);

    public gggdgd(kmkkkk kmkkkkVar) {
        this.f1334b04150415 = kmkkkkVar;
    }

    /* JADX INFO: renamed from: b0413ГГ0413Г04130413, reason: contains not printable characters */
    public static int m1362b0413041304130413() {
        return 65;
    }

    /* JADX INFO: renamed from: bГГГ0413Г04130413, reason: contains not printable characters */
    public static int m1363b041304130413() {
        return 2;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) throws Exception {
        String str3 = this.f1335b04150415;
        StringBuilder sb = new StringBuilder();
        String strM1426b043704370437 = wjjjjj.m1426b043704370437("\bӲW\\]nӷӸӹ^cduӾ", (char) 219, '7', (char) 0);
        Class cls = Character.TYPE;
        try {
            sb.append((String) gdddgd.class.getMethod(strM1426b043704370437, String.class, cls, cls).invoke(null, "++\b2\u0001-'58lnft", ']', (char) 1));
            sb.append(str2);
            kkmkkk.i(str3, sb.toString());
            kmkkkk kmkkkkVar = this.f1334b04150415;
            int i = f1330b041504150415;
            if (((f1331b041504150415 + i) * i) % m1363b041304130413() != f1333b04150415) {
                f1330b041504150415 = m1362b0413041304130413();
                f1333b04150415 = 71;
            }
            kmkkkkVar.getString(str2);
            jsResult.confirm();
            return true;
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }
}
