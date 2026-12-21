package com.google.android.gms.measurement.internal;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.common.util.VisibleForTesting;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3143h extends C3181o2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f29946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC3138g f29947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Boolean f29948d;

    C3143h(W1 w10) {
        super(w10);
        this.f29947c = new InterfaceC3138g() { // from class: com.google.android.gms.measurement.internal.f
            @Override // com.google.android.gms.measurement.internal.InterfaceC3138g
            public final String e(String str, String str2) {
                return null;
            }
        };
    }

    public static final long I() {
        return ((Long) C3155j1.f30035e.a(null)).longValue();
    }

    public static final long i() {
        return ((Long) C3155j1.f29999E.a(null)).longValue();
    }

    private final String j(String str, String str2) {
        try {
            String str3 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, "");
            C2608m.l(str3);
            return str3;
        } catch (ClassNotFoundException e10) {
            this.f30193a.b().r().b("Could not find SystemProperties class", e10);
            return "";
        } catch (IllegalAccessException e11) {
            this.f30193a.b().r().b("Could not access SystemProperties.get()", e11);
            return "";
        } catch (NoSuchMethodException e12) {
            this.f30193a.b().r().b("Could not find SystemProperties.get() method", e12);
            return "";
        } catch (InvocationTargetException e13) {
            this.f30193a.b().r().b("SystemProperties.get() threw an exception", e13);
            return "";
        }
    }

    public final boolean A() {
        Boolean boolT = t("google_analytics_adid_collection_enabled");
        return boolT == null || boolT.booleanValue();
    }

    public final boolean B(String str, C3150i1 c3150i1) {
        if (str == null) {
            return ((Boolean) c3150i1.a(null)).booleanValue();
        }
        String strE = this.f29947c.e(str, c3150i1.b());
        return TextUtils.isEmpty(strE) ? ((Boolean) c3150i1.a(null)).booleanValue() : ((Boolean) c3150i1.a(Boolean.valueOf("1".equals(strE)))).booleanValue();
    }

    public final boolean C(String str) {
        return "1".equals(this.f29947c.e(str, "gaia_collection_enabled"));
    }

    public final boolean D() {
        Boolean boolT = t("google_analytics_automatic_screen_reporting_enabled");
        return boolT == null || boolT.booleanValue();
    }

    public final boolean E() {
        this.f30193a.d();
        Boolean boolT = t("firebase_analytics_collection_deactivated");
        return boolT != null && boolT.booleanValue();
    }

    public final boolean F(String str) {
        return "1".equals(this.f29947c.e(str, "measurement.event_sampling_enabled"));
    }

    final boolean G() {
        if (this.f29946b == null) {
            Boolean boolT = t("app_measurement_lite");
            this.f29946b = boolT;
            if (boolT == null) {
                this.f29946b = Boolean.FALSE;
            }
        }
        return this.f29946b.booleanValue() || !this.f30193a.s();
    }

    @EnsuresNonNull({"this.isMainProcess"})
    public final boolean H() {
        if (this.f29948d == null) {
            synchronized (this) {
                try {
                    if (this.f29948d == null) {
                        ApplicationInfo applicationInfo = this.f30193a.f().getApplicationInfo();
                        String strA = A4.m.a();
                        if (applicationInfo != null) {
                            String str = applicationInfo.processName;
                            boolean z10 = false;
                            if (str != null && str.equals(strA)) {
                                z10 = true;
                            }
                            this.f29948d = Boolean.valueOf(z10);
                        }
                        if (this.f29948d == null) {
                            this.f29948d = Boolean.TRUE;
                            this.f30193a.b().r().a("My process not in the list of running processes");
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f29948d.booleanValue();
    }

    public final double k(String str, C3150i1 c3150i1) {
        if (str == null) {
            return ((Double) c3150i1.a(null)).doubleValue();
        }
        String strE = this.f29947c.e(str, c3150i1.b());
        if (TextUtils.isEmpty(strE)) {
            return ((Double) c3150i1.a(null)).doubleValue();
        }
        try {
            return ((Double) c3150i1.a(Double.valueOf(Double.parseDouble(strE)))).doubleValue();
        } catch (NumberFormatException unused) {
            return ((Double) c3150i1.a(null)).doubleValue();
        }
    }

    final int l(String str) {
        return p(str, C3155j1.f30007I, 500, 2000);
    }

    public final int m() {
        t4 t4VarN = this.f30193a.N();
        Boolean boolJ = t4VarN.f30193a.L().J();
        if (t4VarN.o0() < 201500) {
            return (boolJ == null || boolJ.booleanValue()) ? 25 : 100;
        }
        return 100;
    }

    public final int n(String str) {
        return p(str, C3155j1.f30009J, 25, 100);
    }

    public final int o(String str, C3150i1 c3150i1) {
        if (str == null) {
            return ((Integer) c3150i1.a(null)).intValue();
        }
        String strE = this.f29947c.e(str, c3150i1.b());
        if (TextUtils.isEmpty(strE)) {
            return ((Integer) c3150i1.a(null)).intValue();
        }
        try {
            return ((Integer) c3150i1.a(Integer.valueOf(Integer.parseInt(strE)))).intValue();
        } catch (NumberFormatException unused) {
            return ((Integer) c3150i1.a(null)).intValue();
        }
    }

    public final int p(String str, C3150i1 c3150i1, int i10, int i11) {
        return Math.max(Math.min(o(str, c3150i1), i11), i10);
    }

    public final long q() {
        this.f30193a.d();
        return 68000L;
    }

    public final long r(String str, C3150i1 c3150i1) {
        if (str == null) {
            return ((Long) c3150i1.a(null)).longValue();
        }
        String strE = this.f29947c.e(str, c3150i1.b());
        if (TextUtils.isEmpty(strE)) {
            return ((Long) c3150i1.a(null)).longValue();
        }
        try {
            return ((Long) c3150i1.a(Long.valueOf(Long.parseLong(strE)))).longValue();
        } catch (NumberFormatException unused) {
            return ((Long) c3150i1.a(null)).longValue();
        }
    }

    @VisibleForTesting
    final Bundle s() {
        try {
            if (this.f30193a.f().getPackageManager() == null) {
                this.f30193a.b().r().a("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo applicationInfoC = C4.c.a(this.f30193a.f()).c(this.f30193a.f().getPackageName(), 128);
            if (applicationInfoC != null) {
                return applicationInfoC.metaData;
            }
            this.f30193a.b().r().a("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e10) {
            this.f30193a.b().r().b("Failed to load metadata: Package name not found", e10);
            return null;
        }
    }

    @VisibleForTesting
    final Boolean t(String str) {
        C2608m.f(str);
        Bundle bundleS = s();
        if (bundleS == null) {
            this.f30193a.b().r().a("Failed to load metadata: Metadata bundle is null");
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
        this.f30193a.d();
        return "FA";
    }

    public final String x(String str, C3150i1 c3150i1) {
        return str == null ? (String) c3150i1.a(null) : (String) c3150i1.a(this.f29947c.e(str, c3150i1.b()));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0042 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0043 A[Catch: NotFoundException -> 0x0048, TRY_LEAVE, TryCatch #0 {NotFoundException -> 0x0048, blocks: (B:11:0x002e, B:14:0x0043), top: B:19:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:19:0x002e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @VisibleForTesting
    final List y(String str) {
        Integer numValueOf;
        String[] stringArray;
        C2608m.f("analytics.safelisted_events");
        Bundle bundleS = s();
        if (bundleS != null) {
            if (bundleS.containsKey("analytics.safelisted_events")) {
                numValueOf = Integer.valueOf(bundleS.getInt("analytics.safelisted_events"));
            }
            if (numValueOf != null) {
                try {
                    stringArray = this.f30193a.f().getResources().getStringArray(numValueOf.intValue());
                    if (stringArray == null) {
                        return null;
                    }
                    return Arrays.asList(stringArray);
                } catch (Resources.NotFoundException e10) {
                    this.f30193a.b().r().b("Failed to load string array from metadata: resource not found", e10);
                }
            }
            return null;
        }
        this.f30193a.b().r().a("Failed to load metadata: Metadata bundle is null");
        numValueOf = null;
        if (numValueOf != null) {
            stringArray = this.f30193a.f().getResources().getStringArray(numValueOf.intValue());
            if (stringArray == null) {
                return null;
            }
            return Arrays.asList(stringArray);
        }
        return null;
    }

    final void z(InterfaceC3138g interfaceC3138g) {
        this.f29947c = interfaceC3138g;
    }
}
