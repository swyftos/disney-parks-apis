package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C1041y5;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class S2 implements Runnable {
    final /* synthetic */ boolean a;
    final /* synthetic */ Uri b;
    final /* synthetic */ String c;
    final /* synthetic */ String d;
    final /* synthetic */ T2 e;

    S2(T2 t2, boolean z, Uri uri, String str, String str2) {
        this.e = t2;
        this.a = z;
        this.b = uri;
        this.c = str;
        this.d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundleT0;
        String str;
        T2 t2 = this.e;
        boolean z = this.a;
        Uri uri = this.b;
        String str2 = this.c;
        String str3 = this.d;
        t2.a.h();
        try {
            t4 t4VarN = t2.a.a.N();
            C1041y5.b();
            C1354h c1354hZ = t2.a.a.z();
            C1361i1 c1361i1 = C1366j1.o0;
            boolean zB = c1354hZ.B(null, c1361i1);
            C1041y5.b();
            C1354h c1354hZ2 = t2.a.a.z();
            C1361i1 c1361i2 = C1366j1.p0;
            boolean zB2 = c1354hZ2.B(null, c1361i2);
            if (TextUtils.isEmpty(str3)) {
                bundleT0 = null;
            } else {
                if (!str3.contains("gclid") && !str3.contains("utm_campaign") && !str3.contains("utm_source") && !str3.contains("utm_medium") && (!zB || (!str3.contains("utm_id") && !str3.contains("dclid")))) {
                    if (zB2 && str3.contains("srsltid")) {
                        zB2 = true;
                    }
                    t4VarN.a.b().q().a("Activity created with data 'referrer' without required params");
                    bundleT0 = null;
                }
                bundleT0 = t4VarN.t0(Uri.parse("https://google.com/search?".concat(str3)), zB, zB2);
                if (bundleT0 != null) {
                    bundleT0.putString("_cis", "referrer");
                }
            }
            if (z) {
                t4 t4VarN2 = t2.a.a.N();
                C1041y5.b();
                str = "Activity created with data 'referrer' without required params";
                boolean zB3 = t2.a.a.z().B(null, c1361i1);
                C1041y5.b();
                Bundle bundleT1 = t4VarN2.t0(uri, zB3, t2.a.a.z().B(null, c1361i2));
                if (bundleT1 != null) {
                    bundleT1.putString("_cis", "intent");
                    if (!bundleT1.containsKey("gclid") && bundleT0 != null && bundleT0.containsKey("gclid")) {
                        bundleT1.putString("_cer", String.format("gclid=%s", bundleT0.getString("gclid")));
                    }
                    t2.a.u(str2, "_cmp", bundleT1);
                    t2.a.n.a(str2, bundleT1);
                }
            } else {
                str = "Activity created with data 'referrer' without required params";
            }
            if (TextUtils.isEmpty(str3)) {
                return;
            }
            t2.a.a.b().q().b("Activity created with referrer", str3);
            if (t2.a.a.z().B(null, C1366j1.a0)) {
                if (bundleT0 != null) {
                    t2.a.u(str2, "_cmp", bundleT0);
                    t2.a.n.a(str2, bundleT0);
                } else {
                    t2.a.a.b().q().b("Referrer does not contain valid parameters", str3);
                }
                t2.a.K("auto", "_ldl", null, true);
                return;
            }
            if (!str3.contains("gclid") || (!str3.contains("utm_campaign") && !str3.contains("utm_source") && !str3.contains("utm_medium") && !str3.contains("utm_term") && !str3.contains("utm_content"))) {
                t2.a.a.b().q().a(str);
            } else {
                if (TextUtils.isEmpty(str3)) {
                    return;
                }
                t2.a.K("auto", "_ldl", str3, true);
            }
        } catch (RuntimeException e) {
            t2.a.a.b().r().b("Throwable caught in handleReferrerForOnActivityCreated", e);
        }
    }
}
