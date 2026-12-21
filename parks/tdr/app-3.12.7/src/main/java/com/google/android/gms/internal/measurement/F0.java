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
import com.google.android.gms.common.internal.C2608m;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class F0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile F0 f27091j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f27092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final A4.d f27093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final ExecutorService f27094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final R4.a f27095d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f27096e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f27097f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f27098g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f27099h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile zzcc f27100i;

    protected F0(Context context, String str, String str2, String str3, Bundle bundle) {
        if (str == null || !n(str2, str3)) {
            this.f27092a = "FA";
        } else {
            this.f27092a = str;
        }
        this.f27093b = A4.g.d();
        V.a();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC2763p0(this));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f27094c = Executors.unconfigurableExecutorService(threadPoolExecutor);
        this.f27095d = new R4.a(this);
        this.f27096e = new ArrayList();
        try {
            if (S4.v.b(context, "google_app_id", S4.k.a(context)) != null && !j()) {
                this.f27099h = null;
                this.f27098g = true;
                Log.w(this.f27092a, "Disabling data collection. Found google_app_id in strings.xml but Google Analytics for Firebase is missing. Remove this value or add Google Analytics for Firebase to resume data collection.");
                return;
            }
        } catch (IllegalStateException unused) {
        }
        if (n(str2, str3)) {
            this.f27099h = str2;
        } else {
            this.f27099h = "fa";
            if (str2 == null || str3 == null) {
                if ((str3 == null) ^ (str2 == null)) {
                    Log.w(this.f27092a, "Specified origin or custom app id is null. Both parameters will be ignored.");
                }
            } else {
                Log.v(this.f27092a, "Deferring to Google Analytics for Firebase for event data collection. https://goo.gl/J1sWQy");
            }
        }
        m(new C2686f0(this, str2, str3, context, bundle));
        Application application = (Application) context.getApplicationContext();
        if (application == null) {
            Log.w(this.f27092a, "Unable to register lifecycle notifications. Application null.");
        } else {
            application.registerActivityLifecycleCallbacks(new E0(this));
        }
    }

    protected static final boolean j() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k(Exception exc, boolean z10, boolean z11) {
        F0 f10;
        Exception exc2;
        this.f27098g |= z10;
        if (z10) {
            Log.w(this.f27092a, "Data collection startup failed. No data will be collected.", exc);
            return;
        }
        if (z11) {
            f10 = this;
            exc2 = exc;
            f10.a(5, "Error with data collection. Data lost.", exc2, null, null);
        } else {
            f10 = this;
            exc2 = exc;
        }
        Log.w(f10.f27092a, "Error with data collection. Data lost.", exc2);
    }

    private final void l(String str, String str2, Bundle bundle, boolean z10, boolean z11, Long l10) {
        m(new C2790t0(this, l10, str, str2, bundle, z10, z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m(AbstractRunnableC2804v0 abstractRunnableC2804v0) {
        this.f27094c.execute(abstractRunnableC2804v0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n(String str, String str2) {
        return (str2 == null || str == null || j()) ? false : true;
    }

    public static F0 t(Context context, String str, String str2, String str3, Bundle bundle) {
        C2608m.l(context);
        if (f27091j == null) {
            synchronized (F0.class) {
                try {
                    if (f27091j == null) {
                        f27091j = new F0(context, str, str2, str3, bundle);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f27091j;
    }

    public final Map A(String str, String str2, boolean z10) {
        zzbz zzbzVar = new zzbz();
        m(new C2749n0(this, str, str2, z10, zzbzVar));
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
        m(new C2694g0(this, str));
    }

    public final void F(String str, String str2, Bundle bundle) {
        m(new C2654b0(this, str, str2, bundle));
    }

    public final void G(String str) {
        m(new C2702h0(this, str));
    }

    public final void H(String str, Bundle bundle) {
        l(null, str, bundle, false, true, null);
    }

    public final void I(String str, String str2, Bundle bundle) {
        l(str, str2, bundle, true, true, null);
    }

    public final void a(int i10, String str, Object obj, Object obj2, Object obj3) {
        m(new C2756o0(this, false, 5, str, obj, null, null));
    }

    public final void b(S4.s sVar) {
        C2608m.l(sVar);
        synchronized (this.f27096e) {
            for (int i10 = 0; i10 < this.f27096e.size(); i10++) {
                try {
                    if (sVar.equals(((Pair) this.f27096e.get(i10)).first)) {
                        Log.w(this.f27092a, "OnEventListener already registered.");
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            zzdv zzdvVar = new zzdv(sVar);
            this.f27096e.add(new Pair(sVar, zzdvVar));
            if (this.f27100i != null) {
                try {
                    this.f27100i.registerOnMeasurementEventListener(zzdvVar);
                    return;
                } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
                    Log.w(this.f27092a, "Failed to register event listener on calling thread. Trying again on the dynamite thread.");
                }
            }
            m(new C2783s0(this, zzdvVar));
        }
    }

    public final void c(Bundle bundle) {
        m(new C2646a0(this, bundle));
    }

    public final void d(Activity activity, String str, String str2) {
        m(new C2678e0(this, activity, str, str2));
    }

    public final void e(boolean z10) {
        m(new C2776r0(this, z10));
    }

    public final void f(String str) {
        m(new C2670d0(this, str));
    }

    public final void g(String str, String str2, Object obj, boolean z10) {
        m(new C2797u0(this, str, str2, obj, z10));
    }

    public final int o(String str) {
        zzbz zzbzVar = new zzbz();
        m(new C2770q0(this, str, zzbzVar));
        Integer num = (Integer) zzbz.r4(zzbzVar.S(10000L), Integer.class);
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    public final long p() {
        zzbz zzbzVar = new zzbz();
        m(new C2726k0(this, zzbzVar));
        Long l10 = (Long) zzbz.r4(zzbzVar.S(500L), Long.class);
        if (l10 != null) {
            return l10.longValue();
        }
        long jNextLong = new Random(System.nanoTime() ^ this.f27093b.a()).nextLong();
        int i10 = this.f27097f + 1;
        this.f27097f = i10;
        return jNextLong + ((long) i10);
    }

    public final R4.a q() {
        return this.f27095d;
    }

    protected final zzcc s(Context context, boolean z10) {
        try {
            return zzcb.asInterface(DynamiteModule.e(context, DynamiteModule.f26857e, ModuleDescriptor.MODULE_ID).d("com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"));
        } catch (DynamiteModule.LoadingException e10) {
            k(e10, true, false);
            return null;
        }
    }

    public final String v() {
        zzbz zzbzVar = new zzbz();
        m(new C2718j0(this, zzbzVar));
        return zzbzVar.V(50L);
    }

    public final String w() {
        zzbz zzbzVar = new zzbz();
        m(new C2742m0(this, zzbzVar));
        return zzbzVar.V(500L);
    }

    public final String x() {
        zzbz zzbzVar = new zzbz();
        m(new C2734l0(this, zzbzVar));
        return zzbzVar.V(500L);
    }

    public final String y() {
        zzbz zzbzVar = new zzbz();
        m(new C2710i0(this, zzbzVar));
        return zzbzVar.V(500L);
    }

    public final List z(String str, String str2) {
        zzbz zzbzVar = new zzbz();
        m(new C2662c0(this, str, str2, zzbzVar));
        List list = (List) zzbz.r4(zzbzVar.S(5000L), List.class);
        return list == null ? Collections.EMPTY_LIST : list;
    }
}
