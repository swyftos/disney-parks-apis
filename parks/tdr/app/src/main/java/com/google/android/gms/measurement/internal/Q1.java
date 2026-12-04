package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.C0874c1;
import com.google.android.gms.internal.measurement.C0878c5;
import com.google.android.gms.internal.measurement.C0882d1;
import com.google.android.gms.internal.measurement.C0898f1;
import com.google.android.gms.internal.measurement.C0906g1;
import com.google.android.gms.internal.measurement.C0919h6;
import com.google.android.gms.internal.measurement.C0938k1;
import com.google.android.gms.internal.measurement.D6;
import com.google.android.gms.internal.measurement.F6;
import com.google.android.gms.internal.measurement.G6;
import com.google.android.gms.internal.measurement.zzd;
import com.google.android.gms.internal.measurement.zzko;
import com.google.android.gms.measurement.internal.Q1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class Q1 extends AbstractC1324b4 implements InterfaceC1349g {
    private final Map d;

    @VisibleForTesting
    final Map e;

    @VisibleForTesting
    final Map f;

    @VisibleForTesting
    final Map g;
    private final Map h;
    private final Map i;

    @VisibleForTesting
    final S.j j;
    final D6 k;
    private final Map l;
    private final Map m;
    private final Map n;

    Q1(m4 m4Var) {
        super(m4Var);
        this.d = new S.a();
        this.e = new S.a();
        this.f = new S.a();
        this.g = new S.a();
        this.h = new S.a();
        this.l = new S.a();
        this.m = new S.a();
        this.n = new S.a();
        this.i = new S.a();
        this.j = new N1(this, 20);
        this.k = new O1(this);
    }

    private final C0906g1 m(String str, byte[] bArr) {
        if (bArr == null) {
            return C0906g1.C();
        }
        try {
            C0906g1 c0906g1 = (C0906g1) ((C0898f1) o4.C(C0906g1.A(), bArr)).s();
            this.a.b().v().c("Parsed config. version, gmp_app_id", c0906g1.N() ? Long.valueOf(c0906g1.y()) : null, c0906g1.M() ? c0906g1.D() : null);
            return c0906g1;
        } catch (zzko e) {
            this.a.b().w().c("Unable to merge remote config. appId", C1410s1.z(str), e);
            return C0906g1.C();
        } catch (RuntimeException e2) {
            this.a.b().w().c("Unable to merge remote config. appId", C1410s1.z(str), e2);
            return C0906g1.C();
        }
    }

    private final void n(String str, C0898f1 c0898f1) {
        HashSet hashSet = new HashSet();
        S.a aVar = new S.a();
        S.a aVar2 = new S.a();
        S.a aVar3 = new S.a();
        if (c0898f1 != null) {
            C0919h6.b();
            if (this.a.z().B(null, C1366j1.u0)) {
                Iterator it = c0898f1.B().iterator();
                while (it.hasNext()) {
                    hashSet.add(((C0874c1) it.next()).x());
                }
            }
            for (int i = 0; i < c0898f1.v(); i++) {
                C0882d1 c0882d1 = (C0882d1) c0898f1.w(i).t();
                if (c0882d1.x().isEmpty()) {
                    this.a.b().w().a("EventConfig contained null event name");
                } else {
                    String strX = c0882d1.x();
                    String strB = T4.o.b(c0882d1.x());
                    if (!TextUtils.isEmpty(strB)) {
                        c0882d1.w(strB);
                        c0898f1.y(i, c0882d1);
                    }
                    if (c0882d1.A() && c0882d1.y()) {
                        aVar.put(strX, Boolean.TRUE);
                    }
                    if (c0882d1.B() && c0882d1.z()) {
                        aVar2.put(c0882d1.x(), Boolean.TRUE);
                    }
                    if (c0882d1.C()) {
                        if (c0882d1.v() < 2 || c0882d1.v() > 65535) {
                            this.a.b().w().c("Invalid sampling rate. Event name, sample rate", c0882d1.x(), Integer.valueOf(c0882d1.v()));
                        } else {
                            aVar3.put(c0882d1.x(), Integer.valueOf(c0882d1.v()));
                        }
                    }
                }
            }
        }
        this.e.put(str, hashSet);
        this.f.put(str, aVar);
        this.g.put(str, aVar2);
        this.i.put(str, aVar3);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:40:0x012e  */
    /* JADX WARN: Code duplicated, block: B:47:? A[SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0093: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:148), block:B:26:0x0093 */
    private final void o(String str) throws Throwable {
        Throwable th;
        Cursor cursorQuery;
        Cursor cursor;
        C1359i c1359i;
        i();
        h();
        C0819m.f(str);
        if (this.h.get(str) == null) {
            C1374l c1374lW = this.b.W();
            C0819m.f(str);
            c1374lW.h();
            c1374lW.i();
            Cursor cursor2 = null;
            try {
                try {
                    cursorQuery = c1374lW.P().query("apps", new String[]{"remote_config", "config_last_modified_time", "e_tag"}, "app_id=?", new String[]{str}, null, null, null);
                    try {
                        if (cursorQuery.moveToFirst()) {
                            byte[] blob = cursorQuery.getBlob(0);
                            String string = cursorQuery.getString(1);
                            String string2 = c1374lW.a.z().B(null, C1366j1.F0) ? cursorQuery.getString(2) : null;
                            if (cursorQuery.moveToNext()) {
                                c1374lW.a.b().r().b("Got multiple records for app config, expected one. appId", C1410s1.z(str));
                            }
                            if (blob != null) {
                                c1359i = new C1359i(blob, string, string2);
                                cursorQuery.close();
                            }
                            if (c1359i != null) {
                                C0898f1 c0898f1 = (C0898f1) m(str, c1359i.a).t();
                                n(str, c0898f1);
                                this.d.put(str, q((C0906g1) c0898f1.s()));
                                this.h.put(str, (C0906g1) c0898f1.s());
                                p(str, (C0906g1) c0898f1.s());
                                this.l.put(str, c0898f1.z());
                                this.m.put(str, c1359i.b);
                                this.n.put(str, c1359i.c);
                                return;
                            }
                            this.d.put(str, null);
                            this.f.put(str, null);
                            this.e.put(str, null);
                            this.g.put(str, null);
                            this.h.put(str, null);
                            this.l.put(str, null);
                            this.m.put(str, null);
                            this.n.put(str, null);
                            this.i.put(str, null);
                        }
                    } catch (SQLiteException e) {
                        e = e;
                        c1374lW.a.b().r().c("Error querying remote config. appId", C1410s1.z(str), e);
                        if (cursorQuery != null) {
                        }
                        c1359i = null;
                        if (c1359i != null) {
                            C0898f1 c0898f2 = (C0898f1) m(str, c1359i.a).t();
                            n(str, c0898f2);
                            this.d.put(str, q((C0906g1) c0898f2.s()));
                            this.h.put(str, (C0906g1) c0898f2.s());
                            p(str, (C0906g1) c0898f2.s());
                            this.l.put(str, c0898f2.z());
                            this.m.put(str, c1359i.b);
                            this.n.put(str, c1359i.c);
                            return;
                        }
                        this.d.put(str, null);
                        this.f.put(str, null);
                        this.e.put(str, null);
                        this.g.put(str, null);
                        this.h.put(str, null);
                        this.l.put(str, null);
                        this.m.put(str, null);
                        this.n.put(str, null);
                        this.i.put(str, null);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor2 = cursor;
                    if (cursor2 != null) {
                        throw th;
                    }
                    cursor2.close();
                    throw th;
                }
            } catch (SQLiteException e2) {
                e = e2;
                cursorQuery = null;
            } catch (Throwable th3) {
                th = th3;
                if (cursor2 != null) {
                    throw th;
                }
                cursor2.close();
                throw th;
            }
            cursorQuery.close();
            c1359i = null;
            if (c1359i != null) {
                C0898f1 c0898f3 = (C0898f1) m(str, c1359i.a).t();
                n(str, c0898f3);
                this.d.put(str, q((C0906g1) c0898f3.s()));
                this.h.put(str, (C0906g1) c0898f3.s());
                p(str, (C0906g1) c0898f3.s());
                this.l.put(str, c0898f3.z());
                this.m.put(str, c1359i.b);
                this.n.put(str, c1359i.c);
                return;
            }
            this.d.put(str, null);
            this.f.put(str, null);
            this.e.put(str, null);
            this.g.put(str, null);
            this.h.put(str, null);
            this.l.put(str, null);
            this.m.put(str, null);
            this.n.put(str, null);
            this.i.put(str, null);
        }
    }

    private final void p(final String str, C0906g1 c0906g1) {
        if (c0906g1.w() == 0) {
            this.j.f(str);
            return;
        }
        this.a.b().v().b("EES programs found", Integer.valueOf(c0906g1.w()));
        com.google.android.gms.internal.measurement.V1 v1 = (com.google.android.gms.internal.measurement.V1) c0906g1.H().get(0);
        try {
            com.google.android.gms.internal.measurement.X x = new com.google.android.gms.internal.measurement.X();
            x.d("internal.remoteConfig", new Callable() { // from class: com.google.android.gms.measurement.internal.L1
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return new C0878c5("internal.remoteConfig", new P1(this.a, str));
                }
            });
            x.d("internal.appMetadata", new Callable() { // from class: T4.j
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    final Q1 q1 = this.a;
                    final String str2 = str;
                    return new G6("internal.appMetadata", new Callable() { // from class: com.google.android.gms.measurement.internal.K1
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            Q1 q2 = q1;
                            String str3 = str2;
                            C1406r2 c1406r2R = q2.b.W().R(str3);
                            HashMap map = new HashMap();
                            map.put("platform", "android");
                            map.put("package_name", str3);
                            q2.a.z().q();
                            map.put("gmp_version", 68000L);
                            if (c1406r2R != null) {
                                String strG0 = c1406r2R.g0();
                                if (strG0 != null) {
                                    map.put("app_version", strG0);
                                }
                                map.put("app_version_int", Long.valueOf(c1406r2R.L()));
                                map.put("dynamite_version", Long.valueOf(c1406r2R.U()));
                            }
                            return map;
                        }
                    });
                }
            });
            x.d("internal.logger", new Callable() { // from class: com.google.android.gms.measurement.internal.M1
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return new F6(this.a.k);
                }
            });
            x.c(v1);
            this.j.e(str, x);
            this.a.b().v().c("EES program loaded for appId, activities", str, Integer.valueOf(v1.w().w()));
            Iterator it = v1.w().z().iterator();
            while (it.hasNext()) {
                this.a.b().v().b("EES program activity", ((com.google.android.gms.internal.measurement.T1) it.next()).x());
            }
        } catch (zzd unused) {
            this.a.b().r().b("Failed to load EES program. appId", str);
        }
    }

    private static final Map q(C0906g1 c0906g1) {
        S.a aVar = new S.a();
        if (c0906g1 != null) {
            for (C0938k1 c0938k1 : c0906g1.I()) {
                aVar.put(c0938k1.x(), c0938k1.y());
            }
        }
        return aVar;
    }

    static /* bridge */ /* synthetic */ com.google.android.gms.internal.measurement.X s(Q1 q1, String str) throws Throwable {
        q1.i();
        C0819m.f(str);
        if (!q1.C(str)) {
            return null;
        }
        if (!q1.h.containsKey(str) || q1.h.get(str) == null) {
            q1.o(str);
        } else {
            q1.p(str, (C0906g1) q1.h.get(str));
        }
        return (com.google.android.gms.internal.measurement.X) q1.j.i().get(str);
    }

    final void A(String str) {
        h();
        this.h.remove(str);
    }

    final boolean B(String str) {
        h();
        C0906g1 c0906g1T = t(str);
        if (c0906g1T == null) {
            return false;
        }
        return c0906g1T.L();
    }

    public final boolean C(String str) {
        C0906g1 c0906g1;
        return (TextUtils.isEmpty(str) || (c0906g1 = (C0906g1) this.h.get(str)) == null || c0906g1.w() == 0) ? false : true;
    }

    final boolean D(String str) {
        return "1".equals(e(str, "measurement.upload.blacklist_internal"));
    }

    final boolean E(String str, String str2) throws Throwable {
        Boolean bool;
        h();
        o(str);
        if ("ecommerce_purchase".equals(str2) || "purchase".equals(str2) || "refund".equals(str2)) {
            return true;
        }
        Map map = (Map) this.g.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    final boolean F(String str, String str2) throws Throwable {
        Boolean bool;
        h();
        o(str);
        if (D(str) && t4.W(str2)) {
            return true;
        }
        if (G(str) && t4.X(str2)) {
            return true;
        }
        Map map = (Map) this.f.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    final boolean G(String str) {
        return "1".equals(e(str, "measurement.upload.blacklist_public"));
    }

    protected final boolean H(String str, byte[] bArr, String str2, String str3) throws Throwable {
        i();
        h();
        C0819m.f(str);
        C0898f1 c0898f1 = (C0898f1) m(str, bArr).t();
        if (c0898f1 == null) {
            return false;
        }
        n(str, c0898f1);
        p(str, (C0906g1) c0898f1.s());
        this.h.put(str, (C0906g1) c0898f1.s());
        this.l.put(str, c0898f1.z());
        this.m.put(str, str2);
        this.n.put(str, str3);
        this.d.put(str, q((C0906g1) c0898f1.s()));
        this.b.W().n(str, new ArrayList(c0898f1.A()));
        try {
            c0898f1.x();
            bArr = ((C0906g1) c0898f1.s()).i();
        } catch (RuntimeException e) {
            this.a.b().w().c("Unable to serialize reduced-size config. Storing full config instead. appId", C1410s1.z(str), e);
        }
        C1374l c1374lW = this.b.W();
        C0819m.f(str);
        c1374lW.h();
        c1374lW.i();
        ContentValues contentValues = new ContentValues();
        contentValues.put("remote_config", bArr);
        contentValues.put("config_last_modified_time", str2);
        if (c1374lW.a.z().B(null, C1366j1.F0)) {
            contentValues.put("e_tag", str3);
        }
        try {
            if (c1374lW.P().update("apps", contentValues, "app_id = ?", new String[]{str}) == 0) {
                c1374lW.a.b().r().b("Failed to update remote config (got 0). appId", C1410s1.z(str));
            }
        } catch (SQLiteException e2) {
            c1374lW.a.b().r().c("Error storing remote config. appId", C1410s1.z(str), e2);
        }
        this.h.put(str, (C0906g1) c0898f1.s());
        return true;
    }

    final boolean I(String str) throws Throwable {
        h();
        o(str);
        return this.e.get(str) != null && ((Set) this.e.get(str)).contains("app_instance_id");
    }

    final boolean J(String str) throws Throwable {
        h();
        o(str);
        if (this.e.get(str) != null) {
            return ((Set) this.e.get(str)).contains("device_model") || ((Set) this.e.get(str)).contains("device_info");
        }
        return false;
    }

    final boolean K(String str) throws Throwable {
        h();
        o(str);
        return this.e.get(str) != null && ((Set) this.e.get(str)).contains("enhanced_user_id");
    }

    final boolean L(String str) throws Throwable {
        h();
        o(str);
        return this.e.get(str) != null && ((Set) this.e.get(str)).contains("google_signals");
    }

    final boolean M(String str) throws Throwable {
        h();
        o(str);
        if (this.e.get(str) != null) {
            return ((Set) this.e.get(str)).contains("os_version") || ((Set) this.e.get(str)).contains("device_info");
        }
        return false;
    }

    final boolean N(String str) throws Throwable {
        h();
        o(str);
        return this.e.get(str) != null && ((Set) this.e.get(str)).contains("user_id");
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC1349g
    public final String e(String str, String str2) throws Throwable {
        h();
        o(str);
        Map map = (Map) this.d.get(str);
        if (map != null) {
            return (String) map.get(str2);
        }
        return null;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1324b4
    protected final boolean l() {
        return false;
    }

    final int r(String str, String str2) throws Throwable {
        Integer num;
        h();
        o(str);
        Map map = (Map) this.i.get(str);
        if (map == null || (num = (Integer) map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    protected final C0906g1 t(String str) {
        i();
        h();
        C0819m.f(str);
        o(str);
        return (C0906g1) this.h.get(str);
    }

    protected final String u(String str) {
        h();
        return (String) this.n.get(str);
    }

    protected final String v(String str) {
        h();
        return (String) this.m.get(str);
    }

    final String w(String str) throws Throwable {
        h();
        o(str);
        return (String) this.l.get(str);
    }

    final Set y(String str) {
        h();
        o(str);
        return (Set) this.e.get(str);
    }

    protected final void z(String str) {
        h();
        this.m.put(str, null);
    }
}
