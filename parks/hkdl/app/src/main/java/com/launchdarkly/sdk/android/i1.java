package com.launchdarkly.sdk.android;

import android.util.Base64;
import com.launchdarkly.sdk.LDContext;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class i1 {
    private static final Pattern a = Pattern.compile("^[-a-zA-Z0-9._]+$");

    /* JADX INFO: Add missing generic type declarations: [T] */
    class a<T> implements jf0.b<T> {
        a() {
        }

        @Override // jf0.b
        public void onError(Throwable th) {
        }

        @Override // jf0.b
        public void onSuccess(T t) {
        }
    }

    static String a(jf0.a aVar, ff0.c cVar) {
        String[][] strArr = {new String[]{"applicationId", "application-id", aVar.a()}, new String[]{"applicationName", "application-name", aVar.b()}, new String[]{"applicationVersion", "application-version", aVar.c()}, new String[]{"applicationVersionName", "application-version-name", aVar.d()}};
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 4; i++) {
            String[] strArr2 = strArr[i];
            String str = strArr2[0];
            String str2 = strArr2[1];
            String str3 = strArr2[2];
            if (str3 != null) {
                Object objL = l(str3);
                if (objL != null) {
                    cVar.p("Value of ApplicationInfo.{} was invalid. {}", str, objL);
                } else {
                    arrayList.add(str2 + "/" + str3);
                }
            }
        }
        return String.join(" ", arrayList);
    }

    private static void b(ff0.c cVar, Throwable th, boolean z, String str, Object... objArr) {
        String str2 = str + " - {}";
        Object objB = ff0.e.b(th);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + 1);
        objArrCopyOf[objArr.length] = objB;
        if (z) {
            cVar.h(str2, objArrCopyOf);
        } else {
            cVar.q(str2, objArrCopyOf);
        }
        cVar.a(ff0.e.c(th));
    }

    static void c(ff0.c cVar, Throwable th, String str, Object... objArr) {
        b(cVar, th, true, str, objArr);
    }

    static void d(ff0.c cVar, Throwable th, String str, Object... objArr) {
        b(cVar, th, false, str, objArr);
    }

    static nf0.d e(jf0.c cVar) {
        jf0.j jVarG = cVar.g();
        HashMap map = new HashMap();
        for (Map.Entry<String, String> entry : jVarG.b()) {
            map.put(entry.getKey(), entry.getValue());
        }
        jVarG.c();
        return new nf0.d(jVarG.a(), map, null, null, null, null, jVarG.a(), null, null);
    }

    static <T> jf0.b<T> f() {
        return new a();
    }

    public static String g(String str) {
        return str.replace(' ', '-');
    }

    static String h(LDContext lDContext) {
        return Base64.encodeToString(com.launchdarkly.sdk.json.d.b(lDContext).getBytes(), 10);
    }

    static String i(LDContext lDContext) {
        return j(com.launchdarkly.sdk.json.d.b(lDContext));
    }

    static String j(String str) {
        try {
            return Base64.encodeToString(MessageDigest.getInstance("SHA-256").digest(str.getBytes(Charset.forName("UTF-8"))), 10);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    public static String k(LDContext lDContext) {
        return j(lDContext.j());
    }

    public static String l(String str) {
        if (str.isEmpty()) {
            return "Empty string.";
        }
        if (str.length() > 64) {
            return "Longer than 64 characters.";
        }
        if (a.matcher(str).matches()) {
            return null;
        }
        return "Contains invalid characters.";
    }
}
