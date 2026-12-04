package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.os.Bundle;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.g3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1353g3 extends AbstractC1435x1 {
    private volatile Z2 c;
    private volatile Z2 d;

    @VisibleForTesting
    protected Z2 e;
    private final Map f;
    private Activity g;
    private volatile boolean h;
    private volatile Z2 i;
    private Z2 j;
    private boolean k;
    private final Object l;
    private Z2 m;
    private String n;

    public C1353g3(W1 w1) {
        super(w1);
        this.l = new Object();
        this.f = new ConcurrentHashMap();
    }

    private final Z2 H(Activity activity) {
        C0819m.l(activity);
        Z2 z2 = (Z2) this.f.get(activity);
        if (z2 == null) {
            Z2 z3 = new Z2(null, u(activity.getClass(), "Activity"), this.a.N().r0());
            this.f.put(activity, z3);
            z2 = z3;
        }
        return this.i != null ? this.i : z2;
    }

    private final void o(Activity activity, Z2 z2, boolean z) {
        Z2 z3;
        Z2 z8 = this.c == null ? this.d : this.c;
        if (z2.b == null) {
            z3 = new Z2(z2.a, activity != null ? u(activity.getClass(), "Activity") : null, z2.c, z2.e, z2.f);
        } else {
            z3 = z2;
        }
        this.d = this.c;
        this.c = z3;
        this.a.a().z(new RunnableC1323b3(this, z3, z8, this.a.c().c(), z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:49:0x00ba  */
    public final void p(Z2 z2, Z2 z3, long j, boolean z, Bundle bundle) {
        long j2;
        h();
        boolean z8 = false;
        boolean z9 = (z3 != null && z3.c == z2.c && T4.w.a(z3.b, z2.b) && T4.w.a(z3.a, z2.a)) ? false : true;
        if (z && this.e != null) {
            z8 = true;
        }
        if (z9) {
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            t4.y(z2, bundle2, true);
            if (z3 != null) {
                String str = z3.a;
                if (str != null) {
                    bundle2.putString("_pn", str);
                }
                String str2 = z3.b;
                if (str2 != null) {
                    bundle2.putString("_pc", str2);
                }
                bundle2.putLong("_pi", z3.c);
            }
            if (z8) {
                U3 u3 = this.a.M().e;
                long j3 = j - u3.b;
                u3.b = j;
                if (j3 > 0) {
                    this.a.N().w(bundle2, j3);
                }
            }
            if (!this.a.z().D()) {
                bundle2.putLong("_mst", 1L);
            }
            String str3 = true != z2.e ? "auto" : "app";
            long jA = this.a.c().a();
            if (z2.e) {
                long j4 = z2.f;
                if (j4 == 0) {
                    j2 = jA;
                } else {
                    j2 = j4;
                }
            } else {
                j2 = jA;
            }
            this.a.I().v(str3, "_vs", j2, bundle2);
        }
        if (z8) {
            q(this.e, true, j);
        }
        this.e = z2;
        if (z2.e) {
            this.j = z2;
        }
        this.a.L().u(z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q(Z2 z2, boolean z, long j) {
        this.a.y().n(this.a.c().c());
        if (!this.a.M().e.d(z2 != null && z2.d, z, j) || z2 == null) {
            return;
        }
        z2.d = false;
    }

    static /* bridge */ /* synthetic */ void x(C1353g3 c1353g3, Bundle bundle, Z2 z2, Z2 z3, long j) {
        bundle.remove("screen_name");
        bundle.remove("screen_class");
        c1353g3.p(z2, z3, j, true, c1353g3.a.N().v0(null, "screen_view", bundle, null, false));
    }

    public final void A(Activity activity) {
        synchronized (this.l) {
            try {
                if (activity == this.g) {
                    this.g = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.a.z().D()) {
            this.f.remove(activity);
        }
    }

    public final void B(Activity activity) {
        synchronized (this.l) {
            this.k = false;
            this.h = true;
        }
        long jC = this.a.c().c();
        if (!this.a.z().D()) {
            this.c = null;
            this.a.a().z(new RunnableC1335d3(this, jC));
        } else {
            Z2 z2H = H(activity);
            this.d = this.c;
            this.c = null;
            this.a.a().z(new RunnableC1341e3(this, z2H, jC));
        }
    }

    public final void C(Activity activity) {
        synchronized (this.l) {
            this.k = true;
            if (activity != this.g) {
                synchronized (this.l) {
                    this.g = activity;
                    this.h = false;
                }
                if (this.a.z().D()) {
                    this.i = null;
                    this.a.a().z(new RunnableC1347f3(this));
                }
            }
        }
        if (!this.a.z().D()) {
            this.c = this.i;
            this.a.a().z(new RunnableC1329c3(this));
        } else {
            o(activity, H(activity), false);
            B0 b0Y = this.a.y();
            b0Y.a.a().z(new RunnableC1314a0(b0Y, b0Y.a.c().c()));
        }
    }

    public final void D(Activity activity, Bundle bundle) {
        Z2 z2;
        if (!this.a.z().D() || bundle == null || (z2 = (Z2) this.f.get(activity)) == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong("id", z2.c);
        bundle2.putString("name", z2.a);
        bundle2.putString("referrer_name", z2.b);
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
        if (!this.a.z().D()) {
            this.a.b().x().a("setCurrentScreen cannot be called while screen reporting is disabled.");
            return;
        }
        Z2 z2 = this.c;
        if (z2 == null) {
            this.a.b().x().a("setCurrentScreen cannot be called while no activity active");
            return;
        }
        if (this.f.get(activity) == null) {
            this.a.b().x().a("setCurrentScreen must be called with an activity in the activity lifecycle");
            return;
        }
        if (str2 == null) {
            str2 = u(activity.getClass(), "Activity");
        }
        boolean zA = T4.w.a(z2.b, str2);
        boolean zA2 = T4.w.a(z2.a, str);
        if (zA && zA2) {
            this.a.b().x().a("setCurrentScreen cannot be called with the same class and name");
            return;
        }
        if (str != null) {
            if (str.length() > 0) {
                this.a.z();
            }
            this.a.b().x().b("Invalid screen name length in setCurrentScreen. Length", Integer.valueOf(str.length()));
            return;
        }
        if (str2 != null) {
            if (str2.length() > 0) {
                this.a.z();
            }
            this.a.b().x().b("Invalid class name length in setCurrentScreen. Length", Integer.valueOf(str2.length()));
            return;
        }
        this.a.b().v().c("Setting current screen to name, class", str == null ? "null" : str, str2);
        Z2 z3 = new Z2(str, str2, this.a.N().r0());
        this.f.put(activity, z3);
        o(activity, z3, true);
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
    public final void F(Bundle bundle, long j) {
        synchronized (this.l) {
            try {
                if (!this.k) {
                    this.a.b().x().a("Cannot log screen view event when the app is in the background.");
                    return;
                }
                String string = bundle.getString("screen_name");
                if (string != null) {
                    if (string.length() > 0) {
                        int length = string.length();
                        this.a.z();
                    }
                    this.a.b().x().b("Invalid screen name length for screen view. Length", Integer.valueOf(string.length()));
                    return;
                }
                String string2 = bundle.getString("screen_class");
                if (string2 != null) {
                    if (string2.length() > 0) {
                        int length2 = string2.length();
                        this.a.z();
                    }
                    this.a.b().x().b("Invalid screen class length for screen view. Length", Integer.valueOf(string2.length()));
                    return;
                }
                if (string2 == null) {
                    Activity activity = this.g;
                    string2 = activity != null ? u(activity.getClass(), "Activity") : "Activity";
                }
                String str = string2;
                Z2 z2 = this.c;
                if (this.h && z2 != null) {
                    this.h = false;
                    boolean zA = T4.w.a(z2.b, str);
                    boolean zA2 = T4.w.a(z2.a, string);
                    if (zA && zA2) {
                        this.a.b().x().a("Ignoring call to log screen view event with duplicate parameters.");
                        return;
                    }
                }
                this.a.b().v().c("Logging screen view with name, class", string == null ? "null" : string, str == null ? "null" : str);
                Z2 z3 = this.c == null ? this.d : this.c;
                Z2 z8 = new Z2(string, str, this.a.N().r0(), true, j);
                this.c = z8;
                this.d = z3;
                this.i = z8;
                this.a.a().z(new RunnableC1317a3(this, bundle, z8, z3, this.a.c().c()));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void G(String str, Z2 z2) {
        h();
        synchronized (this) {
            try {
                String str2 = this.n;
                if (str2 == null || str2.equals(str) || z2 != null) {
                    this.n = str;
                    this.m = z2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1435x1
    protected final boolean n() {
        return false;
    }

    public final Z2 s() {
        return this.c;
    }

    public final Z2 t(boolean z) {
        i();
        h();
        if (!z) {
            return this.e;
        }
        Z2 z2 = this.e;
        return z2 != null ? z2 : this.j;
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
        this.a.z();
        if (length2 <= 100) {
            return str2;
        }
        this.a.z();
        return str2.substring(0, 100);
    }

    public final void z(Activity activity, Bundle bundle) {
        Bundle bundle2;
        if (!this.a.z().D() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.f.put(activity, new Z2(bundle2.getString("name"), bundle2.getString("referrer_name"), bundle2.getLong("id")));
    }
}
