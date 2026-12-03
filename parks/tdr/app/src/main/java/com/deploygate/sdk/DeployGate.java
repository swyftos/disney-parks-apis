package com.deploygate.sdk;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.deploygate.service.IDeployGateSdkService;
import com.deploygate.service.IDeployGateSdkServiceCallback;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class DeployGate {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static DeployGate f16037A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f16038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f16039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i f16040c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final j f16042e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final e f16043f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HashSet<f> f16044g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f16045h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f16046i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private CountDownLatch f16047j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f16048k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f16049l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f16050m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f16051n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f16052o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f16053p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f16054q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f16055r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f16056s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f16057t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f16058u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f16059v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f16060w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f16061x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private IDeployGateSdkService f16062y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final IDeployGateSdkServiceCallback f16063z = new IDeployGateSdkServiceCallback.Stub() { // from class: com.deploygate.sdk.DeployGate.1

        /* JADX INFO: renamed from: com.deploygate.sdk.DeployGate$1$a */
        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ boolean f16065a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f16066b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f16067c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ boolean f16068d;

            a(boolean z4, boolean z5, String str, boolean z6) {
                this.f16065a = z4;
                this.f16066b = z5;
                this.f16067c = str;
                this.f16068d = z6;
            }

            @Override // java.lang.Runnable
            public void run() {
                for (f fVar : DeployGate.this.f16044g) {
                    fVar.c(true);
                    fVar.b(this.f16065a, this.f16066b, this.f16067c, this.f16068d);
                }
            }
        }

        /* JADX INFO: renamed from: com.deploygate.sdk.DeployGate$1$b */
        class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f16070a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f16071b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f16072c;

            b(int i5, String str, int i6) {
                this.f16070a = i5;
                this.f16071b = str;
                this.f16072c = i6;
            }

            @Override // java.lang.Runnable
            public void run() {
                Iterator it = DeployGate.this.f16044g.iterator();
                while (it.hasNext()) {
                    ((f) it.next()).a(this.f16070a, this.f16071b, this.f16072c);
                }
            }
        }

        private void S(boolean z4, boolean z5, String str, String str2, boolean z6, String str3, int i5, String str4, String str5) throws RemoteException {
            Log.v("DeployGate", "DeployGate service initialized");
            DeployGate.this.f16049l = z4;
            DeployGate.this.f16050m = z5;
            DeployGate.this.f16051n = z6;
            DeployGate.this.f16052o = str;
            DeployGate.this.f16053p = str2;
            DeployGate.this.f16046i = str3;
            DeployGate.this.f16054q = i5;
            DeployGate.this.f16055r = str4;
            DeployGate.this.f16056s = str5;
            DeployGate.this.f16041d.post(new a(z4, z5, str, z6));
            DeployGate.this.f16048k = true;
            DeployGate.this.f16043f.f(false);
            DeployGate.this.f16043f.a(DeployGate.this.f16062y);
            DeployGate.this.f16042e.setEnabled(true);
            DeployGate.this.f16042e.b(DeployGate.this.f16062y);
            DeployGate.this.f16047j.countDown();
        }

        private void V(int i5, String str, int i6, String str2) throws RemoteException {
            DeployGate.this.f16057t = true;
            DeployGate.this.f16058u = i5;
            DeployGate.this.f16059v = str;
            DeployGate.this.f16060w = i6;
            DeployGate.this.f16061x = str2;
            DeployGate.this.f16041d.post(new b(i5, str, i6));
        }

        @Override // com.deploygate.service.IDeployGateSdkServiceCallback
        public void z(String str, Bundle bundle) throws RemoteException {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if ("init".equals(str)) {
                S(bundle.getBoolean("isManaged", false), bundle.getBoolean("isAuthorized", false), bundle.getString("loginUsername"), bundle.getString("distributionUserName"), bundle.getBoolean("isStopRequested", false), bundle.getString("author"), bundle.getInt("currentRevision", 0), bundle.getString("currentDistributionId"), bundle.getString("currentDistributionTitle"));
                return;
            }
            if ("update".equals(str)) {
                V(bundle.getInt("serial"), bundle.getString("versionName"), bundle.getInt("versionCode"), bundle.getString("serialMessage"));
                return;
            }
            if ("oneshotLogcat".equals(str)) {
                DeployGate.this.P();
                return;
            }
            if (!"enableLogcat".equals(str)) {
                if ("disableLogcat".equals(str) && DeployGate.this.f16039b.c(com.deploygate.sdk.b.STREAMED_LOGCAT)) {
                    DeployGate.this.N();
                    return;
                }
                return;
            }
            if (DeployGate.this.f16039b.c(com.deploygate.sdk.b.STREAMED_LOGCAT)) {
                String string = bundle.getString("e.logcat-stream-session-key");
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                DeployGate.this.O(string);
            }
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f16041d = new Handler();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            for (f fVar : DeployGate.this.f16044g) {
                fVar.c(false);
                fVar.b(false, false, null, false);
            }
        }
    }

    class b extends BroadcastReceiver {
        b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null && DeployGate.this.f16039b.f16107b) {
                DeployGate.this.C(false);
            }
        }
    }

    class c implements ServiceConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f16076a;

        c(boolean z4) {
            this.f16076a = z4;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Log.v("DeployGate", "DeployGate service connected");
            DeployGate.this.f16062y = IDeployGateSdkService.Stub.G(iBinder);
            DeployGate.this.V(this.f16076a);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Log.v("DeployGate", "DeployGate service disconneced");
            DeployGate.this.f16062y = null;
            DeployGate.this.f16043f.b();
            DeployGate.this.f16042e.a();
        }
    }

    private DeployGate(Context context, String str, f fVar, d dVar, i iVar) {
        this.f16038a = context;
        this.f16039b = new g(context, "com.deploygate");
        this.f16040c = iVar;
        this.f16042e = iVar.f16112b ? new l(iVar.f16111a) : j.f16115a;
        this.f16043f = new e(iVar.f16111a, dVar);
        HashSet<f> hashSet = new HashSet<>();
        this.f16044g = hashSet;
        this.f16045h = str;
        Q();
        if (fVar != null) {
            hashSet.add(fVar);
        }
        this.f16047j = new CountDownLatch(1);
        H(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C(boolean z4) {
        Intent intent = new Intent(IDeployGateSdkService.class.getName());
        intent.setPackage("com.deploygate");
        this.f16038a.bindService(intent, new c(z4), 1);
    }

    public static int E() {
        DeployGate deployGate = f16037A;
        if (deployGate != null) {
            return deployGate.f16054q;
        }
        return 0;
    }

    static DeployGate F() {
        return f16037A;
    }

    private static Throwable G(Throwable th) {
        LinkedList linkedList = new LinkedList();
        while (th != null && !linkedList.contains(th)) {
            linkedList.add(th);
            th = th.getCause();
        }
        return (Throwable) linkedList.getLast();
    }

    private boolean H(boolean z4) {
        if (this.f16039b.f16107b) {
            Log.v("DeployGate", "DeployGate installation detected. Initializing.");
            C(z4);
            return true;
        }
        Log.v("DeployGate", "DeployGate is not available on this device.");
        this.f16043f.f(true);
        this.f16042e.setEnabled(false);
        this.f16047j.countDown();
        this.f16048k = false;
        D();
        return false;
    }

    public static void I(Application application, f fVar, boolean z4) {
        J(application, null, fVar, z4);
    }

    public static void J(Application application, String str, f fVar, boolean z4) {
        K(application, str, fVar, z4, new d.c().a());
    }

    public static void K(Application application, String str, f fVar, boolean z4, d dVar) {
        if (f16037A != null) {
            Log.w("DeployGate", "DeployGate.install was already called. Ignoring.");
            return;
        }
        i iVar = new i(application.getApplicationContext());
        if (z4 || iVar.f16113c) {
            Thread.setDefaultUncaughtExceptionHandler(new h(Thread.getDefaultUncaughtExceptionHandler()));
            f16037A = new DeployGate(application.getApplicationContext(), str, fVar, dVar, iVar);
        }
    }

    public static boolean L() {
        if (f16037A == null) {
            return false;
        }
        Y();
        return f16037A.f16048k;
    }

    static boolean M(com.deploygate.sdk.b bVar) {
        DeployGate deployGate = f16037A;
        if (deployGate == null) {
            return false;
        }
        return deployGate.f16039b.c(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N() {
        this.f16042e.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f16042e.d(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P() {
        this.f16042e.e();
    }

    private void Q() {
        IntentFilter intentFilter = new IntentFilter("com.deploygate.action.ServiceStarted");
        b bVar = new b();
        if (Build.VERSION.SDK_INT >= 33) {
            this.f16038a.registerReceiver(bVar, intentFilter, 2);
        } else {
            this.f16038a.registerReceiver(bVar, intentFilter);
        }
    }

    public static void R() {
        DeployGate deployGate = f16037A;
        if (deployGate != null) {
            deployGate.S();
        }
    }

    private void S() {
        if (this.f16047j.getCount() == 0) {
            this.f16047j = new CountDownLatch(1);
            if (this.f16062y == null) {
                H(false);
            } else {
                V(false);
            }
        }
    }

    public static void T(f fVar, boolean z4) {
        DeployGate deployGate = f16037A;
        if (deployGate == null || fVar == null) {
            return;
        }
        deployGate.U(fVar, z4);
    }

    private void U(f fVar, boolean z4) {
        this.f16044g.add(fVar);
        if (z4) {
            R();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V(boolean z4) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("isBoot", z4);
        bundle.putBoolean("canLogCat", this.f16040c.f16112b);
        bundle.putString("expectedAuthor", this.f16045h);
        bundle.putInt("sdkVersion", this.f16040c.f16114d);
        try {
            this.f16062y.U0(this.f16063z, this.f16040c.f16111a, bundle);
        } catch (RemoteException unused) {
            Log.w("DeployGate", "DeployGate service failed to be initialized.");
        }
    }

    public static void X(f fVar) {
        DeployGate deployGate = f16037A;
        if (deployGate == null || fVar == null) {
            return;
        }
        deployGate.f16044g.remove(fVar);
    }

    private static void Y() {
        try {
            f16037A.f16047j.await();
        } catch (InterruptedException unused) {
            Log.w("DeployGate", "Interrupted while waiting initialization");
        }
    }

    void D() {
        this.f16041d.post(new a());
    }

    void W(Throwable th) {
        if (this.f16062y == null) {
            return;
        }
        Bundle bundle = new Bundle();
        try {
            if (this.f16039b.c(com.deploygate.sdk.b.SERIALIZED_EXCEPTION)) {
                Throwable thG = G(th);
                String message = thG.getMessage();
                bundle.putString("exceptionRootCauseClassName", thG.getClass().getName());
                if (message == null) {
                    message = "";
                }
                bundle.putString("exceptionRootCauseMessage", message);
                bundle.putString("exceptionStackTraces", Log.getStackTraceString(th));
            } else {
                bundle.putSerializable("exception", th);
            }
            this.f16062y.n2(this.f16040c.f16111a, "reportCrash", bundle);
        } catch (RemoteException e5) {
            Log.w("DeployGate", "failed to send crash report: " + e5.getMessage());
        }
    }
}
