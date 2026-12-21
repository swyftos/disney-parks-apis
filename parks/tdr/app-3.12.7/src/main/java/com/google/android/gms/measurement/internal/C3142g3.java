package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.os.Bundle;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.g3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3142g3 extends AbstractC3224x1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile Z2 f29932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile Z2 f29933d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @VisibleForTesting
    protected Z2 f29934e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f29935f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Activity f29936g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile boolean f29937h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile Z2 f29938i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Z2 f29939j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f29940k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Object f29941l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Z2 f29942m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f29943n;

    public C3142g3(W1 w10) {
        super(w10);
        this.f29941l = new Object();
        this.f29935f = new ConcurrentHashMap();
    }

    private final Z2 H(Activity activity) {
        C2608m.l(activity);
        Z2 z10 = (Z2) this.f29935f.get(activity);
        if (z10 == null) {
            Z2 z11 = new Z2(null, u(activity.getClass(), "Activity"), this.f30193a.N().r0());
            this.f29935f.put(activity, z11);
            z10 = z11;
        }
        return this.f29938i != null ? this.f29938i : z10;
    }

    private final void o(Activity activity, Z2 z10, boolean z11) {
        Z2 z12;
        Z2 z13 = this.f29932c == null ? this.f29933d : this.f29932c;
        if (z10.f29845b == null) {
            z12 = new Z2(z10.f29844a, activity != null ? u(activity.getClass(), "Activity") : null, z10.f29846c, z10.f29848e, z10.f29849f);
        } else {
            z12 = z10;
        }
        this.f29933d = this.f29932c;
        this.f29932c = z12;
        this.f30193a.a().z(new RunnableC3112b3(this, z12, z13, this.f30193a.c().c(), z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:49:0x00ba  */
    public final void p(Z2 z10, Z2 z11, long j10, boolean z12, Bundle bundle) {
        long j11;
        h();
        boolean z13 = false;
        boolean z14 = (z11 != null && z11.f29846c == z10.f29846c && S4.w.a(z11.f29845b, z10.f29845b) && S4.w.a(z11.f29844a, z10.f29844a)) ? false : true;
        if (z12 && this.f29934e != null) {
            z13 = true;
        }
        if (z14) {
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            t4.y(z10, bundle2, true);
            if (z11 != null) {
                String str = z11.f29844a;
                if (str != null) {
                    bundle2.putString("_pn", str);
                }
                String str2 = z11.f29845b;
                if (str2 != null) {
                    bundle2.putString("_pc", str2);
                }
                bundle2.putLong("_pi", z11.f29846c);
            }
            if (z13) {
                U3 u10 = this.f30193a.M().f29825e;
                long j12 = j10 - u10.f29770b;
                u10.f29770b = j10;
                if (j12 > 0) {
                    this.f30193a.N().w(bundle2, j12);
                }
            }
            if (!this.f30193a.z().D()) {
                bundle2.putLong("_mst", 1L);
            }
            String str3 = true != z10.f29848e ? "auto" : "app";
            long jA = this.f30193a.c().a();
            if (z10.f29848e) {
                long j13 = z10.f29849f;
                if (j13 == 0) {
                    j11 = jA;
                } else {
                    j11 = j13;
                }
            } else {
                j11 = jA;
            }
            this.f30193a.I().v(str3, "_vs", j11, bundle2);
        }
        if (z13) {
            q(this.f29934e, true, j10);
        }
        this.f29934e = z10;
        if (z10.f29848e) {
            this.f29939j = z10;
        }
        this.f30193a.L().u(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q(Z2 z10, boolean z11, long j10) {
        this.f30193a.y().n(this.f30193a.c().c());
        if (!this.f30193a.M().f29825e.d(z10 != null && z10.f29847d, z11, j10) || z10 == null) {
            return;
        }
        z10.f29847d = false;
    }

    static /* bridge */ /* synthetic */ void x(C3142g3 c3142g3, Bundle bundle, Z2 z10, Z2 z11, long j10) {
        bundle.remove("screen_name");
        bundle.remove("screen_class");
        c3142g3.p(z10, z11, j10, true, c3142g3.f30193a.N().v0(null, "screen_view", bundle, null, false));
    }

    public final void A(Activity activity) {
        synchronized (this.f29941l) {
            try {
                if (activity == this.f29936g) {
                    this.f29936g = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.f30193a.z().D()) {
            this.f29935f.remove(activity);
        }
    }

    public final void B(Activity activity) {
        synchronized (this.f29941l) {
            this.f29940k = false;
            this.f29937h = true;
        }
        long jC = this.f30193a.c().c();
        if (!this.f30193a.z().D()) {
            this.f29932c = null;
            this.f30193a.a().z(new RunnableC3124d3(this, jC));
        } else {
            Z2 z2H = H(activity);
            this.f29933d = this.f29932c;
            this.f29932c = null;
            this.f30193a.a().z(new RunnableC3130e3(this, z2H, jC));
        }
    }

    public final void C(Activity activity) {
        synchronized (this.f29941l) {
            this.f29940k = true;
            if (activity != this.f29936g) {
                synchronized (this.f29941l) {
                    this.f29936g = activity;
                    this.f29937h = false;
                }
                if (this.f30193a.z().D()) {
                    this.f29938i = null;
                    this.f30193a.a().z(new RunnableC3136f3(this));
                }
            }
        }
        if (!this.f30193a.z().D()) {
            this.f29932c = this.f29938i;
            this.f30193a.a().z(new RunnableC3118c3(this));
        } else {
            o(activity, H(activity), false);
            B0 b0Y = this.f30193a.y();
            b0Y.f30193a.a().z(new RunnableC3103a0(b0Y, b0Y.f30193a.c().c()));
        }
    }

    public final void D(Activity activity, Bundle bundle) {
        Z2 z10;
        if (!this.f30193a.z().D() || bundle == null || (z10 = (Z2) this.f29935f.get(activity)) == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong("id", z10.f29846c);
        bundle2.putString("name", z10.f29844a);
        bundle2.putString("referrer_name", z10.f29845b);
        bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0088, code lost:
    
        if (r5.length() <= 100) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b4, code lost:
    
        if (r6.length() <= 100) goto L39;
     */
    @Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E(Activity activity, String str, String str2) {
        if (!this.f30193a.z().D()) {
            this.f30193a.b().x().a("setCurrentScreen cannot be called while screen reporting is disabled.");
            return;
        }
        Z2 z10 = this.f29932c;
        if (z10 == null) {
            this.f30193a.b().x().a("setCurrentScreen cannot be called while no activity active");
            return;
        }
        if (this.f29935f.get(activity) == null) {
            this.f30193a.b().x().a("setCurrentScreen must be called with an activity in the activity lifecycle");
            return;
        }
        if (str2 == null) {
            str2 = u(activity.getClass(), "Activity");
        }
        boolean zA = S4.w.a(z10.f29845b, str2);
        boolean zA2 = S4.w.a(z10.f29844a, str);
        if (zA && zA2) {
            this.f30193a.b().x().a("setCurrentScreen cannot be called with the same class and name");
            return;
        }
        if (str != null) {
            if (str.length() > 0) {
                this.f30193a.z();
            }
            this.f30193a.b().x().b("Invalid screen name length in setCurrentScreen. Length", Integer.valueOf(str.length()));
            return;
        }
        if (str2 != null) {
            if (str2.length() > 0) {
                this.f30193a.z();
            }
            this.f30193a.b().x().b("Invalid class name length in setCurrentScreen. Length", Integer.valueOf(str2.length()));
            return;
        }
        this.f30193a.b().v().c("Setting current screen to name, class", str == null ? "null" : str, str2);
        Z2 z11 = new Z2(str, str2, this.f30193a.N().r0());
        this.f29935f.put(activity, z11);
        o(activity, z11, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0035, code lost:
    
        if (r2 > 100) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0067, code lost:
    
        if (r4 > 100) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F(Bundle bundle, long j10) {
        synchronized (this.f29941l) {
            try {
                if (!this.f29940k) {
                    this.f30193a.b().x().a("Cannot log screen view event when the app is in the background.");
                    return;
                }
                String string = bundle.getString("screen_name");
                if (string != null) {
                    if (string.length() > 0) {
                        int length = string.length();
                        this.f30193a.z();
                    }
                    this.f30193a.b().x().b("Invalid screen name length for screen view. Length", Integer.valueOf(string.length()));
                    return;
                }
                String string2 = bundle.getString("screen_class");
                if (string2 != null) {
                    if (string2.length() > 0) {
                        int length2 = string2.length();
                        this.f30193a.z();
                    }
                    this.f30193a.b().x().b("Invalid screen class length for screen view. Length", Integer.valueOf(string2.length()));
                    return;
                }
                if (string2 == null) {
                    Activity activity = this.f29936g;
                    string2 = activity != null ? u(activity.getClass(), "Activity") : "Activity";
                }
                String str = string2;
                Z2 z10 = this.f29932c;
                if (this.f29937h && z10 != null) {
                    this.f29937h = false;
                    boolean zA = S4.w.a(z10.f29845b, str);
                    boolean zA2 = S4.w.a(z10.f29844a, string);
                    if (zA && zA2) {
                        this.f30193a.b().x().a("Ignoring call to log screen view event with duplicate parameters.");
                        return;
                    }
                }
                this.f30193a.b().v().c("Logging screen view with name, class", string == null ? "null" : string, str == null ? "null" : str);
                Z2 z11 = this.f29932c == null ? this.f29933d : this.f29932c;
                Z2 z12 = new Z2(string, str, this.f30193a.N().r0(), true, j10);
                this.f29932c = z12;
                this.f29933d = z11;
                this.f29938i = z12;
                this.f30193a.a().z(new RunnableC3106a3(this, bundle, z12, z11, this.f30193a.c().c()));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void G(String str, Z2 z10) {
        h();
        synchronized (this) {
            try {
                String str2 = this.f29943n;
                if (str2 == null || str2.equals(str) || z10 != null) {
                    this.f29943n = str;
                    this.f29942m = z10;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3224x1
    protected final boolean n() {
        return false;
    }

    public final Z2 s() {
        return this.f29932c;
    }

    public final Z2 t(boolean z10) {
        i();
        h();
        if (!z10) {
            return this.f29934e;
        }
        Z2 z11 = this.f29934e;
        return z11 != null ? z11 : this.f29939j;
    }

    @VisibleForTesting
    final String u(Class cls, String str) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            return "Activity";
        }
        String[] strArrSplit = canonicalName.split("\\.");
        int length = strArrSplit.length;
        String str2 = length > 0 ? strArrSplit[length - 1] : "";
        int length2 = str2.length();
        this.f30193a.z();
        if (length2 <= 100) {
            return str2;
        }
        this.f30193a.z();
        return str2.substring(0, 100);
    }

    public final void z(Activity activity, Bundle bundle) {
        Bundle bundle2;
        if (!this.f30193a.z().D() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.f29935f.put(activity, new Z2(bundle2.getString("name"), bundle2.getString("referrer_name"), bundle2.getLong("id")));
    }
}
