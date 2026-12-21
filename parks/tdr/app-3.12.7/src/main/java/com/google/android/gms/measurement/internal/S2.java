package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C2830y5;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class S2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ boolean f29728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Uri f29729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f29730c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ String f29731d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ T2 f29732e;

    S2(T2 t10, boolean z10, Uri uri, String str, String str2) {
        this.f29732e = t10;
        this.f29728a = z10;
        this.f29729b = uri;
        this.f29730c = str;
        this.f29731d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundleT0;
        String str;
        T2 t10 = this.f29732e;
        boolean z10 = this.f29728a;
        Uri uri = this.f29729b;
        String str2 = this.f29730c;
        String str3 = this.f29731d;
        t10.f29741a.h();
        try {
            t4 t4VarN = t10.f29741a.f30193a.N();
            C2830y5.b();
            C3143h c3143hZ = t10.f29741a.f30193a.z();
            C3150i1 c3150i1 = C3155j1.f30056o0;
            boolean zB = c3143hZ.B(null, c3150i1);
            C2830y5.b();
            C3143h c3143hZ2 = t10.f29741a.f30193a.z();
            C3150i1 c3150i2 = C3155j1.f30058p0;
            boolean zB2 = c3143hZ2.B(null, c3150i2);
            if (TextUtils.isEmpty(str3)) {
                bundleT0 = null;
            } else {
                if (!str3.contains("gclid") && !str3.contains("utm_campaign") && !str3.contains("utm_source") && !str3.contains("utm_medium") && (!zB || (!str3.contains("utm_id") && !str3.contains("dclid")))) {
                    if (zB2 && str3.contains("srsltid")) {
                        zB2 = true;
                    }
                    t4VarN.f30193a.b().q().a("Activity created with data 'referrer' without required params");
                    bundleT0 = null;
                }
                bundleT0 = t4VarN.t0(Uri.parse("https://google.com/search?".concat(str3)), zB, zB2);
                if (bundleT0 != null) {
                    bundleT0.putString("_cis", "referrer");
                }
            }
            if (z10) {
                t4 t4VarN2 = t10.f29741a.f30193a.N();
                C2830y5.b();
                str = "Activity created with data 'referrer' without required params";
                boolean zB3 = t10.f29741a.f30193a.z().B(null, c3150i1);
                C2830y5.b();
                Bundle bundleT1 = t4VarN2.t0(uri, zB3, t10.f29741a.f30193a.z().B(null, c3150i2));
                if (bundleT1 != null) {
                    bundleT1.putString("_cis", "intent");
                    if (!bundleT1.containsKey("gclid") && bundleT0 != null && bundleT0.containsKey("gclid")) {
                        bundleT1.putString("_cer", String.format("gclid=%s", bundleT0.getString("gclid")));
                    }
                    t10.f29741a.u(str2, "_cmp", bundleT1);
                    t10.f29741a.f29766n.a(str2, bundleT1);
                }
            } else {
                str = "Activity created with data 'referrer' without required params";
            }
            if (TextUtils.isEmpty(str3)) {
                return;
            }
            t10.f29741a.f30193a.b().q().b("Activity created with referrer", str3);
            if (t10.f29741a.f30193a.z().B(null, C3155j1.f30028a0)) {
                if (bundleT0 != null) {
                    t10.f29741a.u(str2, "_cmp", bundleT0);
                    t10.f29741a.f29766n.a(str2, bundleT0);
                } else {
                    t10.f29741a.f30193a.b().q().b("Referrer does not contain valid parameters", str3);
                }
                t10.f29741a.K("auto", "_ldl", null, true);
                return;
            }
            if (!str3.contains("gclid") || (!str3.contains("utm_campaign") && !str3.contains("utm_source") && !str3.contains("utm_medium") && !str3.contains("utm_term") && !str3.contains("utm_content"))) {
                t10.f29741a.f30193a.b().q().a(str);
            } else {
                if (TextUtils.isEmpty(str3)) {
                    return;
                }
                t10.f29741a.K("auto", "_ldl", str3, true);
            }
        } catch (RuntimeException e10) {
            t10.f29741a.f30193a.b().r().b("Throwable caught in handleReferrerForOnActivityCreated", e10);
        }
    }
}
