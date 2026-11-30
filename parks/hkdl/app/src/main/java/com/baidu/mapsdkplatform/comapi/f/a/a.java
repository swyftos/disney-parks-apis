package com.baidu.mapsdkplatform.comapi.f.a;

import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class a implements Thread.UncaughtExceptionHandler {
    private static int a = 10240;
    private static volatile boolean b = false;
    private String c;
    private Thread.UncaughtExceptionHandler d;

    private static class b {
        private static final a a = new a();
    }

    public static a a() {
        return b.a;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th2) {
        if (b) {
            return;
        }
        b = true;
        a(th2);
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.d;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th2);
        }
    }

    private a() {
        this.c = "";
        this.d = Thread.getDefaultUncaughtExceptionHandler();
    }

    protected void a(String str) {
        this.c = str;
        if (Thread.getDefaultUncaughtExceptionHandler() instanceof a) {
            return;
        }
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    private void a(Throwable th2) {
        String str;
        if (th2 == null) {
            return;
        }
        try {
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            th2.printStackTrace(printWriter);
            Throwable cause = th2.getCause();
            if (cause != null) {
                cause.printStackTrace(printWriter);
            }
            printWriter.close();
            String string = stringWriter.toString();
            if (string.isEmpty()) {
                return;
            }
            int length = string.length();
            int i = a;
            if (length > i) {
                string = string.substring(0, i);
            }
            if (string.contains("BDMapSDKException")) {
                return;
            }
            if ((string.contains("com.baidu.platform") || string.contains("com.baidu.mapsdkplatform") || string.contains("com.baidu.baidunavis") || string.contains("com.baidu.navisdk") || string.contains("com.baidu.navcore")) && (str = this.c) != null && !str.isEmpty()) {
                com.baidu.mapsdkplatform.comapi.f.a.b.c().a(this.c + (System.currentTimeMillis() / 1000) + ".txt", string);
            }
        } catch (Exception unused) {
        }
    }
}
