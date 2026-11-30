package com.threatmetrix.TrustDefender;

import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.lang.reflect.InvocationTargetException;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes6.dex */
public class gggdgd extends WebChromeClient {

    /* JADX INFO: renamed from: b04150415ЕЕЕ0415, reason: contains not printable characters */
    public static int f1371b041504150415 = 76;

    /* JADX INFO: renamed from: b0415Е0415ЕЕ0415, reason: contains not printable characters */
    public static int f1372b041504150415 = 1;

    /* JADX INFO: renamed from: bЕ04150415ЕЕ0415, reason: contains not printable characters */
    public static int f1373b041504150415 = 2;

    /* JADX INFO: renamed from: bЕЕ0415ЕЕ0415, reason: contains not printable characters */
    public static int f1374b04150415;

    /* JADX INFO: renamed from: b0415ЕЕЕЕ0415, reason: contains not printable characters */
    private final kmkkkk f1375b04150415;

    /* JADX INFO: renamed from: bЕ0415ЕЕЕ0415, reason: contains not printable characters */
    private final String f1376b04150415 = kkmkkk.m6355b041D041D041D(gggdgd.class);

    public gggdgd(kmkkkk kmkkkkVar) {
        this.f1375b04150415 = kmkkkkVar;
    }

    /* JADX INFO: renamed from: b0413ГГ0413Г04130413, reason: contains not printable characters */
    public static int m6203b0413041304130413() {
        return 65;
    }

    /* JADX INFO: renamed from: bГГГ0413Г04130413, reason: contains not printable characters */
    public static int m6204b041304130413() {
        return 2;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) throws Exception {
        String str3 = this.f1376b04150415;
        StringBuilder sb = new StringBuilder();
        String strM6267b043704370437 = wjjjjj.m6267b043704370437("\bӲW\\]nӷӸӹ^cduӾ", (char) 219, '7', (char) 0);
        Class cls = Character.TYPE;
        try {
            sb.append((String) gdddgd.class.getMethod(strM6267b043704370437, String.class, cls, cls).invoke(null, "++\b2\u0001-'58lnft", Character.valueOf(AbstractJsonLexerKt.END_LIST), (char) 1));
            sb.append(str2);
            kkmkkk.i(str3, sb.toString());
            kmkkkk kmkkkkVar = this.f1375b04150415;
            int i = f1371b041504150415;
            if (((f1372b041504150415 + i) * i) % m6204b041304130413() != f1374b04150415) {
                f1371b041504150415 = m6203b0413041304130413();
                f1374b04150415 = 71;
            }
            kmkkkkVar.getString(str2);
            jsResult.confirm();
            return true;
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }
}
