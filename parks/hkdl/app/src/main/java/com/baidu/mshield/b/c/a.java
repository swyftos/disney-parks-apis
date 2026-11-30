package com.baidu.mshield.b.c;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class a {
    public static int a = -1;

    static {
        new ThreadLocal();
    }

    public static void a(int i, String str) {
    }

    public static void b(String str) {
        int i = a;
        if (i == -1 || i == 0 || i == 1) {
            a(1, str);
        }
    }

    public static void c(String str) {
        int i = a;
        if (i == -1 || i == 0 || i == 1 || i == 2) {
            a(2, str);
        }
    }

    public static void a(Throwable th2) {
    }

    public static void a(String str) {
        b(str);
    }
}
