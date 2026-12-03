package com.google.android.gms.measurement.internal;

import T4.EnumC0754a;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.internal.measurement.n6;
import com.google.android.gms.internal.measurement.t6;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.k1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1371k1 extends AbstractC1435x1 {
    private String c;
    private String d;
    private int e;
    private String f;
    private String g;
    private long h;
    private final long i;
    private List j;
    private String k;
    private int l;
    private String m;
    private String n;
    private String o;
    private long p;
    private String q;

    C1371k1(W1 w1, long j) {
        super(w1);
        this.p = 0L;
        this.q = null;
        this.i = j;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:37:0x0101  */
    /* JADX WARN: Code duplicated, block: B:38:0x0111  */
    /* JADX WARN: Code duplicated, block: B:39:0x0121  */
    /* JADX WARN: Code duplicated, block: B:40:0x0131  */
    /* JADX WARN: Code duplicated, block: B:41:0x0141  */
    /* JADX WARN: Code duplicated, block: B:42:0x0151  */
    /* JADX WARN: Code duplicated, block: B:45:0x016b  */
    /* JADX WARN: Code duplicated, block: B:48:0x018b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0194 A[Catch: IllegalStateException -> 0x01bb, TryCatch #3 {IllegalStateException -> 0x01bb, blocks: (B:46:0x0173, B:49:0x018c, B:51:0x0194, B:55:0x01b2, B:54:0x01ae, B:59:0x01bf, B:61:0x01d5, B:63:0x01da, B:62:0x01d8), top: B:90:0x0173 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:54:0x01ae A[Catch: IllegalStateException -> 0x01bb, TryCatch #3 {IllegalStateException -> 0x01bb, blocks: (B:46:0x0173, B:49:0x018c, B:51:0x0194, B:55:0x01b2, B:54:0x01ae, B:59:0x01bf, B:61:0x01d5, B:63:0x01da, B:62:0x01d8), top: B:90:0x0173 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x01bf A[Catch: IllegalStateException -> 0x01bb, TryCatch #3 {IllegalStateException -> 0x01bb, blocks: (B:46:0x0173, B:49:0x018c, B:51:0x0194, B:55:0x01b2, B:54:0x01ae, B:59:0x01bf, B:61:0x01d5, B:63:0x01da, B:62:0x01d8), top: B:90:0x0173 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x01d5 A[Catch: IllegalStateException -> 0x01bb, TryCatch #3 {IllegalStateException -> 0x01bb, blocks: (B:46:0x0173, B:49:0x018c, B:51:0x0194, B:55:0x01b2, B:54:0x01ae, B:59:0x01bf, B:61:0x01d5, B:63:0x01da, B:62:0x01d8), top: B:90:0x0173 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x01d8 A[Catch: IllegalStateException -> 0x01bb, TryCatch #3 {IllegalStateException -> 0x01bb, blocks: (B:46:0x0173, B:49:0x018c, B:51:0x0194, B:55:0x01b2, B:54:0x01ae, B:59:0x01bf, B:61:0x01d5, B:63:0x01da, B:62:0x01d8), top: B:90:0x0173 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0208  */
    /* JADX WARN: Code duplicated, block: B:71:0x020e  */
    /* JADX WARN: Code duplicated, block: B:72:0x021e  */
    /* JADX WARN: Code duplicated, block: B:75:0x0228  */
    /* JADX WARN: Code duplicated, block: B:78:0x023d  */
    /* JADX WARN: Code duplicated, block: B:80:0x0241  */
    /* JADX WARN: Code duplicated, block: B:82:0x024e  */
    /* JADX WARN: Code duplicated, block: B:92:0x023d A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.measurement.internal.AbstractC1435x1
    @EnsuresNonNull({"appId", "appStore", "appName", "gmpAppId", "gaAppId"})
    protected final void l() {
        String str;
        String string;
        Object[] objArr;
        int iX;
        List listY;
        Iterator it;
        String strC;
        String str2;
        Context contextF;
        String strR;
        String packageName = this.a.f().getPackageName();
        PackageManager packageManager = this.a.f().getPackageManager();
        int i = Integer.MIN_VALUE;
        String installerPackageName = "unknown";
        String str3 = "Unknown";
        try {
            if (packageManager != null) {
                try {
                    installerPackageName = packageManager.getInstallerPackageName(packageName);
                } catch (IllegalArgumentException unused) {
                    this.a.b().r().b("Error retrieving app installer package name. appId", C1410s1.z(packageName));
                }
                if (installerPackageName == null) {
                    installerPackageName = "manual_install";
                } else if ("com.android.vending".equals(installerPackageName)) {
                    installerPackageName = "";
                }
                try {
                    PackageInfo packageInfo = packageManager.getPackageInfo(this.a.f().getPackageName(), 0);
                    if (packageInfo != null) {
                        CharSequence applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                        string = !TextUtils.isEmpty(applicationLabel) ? applicationLabel.toString() : "Unknown";
                        try {
                            str3 = packageInfo.versionName;
                            i = packageInfo.versionCode;
                        } catch (PackageManager.NameNotFoundException unused2) {
                            str = str3;
                            str3 = string;
                            this.a.b().r().c("Error retrieving package info. appId, appName", C1410s1.z(packageName), str3);
                            string = str3;
                            str3 = str;
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused3) {
                    str = "Unknown";
                }
                this.c = packageName;
                this.f = installerPackageName;
                this.d = str3;
                this.e = i;
                this.g = string;
                this.h = 0L;
                if (TextUtils.isEmpty(this.a.O()) && "am".equals(this.a.P())) {
                    objArr = true;
                } else {
                    objArr = false;
                }
                iX = this.a.x();
                switch (iX) {
                    case 0:
                        this.a.b().v().a("App measurement collection enabled");
                        break;
                    case 1:
                        this.a.b().u().a("App measurement deactivated via the manifest");
                        break;
                    case 2:
                        this.a.b().v().a("App measurement deactivated via the init parameters");
                        break;
                    case 3:
                        this.a.b().u().a("App measurement disabled by setAnalyticsCollectionEnabled(false)");
                        break;
                    case 4:
                        this.a.b().u().a("App measurement disabled via the manifest");
                        break;
                    case 5:
                        this.a.b().v().a("App measurement disabled via the init parameters");
                        break;
                    case 6:
                        this.a.b().x().a("App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics");
                        break;
                    case 7:
                        this.a.b().u().a("App measurement disabled via the global data collection setting");
                        break;
                    default:
                        this.a.b().u().a("App measurement disabled due to denied storage consent");
                        break;
                }
                this.m = "";
                this.n = "";
                this.a.d();
                if (objArr != false) {
                    this.n = this.a.O();
                }
                strC = T4.v.c(this.a.f(), "google_app_id", this.a.R());
                this.m = true != TextUtils.isEmpty(strC) ? strC : "";
                if (!TextUtils.isEmpty(strC)) {
                    contextF = this.a.f();
                    strR = this.a.R();
                    C0819m.l(contextF);
                    Resources resources = contextF.getResources();
                    if (!TextUtils.isEmpty(strR)) {
                        strR = T4.k.a(contextF);
                    }
                    this.n = T4.k.b("admob_app_id", resources, strR);
                }
                if (iX == 0) {
                    C1401q1 c1401q1V = this.a.b().v();
                    String str4 = this.c;
                    if (TextUtils.isEmpty(this.m)) {
                        str2 = this.n;
                    } else {
                        str2 = this.m;
                    }
                    c1401q1V.c("App measurement enabled for app package, google app id", str4, str2);
                }
                this.j = null;
                this.a.d();
                listY = this.a.z().y("analytics.safelisted_events");
                if (listY != null) {
                    this.j = listY;
                } else if (listY.isEmpty()) {
                    this.a.b().x().a("Safelisted event list is empty. Ignoring");
                } else {
                    it = listY.iterator();
                    do {
                        if (it.hasNext()) {
                            this.j = listY;
                        }
                    } while (this.a.N().Q("safelisted event", (String) it.next()));
                }
                if (packageManager != null) {
                    this.l = D4.a.a(this.a.f()) ? 1 : 0;
                } else {
                    this.l = 0;
                }
            }
            this.a.b().r().b("PackageManager is null, app identity information might be inaccurate. appId", C1410s1.z(packageName));
            strC = T4.v.c(this.a.f(), "google_app_id", this.a.R());
            this.m = true != TextUtils.isEmpty(strC) ? strC : "";
            if (!TextUtils.isEmpty(strC)) {
                contextF = this.a.f();
                strR = this.a.R();
                C0819m.l(contextF);
                Resources resources2 = contextF.getResources();
                if (!TextUtils.isEmpty(strR)) {
                    strR = T4.k.a(contextF);
                }
                this.n = T4.k.b("admob_app_id", resources2, strR);
            }
            if (iX == 0) {
                C1401q1 c1401q1V2 = this.a.b().v();
                String str5 = this.c;
                if (TextUtils.isEmpty(this.m)) {
                    str2 = this.n;
                } else {
                    str2 = this.m;
                }
                c1401q1V2.c("App measurement enabled for app package, google app id", str5, str2);
            }
        } catch (IllegalStateException e) {
            this.a.b().r().c("Fetching Google App Id failed with exception. appId", C1410s1.z(packageName), e);
        }
        string = "Unknown";
        this.c = packageName;
        this.f = installerPackageName;
        this.d = str3;
        this.e = i;
        this.g = string;
        this.h = 0L;
        if (TextUtils.isEmpty(this.a.O())) {
            objArr = false;
        } else {
            objArr = false;
        }
        iX = this.a.x();
        switch (iX) {
            case 0:
                this.a.b().v().a("App measurement collection enabled");
                break;
            case 1:
                this.a.b().u().a("App measurement deactivated via the manifest");
                break;
            case 2:
                this.a.b().v().a("App measurement deactivated via the init parameters");
                break;
            case 3:
                this.a.b().u().a("App measurement disabled by setAnalyticsCollectionEnabled(false)");
                break;
            case 4:
                this.a.b().u().a("App measurement disabled via the manifest");
                break;
            case 5:
                this.a.b().v().a("App measurement disabled via the init parameters");
                break;
            case 6:
                this.a.b().x().a("App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics");
                break;
            case 7:
                this.a.b().u().a("App measurement disabled via the global data collection setting");
                break;
            default:
                this.a.b().u().a("App measurement disabled due to denied storage consent");
                break;
        }
        this.m = "";
        this.n = "";
        this.a.d();
        if (objArr != false) {
            this.n = this.a.O();
        }
        this.j = null;
        this.a.d();
        listY = this.a.z().y("analytics.safelisted_events");
        if (listY != null) {
            this.j = listY;
        } else if (listY.isEmpty()) {
            this.a.b().x().a("Safelisted event list is empty. Ignoring");
        } else {
            it = listY.iterator();
            do {
                if (it.hasNext()) {
                    this.j = listY;
                }
            } while (this.a.N().Q("safelisted event", (String) it.next()));
        }
        if (packageManager != null) {
            this.l = D4.a.a(this.a.f()) ? 1 : 0;
        } else {
            this.l = 0;
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1435x1
    protected final boolean n() {
        return true;
    }

    final int o() {
        i();
        return this.l;
    }

    final int p() {
        i();
        return this.e;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    final y4 q(String str) {
        boolean z;
        String str2;
        long j;
        h();
        String strS = s();
        String strT = t();
        i();
        String str3 = this.d;
        i();
        long j2 = this.e;
        i();
        C0819m.l(this.f);
        String str4 = this.f;
        this.a.z().q();
        i();
        h();
        long j3 = this.h;
        if (j3 == 0) {
            t4 t4VarN = this.a.N();
            Context contextF = this.a.f();
            String packageName = this.a.f().getPackageName();
            t4VarN.h();
            C0819m.l(contextF);
            C0819m.f(packageName);
            PackageManager packageManager = contextF.getPackageManager();
            MessageDigest messageDigestT = t4.t();
            long jQ0 = -1;
            if (messageDigestT == null) {
                t4VarN.a.b().r().a("Could not get MD5 instance");
            } else {
                if (packageManager != null) {
                    try {
                        if (t4VarN.V(contextF, packageName)) {
                            jQ0 = 0;
                        } else {
                            Signature[] signatureArr = D4.c.a(contextF).e(t4VarN.a.f().getPackageName(), 64).signatures;
                            if (signatureArr == null || signatureArr.length <= 0) {
                                t4VarN.a.b().w().a("Could not get signatures");
                            } else {
                                jQ0 = t4.q0(messageDigestT.digest(signatureArr[0].toByteArray()));
                            }
                        }
                    } catch (PackageManager.NameNotFoundException e) {
                        t4VarN.a.b().r().b("Package name not found", e);
                        j3 = 0;
                    }
                }
                j3 = 0;
                this.h = j3;
            }
            j3 = jQ0;
            this.h = j3;
        }
        boolean zO = this.a.o();
        boolean z2 = !this.a.F().p;
        h();
        if (this.a.o()) {
            t6.b();
            if (this.a.z().B(null, C1366j1.c0)) {
                this.a.b().v().a("Disabled IID for tests.");
            } else {
                try {
                    Class<?> clsLoadClass = this.a.f().getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics");
                    if (clsLoadClass != null) {
                        try {
                            Object objInvoke = clsLoadClass.getDeclaredMethod("getInstance", Context.class).invoke(null, this.a.f());
                            if (objInvoke != null) {
                                z = zO;
                                try {
                                    str2 = (String) clsLoadClass.getDeclaredMethod("getFirebaseInstanceId", new Class[0]).invoke(objInvoke, new Object[0]);
                                } catch (Exception unused) {
                                    this.a.b().x().a("Failed to retrieve Firebase Instance Id");
                                    str2 = null;
                                }
                            }
                        } catch (Exception unused2) {
                            z = zO;
                            this.a.b().y().a("Failed to obtain Firebase Analytics instance");
                        }
                    }
                } catch (ClassNotFoundException unused3) {
                    z = zO;
                }
            }
            z = zO;
            str2 = null;
        } else {
            z = zO;
            str2 = null;
        }
        W1 w1 = this.a;
        long jA = w1.F().e.a();
        long jMin = jA == 0 ? w1.G : Math.min(w1.G, jA);
        i();
        int i = this.l;
        boolean zA = this.a.z().A();
        G1 g1F = this.a.F();
        g1F.h();
        boolean z3 = g1F.o().getBoolean("deferred_analytics_collection", false);
        i();
        String str5 = this.n;
        Boolean boolT = this.a.z().t("google_analytics_default_allow_ad_personalization_signals");
        Boolean boolValueOf = boolT == null ? null : Boolean.valueOf(!boolT.booleanValue());
        long j4 = this.i;
        List list = this.j;
        String strH = this.a.F().q().h();
        if (this.k == null) {
            j = j4;
            if (this.a.z().B(null, C1366j1.G0)) {
                this.k = this.a.N().q();
            } else {
                this.k = "";
            }
        } else {
            j = j4;
        }
        String str6 = this.k;
        n6.b();
        String str7 = null;
        if (this.a.z().B(null, C1366j1.B0)) {
            h();
            if (this.p != 0) {
                long jA2 = this.a.c().a() - this.p;
                if (this.o != null && jA2 > 86400000 && this.q == null) {
                    v();
                }
            }
            if (this.o == null) {
                v();
            }
            str7 = this.o;
        }
        return new y4(strS, strT, str3, j2, str4, 68000L, j3, str, z, z2, str2, 0L, jMin, i, zA, z3, str5, boolValueOf, j, list, (String) null, strH, str6, str7);
    }

    final String r() {
        i();
        return this.n;
    }

    final String s() {
        i();
        C0819m.l(this.c);
        return this.c;
    }

    final String t() {
        h();
        i();
        C0819m.l(this.m);
        return this.m;
    }

    final List u() {
        return this.j;
    }

    final void v() {
        String str;
        h();
        if (this.a.F().q().i(EnumC0754a.ANALYTICS_STORAGE)) {
            byte[] bArr = new byte[16];
            this.a.N().u().nextBytes(bArr);
            str = String.format(Locale.US, "%032x", new BigInteger(1, bArr));
        } else {
            this.a.b().q().a("Analytics Storage consent is not granted");
            str = null;
        }
        this.a.b().q().a(String.format("Resetting session stitching token to %s", str == null ? "null" : "not null"));
        this.o = str;
        this.p = this.a.c().a();
    }

    final boolean w(String str) {
        String str2 = this.q;
        boolean z = false;
        if (str2 != null && !str2.equals(str)) {
            z = true;
        }
        this.q = str;
        return z;
    }
}
