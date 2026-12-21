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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class DeployGate {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static DeployGate f25515A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f25516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f25517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i f25518c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final j f25520e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final e f25521f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HashSet<f> f25522g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f25523h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f25524i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private CountDownLatch f25525j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f25526k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f25527l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f25528m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f25529n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f25530o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f25531p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f25532q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f25533r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f25534s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f25535t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f25536u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f25537v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f25538w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f25539x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private IDeployGateSdkService f25540y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final IDeployGateSdkServiceCallback f25541z = new IDeployGateSdkServiceCallback.Stub() { // from class: com.deploygate.sdk.DeployGate.1

        /* JADX INFO: renamed from: com.deploygate.sdk.DeployGate$1$a */
        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ boolean f25543a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f25544b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f25545c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ boolean f25546d;

            a(boolean z10, boolean z11, String str, boolean z12) {
                this.f25543a = z10;
                this.f25544b = z11;
                this.f25545c = str;
                this.f25546d = z12;
            }

            @Override // java.lang.Runnable
            public void run() {
                for (f fVar : DeployGate.this.f25522g) {
                    fVar.c(true);
                    fVar.b(this.f25543a, this.f25544b, this.f25545c, this.f25546d);
                }
            }
        }

        /* JADX INFO: renamed from: com.deploygate.sdk.DeployGate$1$b */
        class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f25548a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f25549b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f25550c;

            b(int i10, String str, int i11) {
                this.f25548a = i10;
                this.f25549b = str;
                this.f25550c = i11;
            }

            @Override // java.lang.Runnable
            public void run() {
                Iterator it = DeployGate.this.f25522g.iterator();
                while (it.hasNext()) {
                    ((f) it.next()).a(this.f25548a, this.f25549b, this.f25550c);
                }
            }
        }

        private void S(boolean z10, boolean z11, String str, String str2, boolean z12, String str3, int i10, String str4, String str5) throws RemoteException {
            Log.v("DeployGate", "DeployGate service initialized");
            DeployGate.this.f25527l = z10;
            DeployGate.this.f25528m = z11;
            DeployGate.this.f25529n = z12;
            DeployGate.this.f25530o = str;
            DeployGate.this.f25531p = str2;
            DeployGate.this.f25524i = str3;
            DeployGate.this.f25532q = i10;
            DeployGate.this.f25533r = str4;
            DeployGate.this.f25534s = str5;
            DeployGate.this.f25519d.post(new a(z10, z11, str, z12));
            DeployGate.this.f25526k = true;
            DeployGate.this.f25521f.f(false);
            DeployGate.this.f25521f.a(DeployGate.this.f25540y);
            DeployGate.this.f25520e.setEnabled(true);
            DeployGate.this.f25520e.b(DeployGate.this.f25540y);
            DeployGate.this.f25525j.countDown();
        }

        private void V(int i10, String str, int i11, String str2) throws RemoteException {
            DeployGate.this.f25535t = true;
            DeployGate.this.f25536u = i10;
            DeployGate.this.f25537v = str;
            DeployGate.this.f25538w = i11;
            DeployGate.this.f25539x = str2;
            DeployGate.this.f25519d.post(new b(i10, str, i11));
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
                if ("disableLogcat".equals(str) && DeployGate.this.f25517b.c(com.deploygate.sdk.b.STREAMED_LOGCAT)) {
                    DeployGate.this.N();
                    return;
                }
                return;
            }
            if (DeployGate.this.f25517b.c(com.deploygate.sdk.b.STREAMED_LOGCAT)) {
                String string = bundle.getString("e.logcat-stream-session-key");
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                DeployGate.this.O(string);
            }
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f25519d = new Handler();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            for (f fVar : DeployGate.this.f25522g) {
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
            if (intent != null && DeployGate.this.f25517b.f25585b) {
                DeployGate.this.C(false);
            }
        }
    }

    class c implements ServiceConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f25554a;

        c(boolean z10) {
            this.f25554a = z10;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Log.v("DeployGate", "DeployGate service connected");
            DeployGate.this.f25540y = IDeployGateSdkService.Stub.G(iBinder);
            DeployGate.this.V(this.f25554a);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Log.v("DeployGate", "DeployGate service disconneced");
            DeployGate.this.f25540y = null;
            DeployGate.this.f25521f.b();
            DeployGate.this.f25520e.a();
        }
    }

    private DeployGate(Context context, String str, f fVar, d dVar, i iVar) {
        this.f25516a = context;
        this.f25517b = new g(context, "com.deploygate");
        this.f25518c = iVar;
        this.f25520e = iVar.f25590b ? new l(iVar.f25589a) : j.f25593a;
        this.f25521f = new e(iVar.f25589a, dVar);
        HashSet<f> hashSet = new HashSet<>();
        this.f25522g = hashSet;
        this.f25523h = str;
        Q();
        if (fVar != null) {
            hashSet.add(fVar);
        }
        this.f25525j = new CountDownLatch(1);
        H(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C(boolean z10) {
        Intent intent = new Intent(IDeployGateSdkService.class.getName());
        intent.setPackage("com.deploygate");
        this.f25516a.bindService(intent, new c(z10), 1);
    }

    public static int E() {
        DeployGate deployGate = f25515A;
        if (deployGate != null) {
            return deployGate.f25532q;
        }
        return 0;
    }

    static DeployGate F() {
        return f25515A;
    }

    private static Throwable G(Throwable th) {
        LinkedList linkedList = new LinkedList();
        while (th != null && !linkedList.contains(th)) {
            linkedList.add(th);
            th = th.getCause();
        }
        return (Throwable) linkedList.getLast();
    }

    private boolean H(boolean z10) {
        if (this.f25517b.f25585b) {
            Log.v("DeployGate", "DeployGate installation detected. Initializing.");
            C(z10);
            return true;
        }
        Log.v("DeployGate", "DeployGate is not available on this device.");
        this.f25521f.f(true);
        this.f25520e.setEnabled(false);
        this.f25525j.countDown();
        this.f25526k = false;
        D();
        return false;
    }

    public static void I(Application application, f fVar, boolean z10) {
        J(application, null, fVar, z10);
    }

    public static void J(Application application, String str, f fVar, boolean z10) {
        K(application, str, fVar, z10, new d.c().a());
    }

    public static void K(Application application, String str, f fVar, boolean z10, d dVar) {
        if (f25515A != null) {
            Log.w("DeployGate", "DeployGate.install was already called. Ignoring.");
            return;
        }
        i iVar = new i(application.getApplicationContext());
        if (z10 || iVar.f25591c) {
            Thread.setDefaultUncaughtExceptionHandler(new h(Thread.getDefaultUncaughtExceptionHandler()));
            f25515A = new DeployGate(application.getApplicationContext(), str, fVar, dVar, iVar);
        }
    }

    public static boolean L() {
        if (f25515A == null) {
            return false;
        }
        Y();
        return f25515A.f25526k;
    }

    static boolean M(com.deploygate.sdk.b bVar) {
        DeployGate deployGate = f25515A;
        if (deployGate == null) {
            return false;
        }
        return deployGate.f25517b.c(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N() {
        this.f25520e.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f25520e.d(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P() {
        this.f25520e.e();
    }

    private void Q() {
        IntentFilter intentFilter = new IntentFilter("com.deploygate.action.ServiceStarted");
        b bVar = new b();
        if (Build.VERSION.SDK_INT >= 33) {
            this.f25516a.registerReceiver(bVar, intentFilter, 2);
        } else {
            this.f25516a.registerReceiver(bVar, intentFilter);
        }
    }

    public static void R() {
        DeployGate deployGate = f25515A;
        if (deployGate != null) {
            deployGate.S();
        }
    }

    private void S() {
        if (this.f25525j.getCount() == 0) {
            this.f25525j = new CountDownLatch(1);
            if (this.f25540y == null) {
                H(false);
            } else {
                V(false);
            }
        }
    }

    public static void T(f fVar, boolean z10) {
        DeployGate deployGate = f25515A;
        if (deployGate == null || fVar == null) {
            return;
        }
        deployGate.U(fVar, z10);
    }

    private void U(f fVar, boolean z10) {
        this.f25522g.add(fVar);
        if (z10) {
            R();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V(boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("isBoot", z10);
        bundle.putBoolean("canLogCat", this.f25518c.f25590b);
        bundle.putString("expectedAuthor", this.f25523h);
        bundle.putInt("sdkVersion", this.f25518c.f25592d);
        try {
            this.f25540y.T0(this.f25541z, this.f25518c.f25589a, bundle);
        } catch (RemoteException unused) {
            Log.w("DeployGate", "DeployGate service failed to be initialized.");
        }
    }

    public static void X(f fVar) {
        DeployGate deployGate = f25515A;
        if (deployGate == null || fVar == null) {
            return;
        }
        deployGate.f25522g.remove(fVar);
    }

    private static void Y() {
        try {
            f25515A.f25525j.await();
        } catch (InterruptedException unused) {
            Log.w("DeployGate", "Interrupted while waiting initialization");
        }
    }

    void D() {
        this.f25519d.post(new a());
    }

    void W(Throwable th) {
        if (this.f25540y == null) {
            return;
        }
        Bundle bundle = new Bundle();
        try {
            if (this.f25517b.c(com.deploygate.sdk.b.SERIALIZED_EXCEPTION)) {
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
            this.f25540y.p2(this.f25518c.f25589a, "reportCrash", bundle);
        } catch (RemoteException e10) {
            Log.w("DeployGate", "failed to send crash report: " + e10.getMessage());
        }
    }
}
