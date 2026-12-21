package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.C2663c1;
import com.google.android.gms.internal.measurement.C2667c5;
import com.google.android.gms.internal.measurement.C2671d1;
import com.google.android.gms.internal.measurement.C2687f1;
import com.google.android.gms.internal.measurement.C2695g1;
import com.google.android.gms.internal.measurement.C2708h6;
import com.google.android.gms.internal.measurement.C2727k1;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class Q1 extends AbstractC3113b4 implements InterfaceC3138g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f29696d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @VisibleForTesting
    final Map f29697e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @VisibleForTesting
    final Map f29698f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @VisibleForTesting
    final Map f29699g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map f29700h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map f29701i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @VisibleForTesting
    final S.j f29702j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final D6 f29703k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Map f29704l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Map f29705m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Map f29706n;

    Q1(m4 m4Var) {
        super(m4Var);
        this.f29696d = new S.a();
        this.f29697e = new S.a();
        this.f29698f = new S.a();
        this.f29699g = new S.a();
        this.f29700h = new S.a();
        this.f29704l = new S.a();
        this.f29705m = new S.a();
        this.f29706n = new S.a();
        this.f29701i = new S.a();
        this.f29702j = new N1(this, 20);
        this.f29703k = new O1(this);
    }

    private final C2695g1 m(String str, byte[] bArr) {
        if (bArr == null) {
            return C2695g1.C();
        }
        try {
            C2695g1 c2695g1 = (C2695g1) ((C2687f1) o4.C(C2695g1.A(), bArr)).s();
            this.f30193a.b().v().c("Parsed config. version, gmp_app_id", c2695g1.O() ? Long.valueOf(c2695g1.y()) : null, c2695g1.N() ? c2695g1.D() : null);
            return c2695g1;
        } catch (zzko e10) {
            this.f30193a.b().w().c("Unable to merge remote config. appId", C3199s1.z(str), e10);
            return C2695g1.C();
        } catch (RuntimeException e11) {
            this.f30193a.b().w().c("Unable to merge remote config. appId", C3199s1.z(str), e11);
            return C2695g1.C();
        }
    }

    private final void n(String str, C2687f1 c2687f1) {
        HashSet hashSet = new HashSet();
        S.a aVar = new S.a();
        S.a aVar2 = new S.a();
        S.a aVar3 = new S.a();
        if (c2687f1 != null) {
            C2708h6.b();
            if (this.f30193a.z().B(null, C3155j1.f30068u0)) {
                Iterator it = c2687f1.B().iterator();
                while (it.hasNext()) {
                    hashSet.add(((C2663c1) it.next()).x());
                }
            }
            for (int i10 = 0; i10 < c2687f1.v(); i10++) {
                C2671d1 c2671d1 = (C2671d1) c2687f1.w(i10).t();
                if (c2671d1.x().isEmpty()) {
                    this.f30193a.b().w().a("EventConfig contained null event name");
                } else {
                    String strX = c2671d1.x();
                    String strB = S4.o.b(c2671d1.x());
                    if (!TextUtils.isEmpty(strB)) {
                        c2671d1.w(strB);
                        c2687f1.y(i10, c2671d1);
                    }
                    if (c2671d1.A() && c2671d1.y()) {
                        aVar.put(strX, Boolean.TRUE);
                    }
                    if (c2671d1.B() && c2671d1.z()) {
                        aVar2.put(c2671d1.x(), Boolean.TRUE);
                    }
                    if (c2671d1.C()) {
                        if (c2671d1.v() < 2 || c2671d1.v() > 65535) {
                            this.f30193a.b().w().c("Invalid sampling rate. Event name, sample rate", c2671d1.x(), Integer.valueOf(c2671d1.v()));
                        } else {
                            aVar3.put(c2671d1.x(), Integer.valueOf(c2671d1.v()));
                        }
                    }
                }
            }
        }
        this.f29697e.put(str, hashSet);
        this.f29698f.put(str, aVar);
        this.f29699g.put(str, aVar2);
        this.f29701i.put(str, aVar3);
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
        C3148i c3148i;
        i();
        h();
        C2608m.f(str);
        if (this.f29700h.get(str) == null) {
            C3163l c3163lW = this.f29868b.W();
            C2608m.f(str);
            c3163lW.h();
            c3163lW.i();
            Cursor cursor2 = null;
            try {
                try {
                    cursorQuery = c3163lW.P().query("apps", new String[]{"remote_config", "config_last_modified_time", "e_tag"}, "app_id=?", new String[]{str}, null, null, null);
                    try {
                        if (cursorQuery.moveToFirst()) {
                            byte[] blob = cursorQuery.getBlob(0);
                            String string = cursorQuery.getString(1);
                            String string2 = c3163lW.f30193a.z().B(null, C3155j1.f30002F0) ? cursorQuery.getString(2) : null;
                            if (cursorQuery.moveToNext()) {
                                c3163lW.f30193a.b().r().b("Got multiple records for app config, expected one. appId", C3199s1.z(str));
                            }
                            if (blob != null) {
                                c3148i = new C3148i(blob, string, string2);
                                cursorQuery.close();
                            }
                            if (c3148i != null) {
                                C2687f1 c2687f1 = (C2687f1) m(str, c3148i.f29964a).t();
                                n(str, c2687f1);
                                this.f29696d.put(str, q((C2695g1) c2687f1.s()));
                                this.f29700h.put(str, (C2695g1) c2687f1.s());
                                p(str, (C2695g1) c2687f1.s());
                                this.f29704l.put(str, c2687f1.z());
                                this.f29705m.put(str, c3148i.f29965b);
                                this.f29706n.put(str, c3148i.f29966c);
                                return;
                            }
                            this.f29696d.put(str, null);
                            this.f29698f.put(str, null);
                            this.f29697e.put(str, null);
                            this.f29699g.put(str, null);
                            this.f29700h.put(str, null);
                            this.f29704l.put(str, null);
                            this.f29705m.put(str, null);
                            this.f29706n.put(str, null);
                            this.f29701i.put(str, null);
                        }
                    } catch (SQLiteException e10) {
                        e = e10;
                        c3163lW.f30193a.b().r().c("Error querying remote config. appId", C3199s1.z(str), e);
                        if (cursorQuery != null) {
                        }
                        c3148i = null;
                        if (c3148i != null) {
                            C2687f1 c2687f2 = (C2687f1) m(str, c3148i.f29964a).t();
                            n(str, c2687f2);
                            this.f29696d.put(str, q((C2695g1) c2687f2.s()));
                            this.f29700h.put(str, (C2695g1) c2687f2.s());
                            p(str, (C2695g1) c2687f2.s());
                            this.f29704l.put(str, c2687f2.z());
                            this.f29705m.put(str, c3148i.f29965b);
                            this.f29706n.put(str, c3148i.f29966c);
                            return;
                        }
                        this.f29696d.put(str, null);
                        this.f29698f.put(str, null);
                        this.f29697e.put(str, null);
                        this.f29699g.put(str, null);
                        this.f29700h.put(str, null);
                        this.f29704l.put(str, null);
                        this.f29705m.put(str, null);
                        this.f29706n.put(str, null);
                        this.f29701i.put(str, null);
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
            } catch (SQLiteException e11) {
                e = e11;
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
            c3148i = null;
            if (c3148i != null) {
                C2687f1 c2687f3 = (C2687f1) m(str, c3148i.f29964a).t();
                n(str, c2687f3);
                this.f29696d.put(str, q((C2695g1) c2687f3.s()));
                this.f29700h.put(str, (C2695g1) c2687f3.s());
                p(str, (C2695g1) c2687f3.s());
                this.f29704l.put(str, c2687f3.z());
                this.f29705m.put(str, c3148i.f29965b);
                this.f29706n.put(str, c3148i.f29966c);
                return;
            }
            this.f29696d.put(str, null);
            this.f29698f.put(str, null);
            this.f29697e.put(str, null);
            this.f29699g.put(str, null);
            this.f29700h.put(str, null);
            this.f29704l.put(str, null);
            this.f29705m.put(str, null);
            this.f29706n.put(str, null);
            this.f29701i.put(str, null);
        }
    }

    private final void p(final String str, C2695g1 c2695g1) {
        if (c2695g1.w() == 0) {
            this.f29702j.f(str);
            return;
        }
        this.f30193a.b().v().b("EES programs found", Integer.valueOf(c2695g1.w()));
        com.google.android.gms.internal.measurement.V1 v10 = (com.google.android.gms.internal.measurement.V1) c2695g1.H().get(0);
        try {
            com.google.android.gms.internal.measurement.X x10 = new com.google.android.gms.internal.measurement.X();
            x10.d("internal.remoteConfig", new Callable() { // from class: com.google.android.gms.measurement.internal.L1
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return new C2667c5("internal.remoteConfig", new P1(this.f29653a, str));
                }
            });
            x10.d("internal.appMetadata", new Callable() { // from class: S4.j
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    final Q1 q10 = this.f11113a;
                    final String str2 = str;
                    return new G6("internal.appMetadata", new Callable() { // from class: com.google.android.gms.measurement.internal.K1
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            Q1 q11 = q10;
                            String str3 = str2;
                            C3195r2 c3195r2R = q11.f29868b.W().R(str3);
                            HashMap map = new HashMap();
                            map.put("platform", "android");
                            map.put("package_name", str3);
                            q11.f30193a.z().q();
                            map.put("gmp_version", 68000L);
                            if (c3195r2R != null) {
                                String strG0 = c3195r2R.g0();
                                if (strG0 != null) {
                                    map.put("app_version", strG0);
                                }
                                map.put("app_version_int", Long.valueOf(c3195r2R.L()));
                                map.put("dynamite_version", Long.valueOf(c3195r2R.U()));
                            }
                            return map;
                        }
                    });
                }
            });
            x10.d("internal.logger", new Callable() { // from class: com.google.android.gms.measurement.internal.M1
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return new F6(this.f29663a.f29703k);
                }
            });
            x10.c(v10);
            this.f29702j.e(str, x10);
            this.f30193a.b().v().c("EES program loaded for appId, activities", str, Integer.valueOf(v10.w().w()));
            Iterator it = v10.w().z().iterator();
            while (it.hasNext()) {
                this.f30193a.b().v().b("EES program activity", ((com.google.android.gms.internal.measurement.T1) it.next()).x());
            }
        } catch (zzd unused) {
            this.f30193a.b().r().b("Failed to load EES program. appId", str);
        }
    }

    private static final Map q(C2695g1 c2695g1) {
        S.a aVar = new S.a();
        if (c2695g1 != null) {
            for (C2727k1 c2727k1 : c2695g1.I()) {
                aVar.put(c2727k1.x(), c2727k1.y());
            }
        }
        return aVar;
    }

    static /* bridge */ /* synthetic */ com.google.android.gms.internal.measurement.X s(Q1 q10, String str) throws Throwable {
        q10.i();
        C2608m.f(str);
        if (!q10.C(str)) {
            return null;
        }
        if (!q10.f29700h.containsKey(str) || q10.f29700h.get(str) == null) {
            q10.o(str);
        } else {
            q10.p(str, (C2695g1) q10.f29700h.get(str));
        }
        return (com.google.android.gms.internal.measurement.X) q10.f29702j.i().get(str);
    }

    final void A(String str) {
        h();
        this.f29700h.remove(str);
    }

    final boolean B(String str) {
        h();
        C2695g1 c2695g1T = t(str);
        if (c2695g1T == null) {
            return false;
        }
        return c2695g1T.M();
    }

    public final boolean C(String str) {
        C2695g1 c2695g1;
        return (TextUtils.isEmpty(str) || (c2695g1 = (C2695g1) this.f29700h.get(str)) == null || c2695g1.w() == 0) ? false : true;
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
        Map map = (Map) this.f29699g.get(str);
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
        Map map = (Map) this.f29698f.get(str);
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
        C2608m.f(str);
        C2687f1 c2687f1 = (C2687f1) m(str, bArr).t();
        if (c2687f1 == null) {
            return false;
        }
        n(str, c2687f1);
        p(str, (C2695g1) c2687f1.s());
        this.f29700h.put(str, (C2695g1) c2687f1.s());
        this.f29704l.put(str, c2687f1.z());
        this.f29705m.put(str, str2);
        this.f29706n.put(str, str3);
        this.f29696d.put(str, q((C2695g1) c2687f1.s()));
        this.f29868b.W().n(str, new ArrayList(c2687f1.A()));
        try {
            c2687f1.x();
            bArr = ((C2695g1) c2687f1.s()).i();
        } catch (RuntimeException e10) {
            this.f30193a.b().w().c("Unable to serialize reduced-size config. Storing full config instead. appId", C3199s1.z(str), e10);
        }
        C3163l c3163lW = this.f29868b.W();
        C2608m.f(str);
        c3163lW.h();
        c3163lW.i();
        ContentValues contentValues = new ContentValues();
        contentValues.put("remote_config", bArr);
        contentValues.put("config_last_modified_time", str2);
        if (c3163lW.f30193a.z().B(null, C3155j1.f30002F0)) {
            contentValues.put("e_tag", str3);
        }
        try {
            if (c3163lW.P().update("apps", contentValues, "app_id = ?", new String[]{str}) == 0) {
                c3163lW.f30193a.b().r().b("Failed to update remote config (got 0). appId", C3199s1.z(str));
            }
        } catch (SQLiteException e11) {
            c3163lW.f30193a.b().r().c("Error storing remote config. appId", C3199s1.z(str), e11);
        }
        this.f29700h.put(str, (C2695g1) c2687f1.s());
        return true;
    }

    final boolean I(String str) throws Throwable {
        h();
        o(str);
        return this.f29697e.get(str) != null && ((Set) this.f29697e.get(str)).contains("app_instance_id");
    }

    final boolean J(String str) throws Throwable {
        h();
        o(str);
        if (this.f29697e.get(str) != null) {
            return ((Set) this.f29697e.get(str)).contains("device_model") || ((Set) this.f29697e.get(str)).contains("device_info");
        }
        return false;
    }

    final boolean K(String str) throws Throwable {
        h();
        o(str);
        return this.f29697e.get(str) != null && ((Set) this.f29697e.get(str)).contains("enhanced_user_id");
    }

    final boolean L(String str) throws Throwable {
        h();
        o(str);
        return this.f29697e.get(str) != null && ((Set) this.f29697e.get(str)).contains("google_signals");
    }

    final boolean M(String str) throws Throwable {
        h();
        o(str);
        if (this.f29697e.get(str) != null) {
            return ((Set) this.f29697e.get(str)).contains("os_version") || ((Set) this.f29697e.get(str)).contains("device_info");
        }
        return false;
    }

    final boolean N(String str) throws Throwable {
        h();
        o(str);
        return this.f29697e.get(str) != null && ((Set) this.f29697e.get(str)).contains("user_id");
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC3138g
    public final String e(String str, String str2) throws Throwable {
        h();
        o(str);
        Map map = (Map) this.f29696d.get(str);
        if (map != null) {
            return (String) map.get(str2);
        }
        return null;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3113b4
    protected final boolean l() {
        return false;
    }

    final int r(String str, String str2) throws Throwable {
        Integer num;
        h();
        o(str);
        Map map = (Map) this.f29701i.get(str);
        if (map == null || (num = (Integer) map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    protected final C2695g1 t(String str) {
        i();
        h();
        C2608m.f(str);
        o(str);
        return (C2695g1) this.f29700h.get(str);
    }

    protected final String u(String str) {
        h();
        return (String) this.f29706n.get(str);
    }

    protected final String v(String str) {
        h();
        return (String) this.f29705m.get(str);
    }

    final String w(String str) throws Throwable {
        h();
        o(str);
        return (String) this.f29704l.get(str);
    }

    final Set y(String str) {
        h();
        o(str);
        return (Set) this.f29697e.get(str);
    }

    protected final void z(String str) {
        h();
        this.f29705m.put(str, null);
    }
}
