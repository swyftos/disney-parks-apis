package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.NetworkOnMainThreadException;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class F0 {
    private static volatile F0 j;
    private final String a;
    protected final B4.e b;
    protected final ExecutorService c;
    private final S4.a d;
    private final List e;
    private int f;
    private boolean g;
    private final String h;
    private volatile zzcc i;

    protected F0(Context context, String str, String str2, String str3, Bundle bundle) {
        if (str == null || !n(str2, str3)) {
            this.a = "FA";
        } else {
            this.a = str;
        }
        this.b = B4.h.d();
        V.a();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC0974p0(this));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.c = Executors.unconfigurableExecutorService(threadPoolExecutor);
        this.d = new S4.a(this);
        this.e = new ArrayList();
        try {
            if (T4.v.c(context, "google_app_id", T4.k.a(context)) != null && !j()) {
                this.h = null;
                this.g = true;
                Log.w(this.a, "Disabling data collection. Found google_app_id in strings.xml but Google Analytics for Firebase is missing. Remove this value or add Google Analytics for Firebase to resume data collection.");
                return;
            }
        } catch (IllegalStateException unused) {
        }
        if (n(str2, str3)) {
            this.h = str2;
        } else {
            this.h = "fa";
            if (str2 == null || str3 == null) {
                if ((str3 == null) ^ (str2 == null)) {
                    Log.w(this.a, "Specified origin or custom app id is null. Both parameters will be ignored.");
                }
            } else {
                Log.v(this.a, "Deferring to Google Analytics for Firebase for event data collection. https://goo.gl/J1sWQy");
            }
        }
        m(new C0897f0(this, str2, str3, context, bundle));
        Application application = (Application) context.getApplicationContext();
        if (application == null) {
            Log.w(this.a, "Unable to register lifecycle notifications. Application null.");
        } else {
            application.registerActivityLifecycleCallbacks(new E0(this));
        }
    }

    protected static final boolean j() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k(Exception exc, boolean z, boolean z2) {
        F0 f0;
        Exception exc2;
        this.g |= z;
        if (z) {
            Log.w(this.a, "Data collection startup failed. No data will be collected.", exc);
            return;
        }
        if (z2) {
            f0 = this;
            exc2 = exc;
            f0.a(5, "Error with data collection. Data lost.", exc2, null, null);
        } else {
            f0 = this;
            exc2 = exc;
        }
        Log.w(f0.a, "Error with data collection. Data lost.", exc2);
    }

    private final void l(String str, String str2, Bundle bundle, boolean z, boolean z2, Long l) {
        m(new C1001t0(this, l, str, str2, bundle, z, z2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m(AbstractRunnableC1015v0 abstractRunnableC1015v0) {
        this.c.execute(abstractRunnableC1015v0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n(String str, String str2) {
        return (str2 == null || str == null || j()) ? false : true;
    }

    public static F0 t(Context context, String str, String str2, String str3, Bundle bundle) {
        C0819m.l(context);
        if (j == null) {
            synchronized (F0.class) {
                try {
                    if (j == null) {
                        j = new F0(context, str, str2, str3, bundle);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return j;
    }

    public final Map A(String str, String str2, boolean z) {
        zzbz zzbzVar = new zzbz();
        m(new C0960n0(this, str, str2, z, zzbzVar));
        Bundle bundleS = zzbzVar.S(5000L);
        if (bundleS == null || bundleS.size() == 0) {
            return Collections.EMPTY_MAP;
        }
        HashMap map = new HashMap(bundleS.size());
        for (String str3 : bundleS.keySet()) {
            Object obj = bundleS.get(str3);
            if ((obj instanceof Double) || (obj instanceof Long) || (obj instanceof String)) {
                map.put(str3, obj);
            }
        }
        return map;
    }

    public final void E(String str) {
        m(new C0905g0(this, str));
    }

    public final void F(String str, String str2, Bundle bundle) {
        m(new C0865b0(this, str, str2, bundle));
    }

    public final void G(String str) {
        m(new C0913h0(this, str));
    }

    public final void H(String str, Bundle bundle) {
        l(null, str, bundle, false, true, null);
    }

    public final void I(String str, String str2, Bundle bundle) {
        l(str, str2, bundle, true, true, null);
    }

    public final void a(int i, String str, Object obj, Object obj2, Object obj3) {
        m(new C0967o0(this, false, 5, str, obj, null, null));
    }

    public final void b(T4.s sVar) {
        C0819m.l(sVar);
        synchronized (this.e) {
            for (int i = 0; i < this.e.size(); i++) {
                try {
                    if (sVar.equals(((Pair) this.e.get(i)).first)) {
                        Log.w(this.a, "OnEventListener already registered.");
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            zzdv zzdvVar = new zzdv(sVar);
            this.e.add(new Pair(sVar, zzdvVar));
            if (this.i != null) {
                try {
                    this.i.registerOnMeasurementEventListener(zzdvVar);
                    return;
                } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
                    Log.w(this.a, "Failed to register event listener on calling thread. Trying again on the dynamite thread.");
                }
            }
            m(new C0994s0(this, zzdvVar));
        }
    }

    public final void c(Bundle bundle) {
        m(new C0857a0(this, bundle));
    }

    public final void d(Activity activity, String str, String str2) {
        m(new C0889e0(this, activity, str, str2));
    }

    public final void e(boolean z) {
        m(new C0987r0(this, z));
    }

    public final void f(String str) {
        m(new C0881d0(this, str));
    }

    public final void g(String str, String str2, Object obj, boolean z) {
        m(new C1008u0(this, str, str2, obj, z));
    }

    public final int o(String str) {
        zzbz zzbzVar = new zzbz();
        m(new C0981q0(this, str, zzbzVar));
        Integer num = (Integer) zzbz.r4(zzbzVar.S(10000L), Integer.class);
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    public final long p() {
        zzbz zzbzVar = new zzbz();
        m(new C0937k0(this, zzbzVar));
        Long l = (Long) zzbz.r4(zzbzVar.S(500L), Long.class);
        if (l != null) {
            return l.longValue();
        }
        long jNextLong = new Random(System.nanoTime() ^ this.b.a()).nextLong();
        int i = this.f + 1;
        this.f = i;
        return jNextLong + ((long) i);
    }

    public final S4.a q() {
        return this.d;
    }

    protected final zzcc s(Context context, boolean z) {
        try {
            return zzcb.asInterface(DynamiteModule.e(context, DynamiteModule.e, ModuleDescriptor.MODULE_ID).d("com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"));
        } catch (DynamiteModule.LoadingException e) {
            k(e, true, false);
            return null;
        }
    }

    public final String v() {
        zzbz zzbzVar = new zzbz();
        m(new C0929j0(this, zzbzVar));
        return zzbzVar.V(50L);
    }

    public final String w() {
        zzbz zzbzVar = new zzbz();
        m(new C0953m0(this, zzbzVar));
        return zzbzVar.V(500L);
    }

    public final String x() {
        zzbz zzbzVar = new zzbz();
        m(new C0945l0(this, zzbzVar));
        return zzbzVar.V(500L);
    }

    public final String y() {
        zzbz zzbzVar = new zzbz();
        m(new C0921i0(this, zzbzVar));
        return zzbzVar.V(500L);
    }

    public final List z(String str, String str2) {
        zzbz zzbzVar = new zzbz();
        m(new C0873c0(this, str, str2, zzbzVar));
        List list = (List) zzbz.r4(zzbzVar.S(5000L), List.class);
        return list == null ? Collections.EMPTY_LIST : list;
    }
}
