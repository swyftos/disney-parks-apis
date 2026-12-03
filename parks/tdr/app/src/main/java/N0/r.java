package N0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.TelephonyManager;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: NetworkTypeObserver.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static r f3113e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f3114a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList<WeakReference<c>> f3115b = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f3116c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3117d = 0;

    /* JADX INFO: compiled from: NetworkTypeObserver.java */
    private static final class b {

        /* JADX INFO: compiled from: NetworkTypeObserver.java */
        private static final class a extends TelephonyCallback implements TelephonyCallback.DisplayInfoListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final r f3118a;

            public a(r rVar) {
                this.f3118a = rVar;
            }

            public void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
                int overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType();
                this.f3118a.j(overrideNetworkType == 3 || overrideNetworkType == 4 || overrideNetworkType == 5 ? 10 : 5);
            }
        }

        public static void a(Context context, r rVar) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) C0574a.e((TelephonyManager) context.getSystemService("phone"));
                a aVar = new a(rVar);
                telephonyManager.registerTelephonyCallback(context.getMainExecutor(), aVar);
                telephonyManager.unregisterTelephonyCallback(aVar);
            } catch (RuntimeException unused) {
                rVar.j(5);
            }
        }
    }

    /* JADX INFO: compiled from: NetworkTypeObserver.java */
    public interface c {
        void a(int i5);
    }

    /* JADX INFO: compiled from: NetworkTypeObserver.java */
    private final class d extends BroadcastReceiver {
        private d() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int iG = r.g(context);
            if (G.f3052a < 31 || iG != 5) {
                r.this.j(iG);
            } else {
                b.a(context, r.this);
            }
        }
    }

    private r(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        context.registerReceiver(new d(), intentFilter);
    }

    public static synchronized r d(Context context) {
        try {
            if (f3113e == null) {
                f3113e = new r(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f3113e;
    }

    private static int e(NetworkInfo networkInfo) {
        switch (networkInfo.getSubtype()) {
            case 1:
            case 2:
                return 3;
            case 3:
            case 4:
            case 5:
            case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
            case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
            case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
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
                return G.f3052a >= 29 ? 9 : 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int g(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        int i5 = 0;
        if (connectivityManager == null) {
            return 0;
        }
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            i5 = 1;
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
                return e(activeNetworkInfo);
            }
        } catch (SecurityException unused) {
        }
        return i5;
    }

    private void i() {
        for (WeakReference<c> weakReference : this.f3115b) {
            if (weakReference.get() == null) {
                this.f3115b.remove(weakReference);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(int i5) {
        synchronized (this.f3116c) {
            try {
                if (this.f3117d == i5) {
                    return;
                }
                this.f3117d = i5;
                for (WeakReference<c> weakReference : this.f3115b) {
                    c cVar = weakReference.get();
                    if (cVar != null) {
                        cVar.a(i5);
                    } else {
                        this.f3115b.remove(weakReference);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int f() {
        int i5;
        synchronized (this.f3116c) {
            i5 = this.f3117d;
        }
        return i5;
    }

    public void h(final c cVar) {
        i();
        this.f3115b.add(new WeakReference<>(cVar));
        this.f3114a.post(new Runnable() { // from class: N0.q
            @Override // java.lang.Runnable
            public final void run() {
                cVar.a(this.f3111a.f());
            }
        });
    }
}
