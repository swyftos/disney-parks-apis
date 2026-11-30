package org.chromium.net.impl;

import android.content.Context;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Process;
import internal.org.jni_zero.CalledByNative;
import org.chromium.base.TraceEvent;
import org.chromium.net.NetworkChangeNotifier;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class CronetLibraryLoader {
    private static final Object a = new Object();
    private static boolean b;
    private static final String c;
    private static final String d;
    private static boolean e;
    public static final String f;
    private static final HandlerThread g;
    private static final ConditionVariable h;
    private static final ConditionVariable i;

    interface a {
        void a(int i);

        void b(boolean z);

        String c();

        void d(int i);
    }

    static {
        String str = "cronet." + ImplVersion.getCronetVersion();
        c = str;
        d = str + "_for_testing";
        f = CronetLibraryLoader.class.getSimpleName();
        g = new HandlerThread("CronetInit");
        h = new ConditionVariable();
        i = new ConditionVariable();
    }

    public static boolean b(Context context, g0 g0Var) {
        return c(context, g0Var, false);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0051 A[Catch: all -> 0x0015, TRY_LEAVE, TryCatch #2 {, blocks: (B:5:0x0009, B:7:0x000d, B:14:0x0018, B:16:0x002c, B:19:0x003f, B:27:0x004e, B:26:0x004b, B:29:0x0051, B:32:0x005f, B:40:0x006e, B:39:0x006b, B:41:0x006f, B:44:0x0089, B:45:0x008c, B:47:0x009e, B:48:0x00b9, B:52:0x00c0, B:53:0x00d7, B:60:0x00e3, B:59:0x00e0, B:30:0x0057, B:17:0x0032, B:42:0x0075, B:36:0x0066, B:23:0x0046, B:56:0x00db), top: B:74:0x0009, outer: #3, inners: #0, #1, #4, #5, #6, #8 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x005f A[Catch: all -> 0x0015, TRY_ENTER, TRY_LEAVE, TryCatch #2 {, blocks: (B:5:0x0009, B:7:0x000d, B:14:0x0018, B:16:0x002c, B:19:0x003f, B:27:0x004e, B:26:0x004b, B:29:0x0051, B:32:0x005f, B:40:0x006e, B:39:0x006b, B:41:0x006f, B:44:0x0089, B:45:0x008c, B:47:0x009e, B:48:0x00b9, B:52:0x00c0, B:53:0x00d7, B:60:0x00e3, B:59:0x00e0, B:30:0x0057, B:17:0x0032, B:42:0x0075, B:36:0x0066, B:23:0x0046, B:56:0x00db), top: B:74:0x0009, outer: #3, inners: #0, #1, #4, #5, #6, #8 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x006f A[Catch: all -> 0x0015, TRY_LEAVE, TryCatch #2 {, blocks: (B:5:0x0009, B:7:0x000d, B:14:0x0018, B:16:0x002c, B:19:0x003f, B:27:0x004e, B:26:0x004b, B:29:0x0051, B:32:0x005f, B:40:0x006e, B:39:0x006b, B:41:0x006f, B:44:0x0089, B:45:0x008c, B:47:0x009e, B:48:0x00b9, B:52:0x00c0, B:53:0x00d7, B:60:0x00e3, B:59:0x00e0, B:30:0x0057, B:17:0x0032, B:42:0x0075, B:36:0x0066, B:23:0x0046, B:56:0x00db), top: B:74:0x0009, outer: #3, inners: #0, #1, #4, #5, #6, #8 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0089 A[Catch: all -> 0x0015, TRY_ENTER, TryCatch #2 {, blocks: (B:5:0x0009, B:7:0x000d, B:14:0x0018, B:16:0x002c, B:19:0x003f, B:27:0x004e, B:26:0x004b, B:29:0x0051, B:32:0x005f, B:40:0x006e, B:39:0x006b, B:41:0x006f, B:44:0x0089, B:45:0x008c, B:47:0x009e, B:48:0x00b9, B:52:0x00c0, B:53:0x00d7, B:60:0x00e3, B:59:0x00e0, B:30:0x0057, B:17:0x0032, B:42:0x0075, B:36:0x0066, B:23:0x0046, B:56:0x00db), top: B:74:0x0009, outer: #3, inners: #0, #1, #4, #5, #6, #8 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x009e A[Catch: all -> 0x0015, TryCatch #2 {, blocks: (B:5:0x0009, B:7:0x000d, B:14:0x0018, B:16:0x002c, B:19:0x003f, B:27:0x004e, B:26:0x004b, B:29:0x0051, B:32:0x005f, B:40:0x006e, B:39:0x006b, B:41:0x006f, B:44:0x0089, B:45:0x008c, B:47:0x009e, B:48:0x00b9, B:52:0x00c0, B:53:0x00d7, B:60:0x00e3, B:59:0x00e0, B:30:0x0057, B:17:0x0032, B:42:0x0075, B:36:0x0066, B:23:0x0046, B:56:0x00db), top: B:74:0x0009, outer: #3, inners: #0, #1, #4, #5, #6, #8 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c0 A[Catch: all -> 0x0015, TRY_ENTER, TryCatch #2 {, blocks: (B:5:0x0009, B:7:0x000d, B:14:0x0018, B:16:0x002c, B:19:0x003f, B:27:0x004e, B:26:0x004b, B:29:0x0051, B:32:0x005f, B:40:0x006e, B:39:0x006b, B:41:0x006f, B:44:0x0089, B:45:0x008c, B:47:0x009e, B:48:0x00b9, B:52:0x00c0, B:53:0x00d7, B:60:0x00e3, B:59:0x00e0, B:30:0x0057, B:17:0x0032, B:42:0x0075, B:36:0x0066, B:23:0x0046, B:56:0x00db), top: B:74:0x0009, outer: #3, inners: #0, #1, #4, #5, #6, #8 }] */
    public static boolean c(Context context, g0 g0Var, boolean z) {
        jo0.c cVarB;
        String cronetVersion;
        jo0.c cVarB2;
        jo0.c cVarB3 = jo0.c.b("CronetLibraryLoader#ensureInitialized");
        try {
            synchronized (a) {
                if (b) {
                    if (cVarB3 != null) {
                        cVarB3.close();
                    }
                    return false;
                }
                org.chromium.base.d.g(new String[]{"cronet"});
                org.chromium.base.f.e(context);
                HandlerThread handlerThread = g;
                if (handlerThread.isAlive()) {
                    if (!z) {
                        cVarB = jo0.c.b("CronetLibraryLoader#ensureInitialized calling nativeInit");
                        org.chromium.base.d.c().j();
                        s0.e().b(v0.d(context));
                        if (cVarB != null) {
                            cVarB.close();
                        }
                        cronetVersion = ImplVersion.getCronetVersion();
                        if (cronetVersion.equals(s0.e().c())) {
                            throw new RuntimeException(String.format("Expected Cronet version number %s, actual version number %s.", cronetVersion, s0.e().c()));
                        }
                        org.chromium.base.m.j(f, "Cronet version: %s, arch: %s", cronetVersion, System.getProperty("os.arch"));
                        i();
                        TraceEvent.Q();
                        h.open();
                        b = true;
                        if (cVarB3 != null) {
                            cVarB3.close();
                        }
                        return true;
                    }
                    cVarB2 = jo0.c.b("CronetLibraryLoader#ensureInitialized loading native library");
                    g0Var.y();
                    f();
                    if (cVarB2 != null) {
                        cVarB2.close();
                    }
                    cVarB = jo0.c.b("CronetLibraryLoader#ensureInitialized calling nativeInit");
                    org.chromium.base.d.c().j();
                    s0.e().b(v0.d(context));
                    if (cVarB != null) {
                        cVarB.close();
                    }
                    cronetVersion = ImplVersion.getCronetVersion();
                    if (cronetVersion.equals(s0.e().c())) {
                        throw new RuntimeException(String.format("Expected Cronet version number %s, actual version number %s.", cronetVersion, s0.e().c()));
                    }
                    org.chromium.base.m.j(f, "Cronet version: %s, arch: %s", cronetVersion, System.getProperty("os.arch"));
                    i();
                    TraceEvent.Q();
                    h.open();
                    b = true;
                    if (cVarB3 != null) {
                        cVarB3.close();
                    }
                    return true;
                }
                jo0.c cVarB4 = jo0.c.b("CronetLibraryLoader#ensureInitialized starting init thread");
                try {
                    handlerThread.start();
                    h(new Runnable() { // from class: org.chromium.net.impl.r0
                        @Override // java.lang.Runnable
                        public final void run() {
                            CronetLibraryLoader.e();
                        }
                    });
                    if (cVarB4 != null) {
                        cVarB4.close();
                    }
                    if (!z) {
                        cVarB = jo0.c.b("CronetLibraryLoader#ensureInitialized calling nativeInit");
                        org.chromium.base.d.c().j();
                        s0.e().b(v0.d(context));
                        if (cVarB != null) {
                            cVarB.close();
                        }
                        cronetVersion = ImplVersion.getCronetVersion();
                        if (cronetVersion.equals(s0.e().c())) {
                            throw new RuntimeException(String.format("Expected Cronet version number %s, actual version number %s.", cronetVersion, s0.e().c()));
                        }
                        org.chromium.base.m.j(f, "Cronet version: %s, arch: %s", cronetVersion, System.getProperty("os.arch"));
                        i();
                        TraceEvent.Q();
                        h.open();
                        b = true;
                        if (cVarB3 != null) {
                            cVarB3.close();
                        }
                        return true;
                    }
                    cVarB2 = jo0.c.b("CronetLibraryLoader#ensureInitialized loading native library");
                    try {
                        g0Var.y();
                        f();
                        if (cVarB2 != null) {
                            cVarB2.close();
                        }
                        cVarB = jo0.c.b("CronetLibraryLoader#ensureInitialized calling nativeInit");
                        try {
                            org.chromium.base.d.c().j();
                            s0.e().b(v0.d(context));
                            if (cVarB != null) {
                                cVarB.close();
                            }
                            cronetVersion = ImplVersion.getCronetVersion();
                            if (cronetVersion.equals(s0.e().c())) {
                                throw new RuntimeException(String.format("Expected Cronet version number %s, actual version number %s.", cronetVersion, s0.e().c()));
                            }
                            org.chromium.base.m.j(f, "Cronet version: %s, arch: %s", cronetVersion, System.getProperty("os.arch"));
                            i();
                            TraceEvent.Q();
                            h.open();
                            b = true;
                            if (cVarB3 != null) {
                                cVarB3.close();
                            }
                            return true;
                        } catch (Throwable th) {
                            if (cVarB != null) {
                                try {
                                    cVarB.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        if (cVarB2 != null) {
                            try {
                                cVarB2.close();
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                        }
                        throw th3;
                    }
                } catch (Throwable th5) {
                    if (cVarB4 != null) {
                        try {
                            cVarB4.close();
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                        }
                    }
                    throw th5;
                }
                throw th;
            }
        } catch (Throwable th7) {
            if (cVarB3 != null) {
                try {
                    cVarB3.close();
                } catch (Throwable th8) {
                    th7.addSuppressed(th8);
                }
            }
            throw th7;
        }
    }

    private static int d() {
        int i2;
        String strA = n.a("debug.cronet.trace_netlog", "heavily_redacted");
        if (strA.equals("heavily_redacted")) {
            i2 = 0;
        } else if (strA.equals("on")) {
            i2 = 1;
        } else if (strA.equals("include_sensitive")) {
            i2 = 2;
        } else if (strA.equals("everything")) {
            i2 = 3;
        } else {
            org.chromium.base.m.q(f, "Unknown value for %s system property, ignoring: %s", "debug.cronet.trace_netlog", strA);
            i2 = 0;
        }
        if (i2 > 0) {
            String strB = m.a().b();
            if (!strB.equals("userdebug") && !strB.equals("eng") && (2 & org.chromium.base.f.d().getApplicationInfo().flags) == 0) {
                org.chromium.base.m.q(f, "Ignoring requested Cronet trace netlog capture mode (%s=%s) because neither the device nor app are debuggable", "debug.cronet.trace_netlog", strA);
                return 0;
            }
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void e() {
        jo0.c cVarB = jo0.c.b("CronetLibraryLoader#initializeOnInitThread");
        try {
            k1.a(org.chromium.base.f.d(), l1.M());
            i.open();
            NetworkChangeNotifier.init();
            NetworkChangeNotifier.m(new org.chromium.net.d0(), false);
            int iD = d();
            jo0.c cVarB2 = jo0.c.b("CronetLibraryLoader#initializeOnInitThread waiting on library load");
            try {
                h.block();
                if (cVarB2 != null) {
                    cVarB2.close();
                }
                jo0.c cVarB3 = jo0.c.b("CronetLibraryLoader#ensureInitialized calling cronetInitOnInitThread");
                try {
                    s0.e().a(iD);
                    if (cVarB3 != null) {
                        cVarB3.close();
                    }
                    if (cVarB != null) {
                        cVarB.close();
                    }
                } catch (Throwable th) {
                    if (cVarB3 != null) {
                        try {
                            cVarB3.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                if (cVarB2 != null) {
                    try {
                        cVarB2.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        } catch (Throwable th5) {
            if (cVarB != null) {
                try {
                    cVarB.close();
                } catch (Throwable th6) {
                    th5.addSuppressed(th6);
                }
            }
            throw th5;
        }
    }

    @CalledByNative
    private static void ensureInitializedFromNative() {
        c(org.chromium.base.f.d(), null, true);
    }

    public static void f() {
        if (!e) {
            System.loadLibrary(c);
        } else {
            System.loadLibrary(d);
            s0.e().d(-2);
        }
    }

    private static boolean g() {
        return g.getLooper() == Looper.myLooper();
    }

    @CalledByNative
    private static byte[] getBaseFeatureOverrides() {
        return org.chromium.net.httpflags.a.d(k1.a(org.chromium.base.f.d(), l1.M())).toByteArray();
    }

    @CalledByNative
    private static String getDefaultUserAgent() {
        return x1.b(org.chromium.base.f.d());
    }

    public static void h(Runnable runnable) {
        if (g()) {
            runnable.run();
        } else {
            new Handler(g.getLooper()).post(runnable);
        }
    }

    private static void i() {
        int i2;
        if (e) {
            return;
        }
        if (org.chromium.base.m.l("chromium", 2)) {
            i2 = -2;
        } else if (!org.chromium.base.m.l("chromium", 3)) {
            return;
        } else {
            i2 = -1;
        }
        s0.e().d(i2);
    }

    @CalledByNative
    private static void setNetworkThreadPriorityOnNetworkThread(int i2) {
        org.chromium.base.m.a(f, "Setting network thread priority to " + i2, new Object[0]);
        Process.setThreadPriority(i2);
    }
}
