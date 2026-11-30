package z5;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.TelephonyManager;
import com.baidu.location.LocationClient;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static a0 f24720f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f24721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList<d> f24722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f24723c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f24724d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f24725e;

    private static final class b {

        private static final class a extends TelephonyCallback implements TelephonyCallback.DisplayInfoListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final a0 f24726a;

            public a(a0 a0Var) {
                this.f24726a = a0Var;
            }

            public void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
                int overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType();
                this.f24726a.m(overrideNetworkType == 3 || overrideNetworkType == 4 || overrideNetworkType == 5 ? 10 : 5);
            }
        }

        public static void a(Context context, a0 a0Var) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) com.google.common.base.p.s((TelephonyManager) context.getSystemService("phone"));
                a aVar = new a(a0Var);
                telephonyManager.registerTelephonyCallback(a0Var.f24721a, aVar);
                telephonyManager.unregisterTelephonyCallback(aVar);
            } catch (RuntimeException unused) {
                a0Var.m(5);
            }
        }
    }

    public interface c {
        void a(int i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<c> f24727a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f24728b;

        public d(c cVar, Executor executor) {
            this.f24727a = new WeakReference<>(cVar);
            this.f24728b = executor;
        }

        public static /* synthetic */ void a(d dVar) {
            c cVar = dVar.f24727a.get();
            if (cVar != null) {
                cVar.a(a0.this.g());
            }
        }

        public void b() {
            this.f24728b.execute(new Runnable() { // from class: z5.b0
                @Override // java.lang.Runnable
                public final void run() {
                    a0.d.a(this.f24737a);
                }
            });
        }

        public boolean c() {
            return this.f24727a.get() == null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class e extends BroadcastReceiver {
        private e() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(final Context context, Intent intent) {
            a0.this.f24721a.execute(new Runnable() { // from class: z5.c0
                @Override // java.lang.Runnable
                public final void run() {
                    a0.this.i(context);
                }
            });
        }
    }

    private a0(final Context context) {
        Executor executorA = z5.c.a();
        this.f24721a = executorA;
        this.f24722b = new CopyOnWriteArrayList<>();
        this.f24723c = new Object();
        this.f24724d = 0;
        executorA.execute(new Runnable() { // from class: z5.z
            @Override // java.lang.Runnable
            public final void run() {
                this.f24952a.j(context);
            }
        });
    }

    public static synchronized a0 e(Context context) {
        try {
            if (f24720f == null) {
                f24720f = new a0(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f24720f;
    }

    private static int f(NetworkInfo networkInfo) {
        switch (networkInfo.getSubtype()) {
            case 1:
            case 2:
                return 3;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN /* 9 */:
            case LocationClient.LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION /* 10 */:
            case LocationClient.LOC_DIAGNOSTIC_TYPE_COARSE_FAIL /* 11 */:
            case 12:
            case 14:
            case 15:
            case 17:
                return 4;
            case 13:
                return 5;
            case 16:
            case 19:
            default:
                return 6;
            case 18:
                return 2;
            case 20:
                return 9;
        }
    }

    private static int h(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        int i6 = 0;
        if (connectivityManager == null) {
            return 0;
        }
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            i6 = 1;
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                int type = activeNetworkInfo.getType();
                if (type != 0) {
                    if (type == 1) {
                        return 2;
                    }
                    if (type != 4 && type != 5) {
                        if (type != 6) {
                            return type != 9 ? 8 : 7;
                        }
                        return 5;
                    }
                }
                return f(activeNetworkInfo);
            }
        } catch (SecurityException unused) {
        }
        return i6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(Context context) {
        int iH = h(context);
        if (Build.VERSION.SDK_INT < 31 || iH != 5) {
            m(iH);
        } else {
            b.a(context, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"UnprotectedReceiver"})
    public void j(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        context.registerReceiver(new e(), intentFilter);
    }

    private void l() {
        for (d dVar : this.f24722b) {
            if (dVar.c()) {
                this.f24722b.remove(dVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(int i6) {
        l();
        synchronized (this.f24723c) {
            try {
                if (this.f24725e && this.f24724d == i6) {
                    return;
                }
                this.f24725e = true;
                this.f24724d = i6;
                Iterator<d> it = this.f24722b.iterator();
                while (it.hasNext()) {
                    it.next().b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int g() {
        int i6;
        synchronized (this.f24723c) {
            i6 = this.f24724d;
        }
        return i6;
    }

    public void k(c cVar, Executor executor) {
        boolean z6;
        l();
        d dVar = new d(cVar, executor);
        synchronized (this.f24723c) {
            this.f24722b.add(dVar);
            z6 = this.f24725e;
        }
        if (z6) {
            dVar.b();
        }
    }
}
