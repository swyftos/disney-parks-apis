package h6;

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
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class y {
    private static y f;
    private final Executor a;
    private final CopyOnWriteArrayList<d> b;
    private final Object c;
    private int d;
    private boolean e;

    private static final class b {

        private static final class a extends TelephonyCallback implements TelephonyCallback.DisplayInfoListener {
            private final y a;

            public a(y yVar) {
                this.a = yVar;
            }

            @Override // android.telephony.TelephonyCallback.DisplayInfoListener
            public void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
                int overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType();
                this.a.m(overrideNetworkType == 3 || overrideNetworkType == 4 || overrideNetworkType == 5 ? 10 : 5);
            }
        }

        public static void a(Context context, y yVar) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) com.google.common.base.s.s((TelephonyManager) context.getSystemService("phone"));
                a aVar = new a(yVar);
                telephonyManager.registerTelephonyCallback(yVar.a, aVar);
                telephonyManager.unregisterTelephonyCallback(aVar);
            } catch (RuntimeException unused) {
                yVar.m(5);
            }
        }
    }

    public interface c {
        void onNetworkTypeChanged(int i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class d {
        private final WeakReference<c> a;
        private final Executor b;

        public d(c cVar, Executor executor) {
            this.a = new WeakReference<>(cVar);
            this.b = executor;
        }

        public static /* synthetic */ void a(d dVar) {
            c cVar = dVar.a.get();
            if (cVar != null) {
                cVar.onNetworkTypeChanged(y.this.g());
            }
        }

        public void b() {
            this.b.execute(new Runnable() { // from class: h6.z
                @Override // java.lang.Runnable
                public final void run() {
                    y.d.a(this.a);
                }
            });
        }

        public boolean c() {
            return this.a.get() == null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class e extends BroadcastReceiver {
        private e() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(final Context context, Intent intent) {
            y.this.a.execute(new Runnable() { // from class: h6.a0
                @Override // java.lang.Runnable
                public final void run() {
                    y.this.i(context);
                }
            });
        }
    }

    private y(final Context context) {
        Executor executorA = h6.a.a();
        this.a = executorA;
        this.b = new CopyOnWriteArrayList<>();
        this.c = new Object();
        this.d = 0;
        executorA.execute(new Runnable() { // from class: h6.x
            @Override // java.lang.Runnable
            public final void run() {
                this.a.j(context);
            }
        });
    }

    public static synchronized y e(Context context) {
        try {
            if (f == null) {
                f = new y(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f;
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
            case 9:
            case 10:
            case 11:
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
        int i = 0;
        if (connectivityManager == null) {
            return 0;
        }
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            i = 1;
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
        return i;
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
        for (d dVar : this.b) {
            if (dVar.c()) {
                this.b.remove(dVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(int i) {
        l();
        synchronized (this.c) {
            try {
                if (this.e && this.d == i) {
                    return;
                }
                this.e = true;
                this.d = i;
                Iterator<d> it = this.b.iterator();
                while (it.hasNext()) {
                    it.next().b();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int g() {
        int i;
        synchronized (this.c) {
            i = this.d;
        }
        return i;
    }

    public void k(c cVar, Executor executor) {
        boolean z;
        l();
        d dVar = new d(cVar, executor);
        synchronized (this.c) {
            this.b.add(dVar);
            z = this.e;
        }
        if (z) {
            dVar.b();
        }
    }
}
