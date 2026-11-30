package ld;

import com.adobe.marketing.mobile.LoggingMode;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class t {
    private static LoggingMode a = LoggingMode.ERROR;

    public static void a(String str, String str2, String str3, Object... objArr) {
        u uVarG = k0.f().g();
        if (uVarG == null || a.f26id < LoggingMode.DEBUG.f26id) {
            return;
        }
        try {
            uVarG.a(str + "/" + str2, String.format(str3, objArr));
        } catch (Exception unused) {
            uVarG.a(str2, str3);
        }
    }

    public static void b(String str, String str2, String str3, Object... objArr) {
        u uVarG = k0.f().g();
        if (uVarG == null || a.ordinal() < LoggingMode.ERROR.f26id) {
            return;
        }
        try {
            uVarG.c(str + "/" + str2, String.format(str3, objArr));
        } catch (Exception unused) {
            uVarG.c(str2, str3);
        }
    }

    public static LoggingMode c() {
        return a;
    }

    public static void d(LoggingMode loggingMode) {
        a = loggingMode;
    }

    public static void e(String str, String str2, String str3, Object... objArr) {
        u uVarG = k0.f().g();
        if (uVarG == null || a.f26id < LoggingMode.VERBOSE.f26id) {
            return;
        }
        try {
            uVarG.b(str + "/" + str2, String.format(str3, objArr));
        } catch (Exception unused) {
            uVarG.b(str2, str3);
        }
    }

    public static void f(String str, String str2, String str3, Object... objArr) {
        u uVarG = k0.f().g();
        if (uVarG == null || a.ordinal() < LoggingMode.WARNING.f26id) {
            return;
        }
        try {
            uVarG.d(str + "/" + str2, String.format(str3, objArr));
        } catch (Exception unused) {
            uVarG.d(str2, str3);
        }
    }
}
