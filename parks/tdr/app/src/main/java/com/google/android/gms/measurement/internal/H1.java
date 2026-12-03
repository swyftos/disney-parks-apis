package com.google.android.gms.measurement.internal;

import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.C1041y5;
import com.google.android.gms.internal.measurement.zzbr;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class H1 implements Runnable {
    final /* synthetic */ zzbr a;
    final /* synthetic */ ServiceConnection b;
    final /* synthetic */ I1 c;

    H1(I1 i1, zzbr zzbrVar, ServiceConnection serviceConnection) {
        this.c = i1;
        this.a = zzbrVar;
        this.b = serviceConnection;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0128  */
    /* JADX WARN: Code duplicated, block: B:38:0x013f  */
    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundleJ;
        I1 i1 = this.c;
        J1 j1 = i1.b;
        String str = i1.a;
        zzbr zzbrVar = this.a;
        ServiceConnection serviceConnection = this.b;
        j1.a.a().h();
        Bundle bundle = new Bundle();
        bundle.putString("package_name", str);
        try {
            bundleJ = zzbrVar.J(bundle);
            if (bundleJ == null) {
                j1.a.b().r().a("Install Referrer Service returned a null response");
                bundleJ = null;
            }
        } catch (Exception e) {
            j1.a.b().r().b("Exception occurred while retrieving the Install Referrer", e.getMessage());
        }
        j1.a.a().h();
        W1.t();
        if (bundleJ != null) {
            long j = bundleJ.getLong("install_begin_timestamp_seconds", 0L) * 1000;
            if (j == 0) {
                j1.a.b().w().a("Service response is missing Install Referrer install timestamp");
            } else {
                String string = bundleJ.getString("install_referrer");
                if (string == null || string.isEmpty()) {
                    j1.a.b().r().a("No referrer defined in Install Referrer response");
                } else {
                    j1.a.b().v().b("InstallReferrer API result", string);
                    t4 t4VarN = j1.a.N();
                    Uri uri = Uri.parse("?".concat(string));
                    C1041y5.b();
                    boolean zB = j1.a.z().B(null, C1366j1.n0);
                    C1041y5.b();
                    Bundle bundleT0 = t4VarN.t0(uri, zB, j1.a.z().B(null, C1366j1.q0));
                    if (bundleT0 == null) {
                        j1.a.b().r().a("No campaign params defined in Install Referrer result");
                    } else {
                        String string2 = bundleT0.getString("medium");
                        if (string2 == null || "(not set)".equalsIgnoreCase(string2) || "organic".equalsIgnoreCase(string2)) {
                            if (j == j1.a.F().f.a()) {
                                j1.a.b().v().a("Logging Install Referrer campaign from module while it may have already been logged.");
                            }
                            if (j1.a.o()) {
                                j1.a.F().f.b(j);
                                j1.a.b().v().b("Logging Install Referrer campaign from gmscore with ", "referrer API v2");
                                bundleT0.putString("_cis", "referrer API v2");
                                j1.a.I().t("auto", "_cmp", bundleT0, str);
                            }
                        } else {
                            long j2 = bundleJ.getLong("referrer_click_timestamp_seconds", 0L) * 1000;
                            if (j2 == 0) {
                                j1.a.b().r().a("Install Referrer is missing click timestamp for ad campaign");
                            } else {
                                bundleT0.putLong("click_timestamp", j2);
                                if (j == j1.a.F().f.a()) {
                                    j1.a.b().v().a("Logging Install Referrer campaign from module while it may have already been logged.");
                                }
                                if (j1.a.o()) {
                                    j1.a.F().f.b(j);
                                    j1.a.b().v().b("Logging Install Referrer campaign from gmscore with ", "referrer API v2");
                                    bundleT0.putString("_cis", "referrer API v2");
                                    j1.a.I().t("auto", "_cmp", bundleT0, str);
                                }
                            }
                        }
                    }
                }
            }
        }
        A4.a.b().c(j1.a.f(), serviceConnection);
    }
}
