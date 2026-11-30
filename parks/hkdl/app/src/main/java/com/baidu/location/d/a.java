package com.baidu.location.d;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Process;
import android.text.TextUtils;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.location.LLSInterface;
import com.baidu.location.b.b0;
import com.baidu.location.b.d;
import com.baidu.location.b.e;
import com.baidu.location.b.g;
import com.baidu.location.b.m;
import com.baidu.location.b.n;
import com.baidu.location.b.r;
import com.baidu.location.b.y;
import com.baidu.location.b.z;
import com.baidu.location.c.h;
import com.baidu.location.e.c;
import com.baidu.location.e.i;
import com.baidu.location.f;
import com.baidu.mshield.x6.EngineImpl;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public class a extends Service implements LLSInterface {
    static b a;
    private static long b;
    public static long c;
    Messenger d = null;
    private Looper e = null;
    private HandlerThread f = null;
    private boolean g = true;
    private int h = 0;
    private boolean i = true;

    /* JADX INFO: renamed from: com.baidu.location.d.a$a, reason: collision with other inner class name */
    @Instrumented
    class RunnableC0080a implements Runnable {
        final /* synthetic */ WeakReference a;

        RunnableC0080a(WeakReference weakReference) {
            this.a = weakReference;
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = (a) this.a.get();
            if (aVar == null || aVar.h != 3) {
                return;
            }
            LogInstrumentation.d("baidu_location_service", "baidu location service force stopped ...");
            aVar.i = false;
            aVar.b();
        }
    }

    public static class b extends Handler {
        private final WeakReference<a> a;

        public b(Looper looper, a aVar) {
            super(looper);
            this.a = new WeakReference<>(aVar);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            a aVar = this.a.get();
            if (aVar == null) {
                return;
            }
            if (f.isServing) {
                int i = message.what;
                if (i == 11) {
                    aVar.a(message);
                } else if (i == 12) {
                    aVar.b(message);
                } else if (i == 15) {
                    aVar.c(message);
                } else if (i == 22) {
                    r.c().b(message);
                } else if (i == 41) {
                    r.c().i();
                } else if (i == 401) {
                    try {
                        message.getData();
                    } catch (Exception unused) {
                    }
                } else if (i == 406) {
                    m.a().e();
                } else if (i == 705) {
                    d.a().a(message.getData().getBoolean("foreground"));
                }
            }
            if (message.what == 1) {
                aVar.b();
            }
            if (message.what == 0) {
                aVar.a();
            }
            super.handleMessage(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        com.baidu.location.c.f.a().e();
        com.baidu.location.b.b.a().f();
        h.a().d();
        r.c().e();
        m.a().c();
        if (this.i) {
            b0.d();
        }
        d.a().b();
        try {
            z.a().d();
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.h = 4;
        if (this.g) {
            return;
        }
        Process.killProcess(Process.myPid());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Message message) {
        d.a().c(message);
    }

    public double getVersion() {
        return 9.663000106811523d;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        String string;
        String string2;
        Bundle extras = intent.getExtras();
        if (extras != null) {
            c.d = extras.getString("key");
            c.c = extras.getString("sign");
            this.g = extras.getBoolean("kill_process");
            extras.getBoolean("cache_exception");
            string = extras.getString("auth_key");
            string2 = extras.getString(EngineImpl.KEY_CUID);
            i.m0 = extras.getString("proxyHost");
            i.n0 = extras.getInt("proxyPort");
            i.o0 = extras.getString("username");
            i.p0 = extras.getString("password");
        } else {
            string = null;
            string2 = null;
        }
        if (string != null) {
            com.baidu.location.a.a.a().a(f.getServiceContext(), string);
        }
        if (!TextUtils.isEmpty(i.m0) && i.n0 != -1) {
            LBSAuthManager.getInstance(f.getServiceContext()).setProxy(i.m0, i.n0);
        }
        if (!TextUtils.isEmpty(i.o0) && !TextUtils.isEmpty(i.p0)) {
            LBSAuthManager.getInstance(f.getServiceContext()).setHttpProxyUsernameAndPassword(i.o0, i.p0);
        }
        com.baidu.location.a.a.a().a(f.getServiceContext());
        c.a().a(string2);
        return this.d.getBinder();
    }

    public void onCreate(Context context) {
        com.baidu.location.b.c.a().a(context);
        LBSAuthManager.getInstance(f.getServiceContext()).setPrivacyMode(true);
        try {
            i.J = context.getPackageName();
        } catch (Exception unused) {
        }
        b = System.currentTimeMillis();
        HandlerThread handlerThreadA = y.a();
        this.f = handlerThreadA;
        if (handlerThreadA != null) {
            this.e = handlerThreadA.getLooper();
        }
        a = this.e == null ? new b(Looper.getMainLooper(), this) : new b(this.e, this);
        c = System.currentTimeMillis();
        this.d = new Messenger(a);
        a.sendEmptyMessage(0);
        this.h = 1;
    }

    @Override // android.app.Service
    public void onDestroy() {
        try {
            a.sendEmptyMessage(1);
        } catch (Exception unused) {
            LogInstrumentation.d("baidu_location_service", "baidu location service stop exception...");
            this.i = false;
            b();
            Process.killProcess(Process.myPid());
        }
        this.h = 3;
        new Handler(Looper.getMainLooper()).postDelayed(new RunnableC0080a(new WeakReference(this)), 1000L);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        return 2;
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        LogInstrumentation.d("baidu_location_service", "baidu location service remove task...");
    }

    public boolean onUnBind(Intent intent) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        com.baidu.location.e.a.a.a().b();
        c.a();
        g.a().a(f.getServiceContext());
        e.b().b(false);
        e.b().c();
        try {
            com.baidu.location.b.b.a().e();
        } catch (Exception unused) {
        }
        n.a().a(f.getServiceContext());
        m.a().b();
        com.baidu.location.c.f.a().b();
        h.a().b();
        h.a().a(f.getServiceContext());
        r.c().d();
        this.h = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Message message) {
        d.a().b(message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Message message) {
        d.a().a(message);
    }
}
