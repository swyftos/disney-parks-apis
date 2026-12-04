package com.google.android.gms.measurement.internal;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.common.util.VisibleForTesting;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1354h extends C1392o2 {
    private Boolean b;
    private InterfaceC1349g c;
    private Boolean d;

    C1354h(W1 w1) {
        super(w1);
        this.c = new InterfaceC1349g() { // from class: com.google.android.gms.measurement.internal.f
            @Override // com.google.android.gms.measurement.internal.InterfaceC1349g
            public final String e(String str, String str2) {
                return null;
            }
        };
    }

    public static final long I() {
        return ((Long) C1366j1.e.a(null)).longValue();
    }

    public static final long i() {
        return ((Long) C1366j1.E.a(null)).longValue();
    }

    private final String j(String str, String str2) {
        try {
            String str3 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, "");
            C0819m.l(str3);
            return str3;
        } catch (ClassNotFoundException e) {
            this.a.b().r().b("Could not find SystemProperties class", e);
            return "";
        } catch (IllegalAccessException e2) {
            this.a.b().r().b("Could not access SystemProperties.get()", e2);
            return "";
        } catch (NoSuchMethodException e3) {
            this.a.b().r().b("Could not find SystemProperties.get() method", e3);
            return "";
        } catch (InvocationTargetException e4) {
            this.a.b().r().b("SystemProperties.get() threw an exception", e4);
            return "";
        }
    }

    public final boolean A() {
        Boolean boolT = t("google_analytics_adid_collection_enabled");
        return boolT == null || boolT.booleanValue();
    }

    public final boolean B(String str, C1361i1 c1361i1) {
        if (str == null) {
            return ((Boolean) c1361i1.a(null)).booleanValue();
        }
        String strE = this.c.e(str, c1361i1.b());
        return TextUtils.isEmpty(strE) ? ((Boolean) c1361i1.a(null)).booleanValue() : ((Boolean) c1361i1.a(Boolean.valueOf("1".equals(strE)))).booleanValue();
    }

    public final boolean C(String str) {
        return "1".equals(this.c.e(str, "gaia_collection_enabled"));
    }

    public final boolean D() {
        Boolean boolT = t("google_analytics_automatic_screen_reporting_enabled");
        return boolT == null || boolT.booleanValue();
    }

    public final boolean E() {
        this.a.d();
        Boolean boolT = t("firebase_analytics_collection_deactivated");
        return boolT != null && boolT.booleanValue();
    }

    public final boolean F(String str) {
        return "1".equals(this.c.e(str, "measurement.event_sampling_enabled"));
    }

    final boolean G() {
        if (this.b == null) {
            Boolean boolT = t("app_measurement_lite");
            this.b = boolT;
            if (boolT == null) {
                this.b = Boolean.FALSE;
            }
        }
        return this.b.booleanValue() || !this.a.s();
    }

    @EnsuresNonNull({"this.isMainProcess"})
    public final boolean H() {
        if (this.d == null) {
            synchronized (this) {
                try {
                    if (this.d == null) {
                        ApplicationInfo applicationInfo = this.a.f().getApplicationInfo();
                        String strA = B4.n.a();
                        if (applicationInfo != null) {
                            String str = applicationInfo.processName;
                            boolean z = false;
                            if (str != null && str.equals(strA)) {
                                z = true;
                            }
                            this.d = Boolean.valueOf(z);
                        }
                        if (this.d == null) {
                            this.d = Boolean.TRUE;
                            this.a.b().r().a("My process not in the list of running processes");
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.d.booleanValue();
    }

    public final double k(String str, C1361i1 c1361i1) {
        if (str == null) {
            return ((Double) c1361i1.a(null)).doubleValue();
        }
        String strE = this.c.e(str, c1361i1.b());
        if (TextUtils.isEmpty(strE)) {
            return ((Double) c1361i1.a(null)).doubleValue();
        }
        try {
            return ((Double) c1361i1.a(Double.valueOf(Double.parseDouble(strE)))).doubleValue();
        } catch (NumberFormatException unused) {
            return ((Double) c1361i1.a(null)).doubleValue();
        }
    }

    final int l(String str) {
        return p(str, C1366j1.I, 500, 2000);
    }

    public final int m() {
        t4 t4VarN = this.a.N();
        Boolean boolJ = t4VarN.a.L().J();
        if (t4VarN.o0() < 201500) {
            return (boolJ == null || boolJ.booleanValue()) ? 25 : 100;
        }
        return 100;
    }

    public final int n(String str) {
        return p(str, C1366j1.J, 25, 100);
    }

    public final int o(String str, C1361i1 c1361i1) {
        if (str == null) {
            return ((Integer) c1361i1.a(null)).intValue();
        }
        String strE = this.c.e(str, c1361i1.b());
        if (TextUtils.isEmpty(strE)) {
            return ((Integer) c1361i1.a(null)).intValue();
        }
        try {
            return ((Integer) c1361i1.a(Integer.valueOf(Integer.parseInt(strE)))).intValue();
        } catch (NumberFormatException unused) {
            return ((Integer) c1361i1.a(null)).intValue();
        }
    }

    public final int p(String str, C1361i1 c1361i1, int i, int i2) {
        return Math.max(Math.min(o(str, c1361i1), i2), i);
    }

    public final long q() {
        this.a.d();
        return 68000L;
    }

    public final long r(String str, C1361i1 c1361i1) {
        if (str == null) {
            return ((Long) c1361i1.a(null)).longValue();
        }
        String strE = this.c.e(str, c1361i1.b());
        if (TextUtils.isEmpty(strE)) {
            return ((Long) c1361i1.a(null)).longValue();
        }
        try {
            return ((Long) c1361i1.a(Long.valueOf(Long.parseLong(strE)))).longValue();
        } catch (NumberFormatException unused) {
            return ((Long) c1361i1.a(null)).longValue();
        }
    }

    @VisibleForTesting
    final Bundle s() {
        try {
            if (this.a.f().getPackageManager() == null) {
                this.a.b().r().a("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo applicationInfoC = D4.c.a(this.a.f()).c(this.a.f().getPackageName(), 128);
            if (applicationInfoC != null) {
                return applicationInfoC.metaData;
            }
            this.a.b().r().a("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            this.a.b().r().b("Failed to load metadata: Package name not found", e);
            return null;
        }
    }

    @VisibleForTesting
    final Boolean t(String str) {
        C0819m.f(str);
        Bundle bundleS = s();
        if (bundleS == null) {
            this.a.b().r().a("Failed to load metadata: Metadata bundle is null");
            return null;
        }
        if (bundleS.containsKey(str)) {
            return Boolean.valueOf(bundleS.getBoolean(str));
        }
        return null;
    }

    public final String u() {
        return j("debug.firebase.analytics.app", "");
    }

    public final String v() {
        return j("debug.deferred.deeplink", "");
    }

    final String w() {
        this.a.d();
        return "FA";
    }

    public final String x(String str, C1361i1 c1361i1) {
        return str == null ? (String) c1361i1.a(null) : (String) c1361i1.a(this.c.e(str, c1361i1.b()));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0042 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0043 A[Catch: NotFoundException -> 0x0048, TRY_LEAVE, TryCatch #0 {NotFoundException -> 0x0048, blocks: (B:11:0x002e, B:14:0x0043), top: B:19:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:19:0x002e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @VisibleForTesting
    final List y(String str) {
        Integer numValueOf;
        String[] stringArray;
        C0819m.f("analytics.safelisted_events");
        Bundle bundleS = s();
        if (bundleS != null) {
            if (bundleS.containsKey("analytics.safelisted_events")) {
                numValueOf = Integer.valueOf(bundleS.getInt("analytics.safelisted_events"));
            }
            if (numValueOf != null) {
                try {
                    stringArray = this.a.f().getResources().getStringArray(numValueOf.intValue());
                    if (stringArray == null) {
                        return null;
                    }
                    return Arrays.asList(stringArray);
                } catch (Resources.NotFoundException e) {
                    this.a.b().r().b("Failed to load string array from metadata: resource not found", e);
                }
            }
            return null;
        }
        this.a.b().r().a("Failed to load metadata: Metadata bundle is null");
        numValueOf = null;
        if (numValueOf != null) {
            stringArray = this.a.f().getResources().getStringArray(numValueOf.intValue());
            if (stringArray == null) {
                return null;
            }
            return Arrays.asList(stringArray);
        }
        return null;
    }

    final void z(InterfaceC1349g interfaceC1349g) {
        this.c = interfaceC1349g;
    }
}
