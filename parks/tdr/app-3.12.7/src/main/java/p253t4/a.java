package p253t4;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.ServiceConnectionC2569a;
import com.google.android.gms.common.e;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.ads_identifier.zze;
import com.google.android.gms.internal.ads_identifier.zzf;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-identifier@@17.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ServiceConnectionC2569a f51820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    zzf f51821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f51822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Object f51823d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    c f51824e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Context f51825f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final long f51826g;

    /* JADX INFO: renamed from: t4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-ads-identifier@@17.1.0 */
    public static final class C0495a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f51827a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f51828b;

        @Deprecated
        public C0495a(String str, boolean z10) {
            this.f51827a = str;
            this.f51828b = z10;
        }

        public String a() {
            return this.f51827a;
        }

        public boolean b() {
            return this.f51828b;
        }

        public String toString() {
            String str = this.f51827a;
            boolean z10 = this.f51828b;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 7);
            sb2.append("{");
            sb2.append(str);
            sb2.append("}");
            sb2.append(z10);
            return sb2.toString();
        }
    }

    @VisibleForTesting
    public a(Context context, long j10, boolean z10, boolean z11) {
        Context applicationContext;
        C2608m.l(context);
        if (z10 && (applicationContext = context.getApplicationContext()) != null) {
            context = applicationContext;
        }
        this.f51825f = context;
        this.f51822c = false;
        this.f51826g = j10;
    }

    public static C0495a a(Context context) throws GooglePlayServicesRepairableException, IllegalStateException, GooglePlayServicesNotAvailableException, IOException {
        a aVar = new a(context, -1L, true, false);
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            aVar.d(false);
            C0495a c0495aF = aVar.f(-1);
            aVar.e(c0495aF, true, 0.0f, SystemClock.elapsedRealtime() - jElapsedRealtime, "", null);
            aVar.c();
            return c0495aF;
        } catch (Throwable th) {
            try {
                aVar.e(null, true, 0.0f, -1L, "", th);
                throw th;
            } catch (Throwable th2) {
                aVar.c();
                throw th2;
            }
        }
    }

    private final C0495a f(int i10) throws IOException {
        C0495a c0495a;
        C2608m.k("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (!this.f51822c) {
                    synchronized (this.f51823d) {
                        c cVar = this.f51824e;
                        if (cVar == null || !cVar.f51833d) {
                            throw new IOException("AdvertisingIdClient is not connected.");
                        }
                    }
                    try {
                        d(false);
                        if (!this.f51822c) {
                            throw new IOException("AdvertisingIdClient cannot reconnect.");
                        }
                    } catch (Exception e10) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.", e10);
                    }
                }
                C2608m.l(this.f51820a);
                C2608m.l(this.f51821b);
                try {
                    c0495a = new C0495a(this.f51821b.c(), this.f51821b.y0(true));
                } catch (RemoteException e11) {
                    Log.i("AdvertisingIdClient", "GMS remote exception ", e11);
                    throw new IOException("Remote exception");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        g();
        return c0495a;
    }

    private final void g() {
        synchronized (this.f51823d) {
            c cVar = this.f51824e;
            if (cVar != null) {
                cVar.f51832c.countDown();
                try {
                    this.f51824e.join();
                } catch (InterruptedException unused) {
                }
            }
            long j10 = this.f51826g;
            if (j10 > 0) {
                this.f51824e = new c(this, j10);
            }
        }
    }

    public final void c() {
        C2608m.k("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f51825f == null || this.f51820a == null) {
                    return;
                }
                try {
                    if (this.f51822c) {
                        p331z4.a.b().c(this.f51825f, this.f51820a);
                    }
                } catch (Throwable th) {
                    Log.i("AdvertisingIdClient", "AdvertisingIdClient unbindService failed.", th);
                }
                this.f51822c = false;
                this.f51821b = null;
                this.f51820a = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @VisibleForTesting
    protected final void d(boolean z10) throws GooglePlayServicesRepairableException, IllegalStateException, GooglePlayServicesNotAvailableException, IOException {
        C2608m.k("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f51822c) {
                    c();
                }
                Context context = this.f51825f;
                try {
                    context.getPackageManager().getPackageInfo("com.android.vending", 0);
                    int iH = e.f().h(context, 12451000);
                    if (iH != 0 && iH != 2) {
                        throw new IOException("Google Play services not available");
                    }
                    ServiceConnectionC2569a serviceConnectionC2569a = new ServiceConnectionC2569a();
                    Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                    intent.setPackage("com.google.android.gms");
                    try {
                        if (!p331z4.a.b().a(context, intent, serviceConnectionC2569a, 1)) {
                            throw new IOException("Connection failure");
                        }
                        this.f51820a = serviceConnectionC2569a;
                        try {
                            this.f51821b = zze.G(serviceConnectionC2569a.a(10000L, TimeUnit.MILLISECONDS));
                            this.f51822c = true;
                            if (z10) {
                                g();
                            }
                        } catch (InterruptedException unused) {
                            throw new IOException("Interrupted exception");
                        } catch (Throwable th) {
                            throw new IOException(th);
                        }
                    } catch (Throwable th2) {
                        throw new IOException(th2);
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                    throw new GooglePlayServicesNotAvailableException(9);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @VisibleForTesting
    final boolean e(C0495a c0495a, boolean z10, float f10, long j10, String str, Throwable th) {
        if (Math.random() > 0.0d) {
            return false;
        }
        HashMap map = new HashMap();
        map.put("app_context", "1");
        if (c0495a != null) {
            map.put("limit_ad_tracking", true != c0495a.b() ? "0" : "1");
            String strA = c0495a.a();
            if (strA != null) {
                map.put("ad_id_size", Integer.toString(strA.length()));
            }
        }
        if (th != null) {
            map.put("error", th.getClass().getName());
        }
        map.put("tag", "AdvertisingIdClient");
        map.put("time_spent", Long.toString(j10));
        new b(this, map).start();
        return true;
    }

    protected final void finalize() throws Throwable {
        c();
        super.finalize();
    }

    public static void b(boolean z10) {
    }
}
