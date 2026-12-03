package com.google.android.gms.measurement.internal;

import T4.C0755b;
import T4.EnumC0754a;
import android.util.Pair;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class J3 extends AbstractC1324b4 {
    private final Map d;
    public final D1 e;
    public final D1 f;
    public final D1 g;
    public final D1 h;
    public final D1 i;

    J3(m4 m4Var) {
        super(m4Var);
        this.d = new HashMap();
        G1 g1F = this.a.F();
        g1F.getClass();
        this.e = new D1(g1F, "last_delete_stale", 0L);
        G1 g1F2 = this.a.F();
        g1F2.getClass();
        this.f = new D1(g1F2, "backoff", 0L);
        G1 g1F3 = this.a.F();
        g1F3.getClass();
        this.g = new D1(g1F3, "last_upload", 0L);
        G1 g1F4 = this.a.F();
        g1F4.getClass();
        this.h = new D1(g1F4, "last_upload_attempt", 0L);
        G1 g1F5 = this.a.F();
        g1F5.getClass();
        this.i = new D1(g1F5, "midnight_offset", 0L);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1324b4
    protected final boolean l() {
        return false;
    }

    @Deprecated
    final Pair m(String str) {
        H3 h3;
        h();
        long jC = this.a.c().c();
        H3 h4 = (H3) this.d.get(str);
        if (h4 != null && jC < h4.c) {
            return new Pair(h4.a, Boolean.valueOf(h4.b));
        }
        p058u4.a.b(true);
        long jR = jC + this.a.z().r(str, C1366j1.c);
        try {
            p058u4.a.C0104a c0104aA = p058u4.a.a(this.a.f());
            if (c0104aA == null) {
                return new Pair("", Boolean.FALSE);
            }
            String strA = c0104aA.a();
            h3 = strA != null ? new H3(strA, c0104aA.b(), jR) : new H3("", c0104aA.b(), jR);
            this.d.put(str, h3);
            p058u4.a.b(false);
            return new Pair(h3.a, Boolean.valueOf(h3.b));
        } catch (Exception e) {
            this.a.b().q().b("Unable to get advertising id", e);
            h3 = new H3("", false, jR);
        }
    }

    final Pair n(String str, C0755b c0755b) {
        return c0755b.i(EnumC0754a.AD_STORAGE) ? m(str) : new Pair("", Boolean.FALSE);
    }

    @Deprecated
    final String o(String str, boolean z) {
        h();
        String str2 = (!this.a.z().B(null, C1366j1.l0) || z) ? (String) m(str).first : "00000000-0000-0000-0000-000000000000";
        MessageDigest messageDigestT = t4.t();
        if (messageDigestT == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, messageDigestT.digest(str2.getBytes())));
    }
}
