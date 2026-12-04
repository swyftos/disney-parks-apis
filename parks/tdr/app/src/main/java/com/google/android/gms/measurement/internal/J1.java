package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class J1 {
    final W1 a;

    J1(m4 m4Var) {
        this.a = m4Var.c0();
    }

    @VisibleForTesting
    final boolean a() {
        try {
            D4.b bVarA = D4.c.a(this.a.f());
            if (bVarA != null) {
                return bVarA.e("com.android.vending", 128).versionCode >= 80837300;
            }
            this.a.b().v().a("Failed to get PackageManager for Install Referrer Play Store compatibility check");
            return false;
        } catch (Exception e) {
            this.a.b().v().b("Failed to retrieve Play Store version for Install Referrer", e);
            return false;
        }
    }
}
