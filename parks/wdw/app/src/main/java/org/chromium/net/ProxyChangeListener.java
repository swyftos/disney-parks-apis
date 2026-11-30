package org.chromium.net;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.ProxyInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.disney.wdpro.my_plans_ui.BuildConfig;
import internal.org.jni_zero.CalledByNative;
import java.util.Locale;
import org.chromium.base.TraceEvent;

/* JADX INFO: loaded from: classes10.dex */
public class ProxyChangeListener {
    private final Looper a;
    private final Handler b;
    private long c;
    private c d;
    private BroadcastReceiver e;

    interface a {
        void a(long j);

        void b(long j, String str, int i, String str2, String[] strArr);
    }

    private static class b {
        public static final b e = new b("", 0, "", new String[0]);
        public final String a;
        public final int b;
        public final String c;
        public final String[] d;

        public b(String str, int i, String str2, String[] strArr) {
            this.a = str;
            this.b = i;
            this.c = str2;
            this.d = strArr;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b b(ProxyInfo proxyInfo) {
            if (proxyInfo == null) {
                return null;
            }
            String host = proxyInfo.getHost();
            Uri pacFileUrl = proxyInfo.getPacFileUrl();
            if (host == null) {
                host = "";
            }
            return new b(host, proxyInfo.getPort(), Uri.EMPTY.equals(pacFileUrl) ? null : pacFileUrl.toString(), proxyInfo.getExclusionList());
        }

        public String toString() {
            return String.format(Locale.US, "ProxyConfig [mHost=\"%s\", mPort=%d, mPacUrl=%s]", (this.a.equals("localhost") || this.a.isEmpty()) ? this.a : "<redacted>", Integer.valueOf(this.b), this.c == null ? BuildConfig.VERSION_NAME : "\"<redacted>\"");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class c extends BroadcastReceiver {
        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(Intent intent) {
            ProxyChangeListener.this.j(ProxyChangeListener.f(intent));
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, final Intent intent) {
            TraceEvent traceEventB0 = TraceEvent.b0("ProxyChangeListener.ProxyReceiver#onReceive");
            try {
                zp0.b.a("Net.ProxyChangeListener.ReflectedCall", false);
                if ("android.intent.action.PROXY_CHANGE".equals(intent.getAction())) {
                    ProxyChangeListener.this.l(new Runnable() { // from class: org.chromium.net.z
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.b(intent);
                        }
                    });
                }
                if (traceEventB0 != null) {
                    traceEventB0.close();
                }
            } catch (Throwable th) {
                if (traceEventB0 != null) {
                    try {
                        traceEventB0.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        private c() {
        }
    }

    private ProxyChangeListener() {
        Looper looperMyLooper = Looper.myLooper();
        this.a = looperMyLooper;
        this.b = new Handler(looperMyLooper);
    }

    @CalledByNative
    public static ProxyChangeListener create() {
        return new ProxyChangeListener();
    }

    private void e() {
        if (sm0.a.a && !i()) {
            throw new IllegalStateException("Must be called on ProxyChangeListener thread.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static b f(Intent intent) {
        TraceEvent traceEventB0 = TraceEvent.b0("ProxyChangeListener#extractNewProxy");
        try {
            Bundle extras = intent.getExtras();
            if (extras == null) {
                if (traceEventB0 != null) {
                    traceEventB0.close();
                }
                return null;
            }
            b bVarB = b.b((ProxyInfo) extras.get("android.intent.extra.PROXY_INFO"));
            if (traceEventB0 != null) {
                traceEventB0.close();
            }
            return bVarB;
        } catch (Throwable th) {
            if (traceEventB0 != null) {
                try {
                    traceEventB0.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    private b g(Intent intent) {
        TraceEvent traceEventB0 = TraceEvent.b0("ProxyChangeListener#getProxyConfig");
        try {
            b bVarB = b.b(((ConnectivityManager) org.chromium.base.f.d().getSystemService("connectivity")).getDefaultProxy());
            if (bVarB == null) {
                b bVar = b.e;
                if (traceEventB0 != null) {
                    traceEventB0.close();
                }
                return bVar;
            }
            if (!bVarB.a.equals("localhost") || bVarB.b != -1) {
                if (traceEventB0 != null) {
                    traceEventB0.close();
                }
                return bVarB;
            }
            b bVarF = f(intent);
            org.chromium.base.m.j("ProxyChangeListener", "configFromConnectivityManager = %s, configFromIntent = %s", bVarB, bVarF);
            if (bVarF == null) {
                if (traceEventB0 != null) {
                    traceEventB0.close();
                }
                return null;
            }
            b bVar2 = new b(bVarF.a, bVarF.b, bVarB.c, bVarB.d);
            if (traceEventB0 != null) {
                traceEventB0.close();
            }
            return bVar2;
        } catch (Throwable th) {
            if (traceEventB0 != null) {
                try {
                    traceEventB0.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @CalledByNative
    public static String getProperty(String str) {
        return System.getProperty(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(Intent intent) {
        j(g(intent));
    }

    private boolean i() {
        return this.a == Looper.myLooper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(b bVar) {
        TraceEvent traceEventB0 = TraceEvent.b0("ProxyChangeListener#proxySettingsChanged");
        try {
            e();
            if (this.c == 0) {
                if (traceEventB0 != null) {
                    traceEventB0.close();
                }
            } else {
                if (bVar != null) {
                    b0.c().b(this.c, bVar.a, bVar.b, bVar.c, bVar.d);
                } else {
                    b0.c().a(this.c);
                }
                if (traceEventB0 != null) {
                    traceEventB0.close();
                }
            }
        } catch (Throwable th) {
            if (traceEventB0 == null) {
                throw th;
            }
            try {
                traceEventB0.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    private void k() {
        e();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PROXY_CHANGE");
        this.d = new c();
        if (!org.chromium.base.f.g()) {
            org.chromium.base.f.i(org.chromium.base.f.d(), this.d, new IntentFilter());
        }
        this.e = new x(this);
        org.chromium.base.f.j(org.chromium.base.f.d(), this.e, intentFilter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(Runnable runnable) {
        if (i()) {
            runnable.run();
        } else {
            this.b.post(runnable);
        }
    }

    private void m() {
        e();
        org.chromium.base.f.d().unregisterReceiver(this.d);
        if (this.e != null) {
            org.chromium.base.f.d().unregisterReceiver(this.e);
        }
        this.d = null;
        this.e = null;
    }

    void n(final Intent intent) {
        l(new Runnable() { // from class: org.chromium.net.y
            @Override // java.lang.Runnable
            public final void run() {
                this.a.h(intent);
            }
        });
    }

    @CalledByNative
    public void start(long j) {
        TraceEvent traceEventB0 = TraceEvent.b0("ProxyChangeListener.start");
        try {
            e();
            this.c = j;
            k();
            if (traceEventB0 != null) {
                traceEventB0.close();
            }
        } catch (Throwable th) {
            if (traceEventB0 != null) {
                try {
                    traceEventB0.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @CalledByNative
    public void stop() {
        e();
        this.c = 0L;
        m();
    }
}
