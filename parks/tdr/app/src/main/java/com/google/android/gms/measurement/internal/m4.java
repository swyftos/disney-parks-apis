package com.google.android.gms.measurement.internal;

import T4.C0755b;
import T4.EnumC0754a;
import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.B5;
import com.google.android.gms.internal.measurement.C0906g1;
import com.google.android.gms.internal.measurement.C0919h6;
import com.google.android.gms.internal.measurement.C0943k6;
import com.google.android.gms.internal.measurement.C1002t1;
import com.google.android.gms.internal.measurement.C1009u1;
import com.google.android.gms.internal.measurement.C1030x1;
import com.google.android.gms.internal.measurement.C1037y1;
import com.google.android.gms.internal.measurement.n6;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.zip.GZIPInputStream;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class m4 implements InterfaceC1402q2 {
    private static volatile m4 F;
    private final Map A;
    private final Map B;
    private Z2 C;
    private String D;
    private final Q1 a;
    private final C1440y1 b;
    private C1374l c;
    private A1 d;
    private Z3 e;
    private C1319b f;
    private final o4 g;
    private Y2 h;
    private J3 i;
    private final C1330c4 j;
    private J1 k;
    private final W1 l;
    private boolean n;

    @VisibleForTesting
    long o;
    private List p;
    private int q;
    private int r;
    private boolean s;
    private boolean t;
    private boolean u;
    private FileLock v;
    private FileChannel w;
    private List x;
    private List y;
    private long z;
    private boolean m = false;
    private final s4 E = new j4(this);

    m4(n4 n4Var, W1 w1) {
        C0819m.l(n4Var);
        this.l = W1.H(n4Var.a, null, null);
        this.z = -1L;
        this.j = new C1330c4(this);
        o4 o4Var = new o4(this);
        o4Var.j();
        this.g = o4Var;
        C1440y1 c1440y1 = new C1440y1(this);
        c1440y1.j();
        this.b = c1440y1;
        Q1 q1 = new Q1(this);
        q1.j();
        this.a = q1;
        this.A = new HashMap();
        this.B = new HashMap();
        a().z(new RunnableC1336d4(this, n4Var));
    }

    @VisibleForTesting
    static final void G(C1002t1 c1002t1, int i, String str) {
        List listM = c1002t1.M();
        for (int i2 = 0; i2 < listM.size(); i2++) {
            if ("_err".equals(((C1037y1) listM.get(i2)).C())) {
                return;
            }
        }
        C1030x1 c1030x1A = C1037y1.A();
        c1030x1A.F("_err");
        c1030x1A.D(i);
        C1037y1 c1037y1 = (C1037y1) c1030x1A.s();
        C1030x1 c1030x1A2 = C1037y1.A();
        c1030x1A2.F("_ev");
        c1030x1A2.H(str);
        C1037y1 c1037y2 = (C1037y1) c1030x1A2.s();
        c1002t1.A(c1037y1);
        c1002t1.A(c1037y2);
    }

    @VisibleForTesting
    static final void H(C1002t1 c1002t1, String str) {
        List listM = c1002t1.M();
        for (int i = 0; i < listM.size(); i++) {
            if (str.equals(((C1037y1) listM.get(i)).C())) {
                c1002t1.C(i);
                return;
            }
        }
    }

    private final y4 I(String str) {
        C1374l c1374l = this.c;
        R(c1374l);
        C1406r2 c1406r2R = c1374l.R(str);
        if (c1406r2R == null || TextUtils.isEmpty(c1406r2R.g0())) {
            b().q().b("No app data available; dropping", str);
            return null;
        }
        Boolean boolJ = J(c1406r2R);
        if (boolJ != null && !boolJ.booleanValue()) {
            b().r().b("App version does not match; dropping. appId", C1410s1.z(str));
            return null;
        }
        String strI0 = c1406r2R.i0();
        String strG0 = c1406r2R.g0();
        long jL = c1406r2R.L();
        String strF0 = c1406r2R.f0();
        long jW = c1406r2R.W();
        long jT = c1406r2R.T();
        boolean zJ = c1406r2R.J();
        String strH0 = c1406r2R.h0();
        c1406r2R.A();
        return new y4(str, strI0, strG0, jL, strF0, jW, jT, (String) null, zJ, false, strH0, 0L, 0L, 0, c1406r2R.I(), false, c1406r2R.b0(), c1406r2R.a0(), c1406r2R.U(), c1406r2R.c(), (String) null, V(str).h(), "", (String) null);
    }

    private final Boolean J(C1406r2 c1406r2) {
        try {
            if (c1406r2.L() != -2147483648L) {
                if (c1406r2.L() == D4.c.a(this.l.f()).e(c1406r2.d0(), 0).versionCode) {
                    return Boolean.TRUE;
                }
            } else {
                String str = D4.c.a(this.l.f()).e(c1406r2.d0(), 0).versionName;
                String strG0 = c1406r2.g0();
                if (strG0 != null && strG0.equals(str)) {
                    return Boolean.TRUE;
                }
            }
            return Boolean.FALSE;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    private final void K() {
        a().h();
        if (this.s || this.t || this.u) {
            b().v().d("Not stopping services. fetch, network, upload", Boolean.valueOf(this.s), Boolean.valueOf(this.t), Boolean.valueOf(this.u));
            return;
        }
        b().v().a("Stopping uploading service(s)");
        List list = this.p;
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        ((List) C0819m.l(this.p)).clear();
    }

    @VisibleForTesting
    private final void L(com.google.android.gms.internal.measurement.E1 e1, long j, boolean z) {
        String str = true != z ? "_lte" : "_se";
        C1374l c1374l = this.c;
        R(c1374l);
        r4 r4VarX = c1374l.X(e1.s0(), str);
        r4 r4Var = (r4VarX == null || r4VarX.e == null) ? new r4(e1.s0(), "auto", str, c().a(), Long.valueOf(j)) : new r4(e1.s0(), "auto", str, c().a(), Long.valueOf(((Long) r4VarX.e).longValue() + j));
        com.google.android.gms.internal.measurement.N1 n1Z = com.google.android.gms.internal.measurement.O1.z();
        n1Z.A(str);
        n1Z.B(c().a());
        n1Z.z(((Long) r4Var.e).longValue());
        com.google.android.gms.internal.measurement.O1 o1 = (com.google.android.gms.internal.measurement.O1) n1Z.s();
        int iW = o4.w(e1, str);
        if (iW >= 0) {
            e1.p0(iW, o1);
        } else {
            e1.I0(o1);
        }
        if (j > 0) {
            C1374l c1374l2 = this.c;
            R(c1374l2);
            c1374l2.x(r4Var);
            b().v().c("Updated engagement user property. scope, value", true != z ? "lifetime" : "session-scoped", r4Var.e);
        }
    }

    private final void M() {
        long jMax;
        long jMax2;
        a().h();
        g();
        if (this.o > 0) {
            long jAbs = 3600000 - Math.abs(c().c() - this.o);
            if (jAbs > 0) {
                b().v().b("Upload has been suspended. Will update scheduling later in approximately ms", Long.valueOf(jAbs));
                Z().c();
                Z3 z3 = this.e;
                R(z3);
                z3.m();
                return;
            }
            this.o = 0L;
        }
        if (!this.l.r() || !O()) {
            b().v().a("Nothing to upload or uploading impossible");
            Z().c();
            Z3 z8 = this.e;
            R(z8);
            z8.m();
            return;
        }
        long jA = c().a();
        U();
        long jMax3 = Math.max(0L, ((Long) C1366j1.B.a(null)).longValue());
        C1374l c1374l = this.c;
        R(c1374l);
        boolean z = true;
        if (!c1374l.t()) {
            C1374l c1374l2 = this.c;
            R(c1374l2);
            if (!c1374l2.s()) {
                z = false;
            }
        }
        if (z) {
            String strU = U().u();
            if (TextUtils.isEmpty(strU) || ".none.".equals(strU)) {
                U();
                jMax = Math.max(0L, ((Long) C1366j1.v.a(null)).longValue());
            } else {
                U();
                jMax = Math.max(0L, ((Long) C1366j1.w.a(null)).longValue());
            }
        } else {
            U();
            jMax = Math.max(0L, ((Long) C1366j1.u.a(null)).longValue());
        }
        long jA2 = this.i.g.a();
        long jA3 = this.i.h.a();
        C1374l c1374l3 = this.c;
        R(c1374l3);
        long j = 0;
        long jM = c1374l3.M();
        C1374l c1374l4 = this.c;
        R(c1374l4);
        boolean z2 = z;
        long jMax4 = Math.max(jM, c1374l4.N());
        if (jMax4 == 0) {
            jMax2 = 0;
        } else {
            long jAbs2 = jA - Math.abs(jMax4 - jA);
            long jAbs3 = Math.abs(jA2 - jA);
            long jAbs4 = jA - Math.abs(jA3 - jA);
            long jMax5 = Math.max(jA - jAbs3, jAbs4);
            long jMin = jMax3 + jAbs2;
            if (z2 && jMax5 > 0) {
                jMin = Math.min(jAbs2, jMax5) + jMax;
            }
            o4 o4Var = this.g;
            R(o4Var);
            jMax2 = !o4Var.M(jMax5, jMax) ? jMax5 + jMax : jMin;
            if (jAbs4 != 0 && jAbs4 >= jAbs2) {
                int i = 0;
                while (true) {
                    U();
                    if (i >= Math.min(20, Math.max(0, ((Integer) C1366j1.D.a(null)).intValue()))) {
                        jMax2 = 0;
                        break;
                    }
                    U();
                    jMax2 += Math.max(j, ((Long) C1366j1.C.a(null)).longValue()) * (1 << i);
                    if (jMax2 > jAbs4) {
                        break;
                    }
                    i++;
                    j = 0;
                }
            }
            j = 0;
        }
        if (jMax2 == j) {
            b().v().a("Next upload time is 0");
            Z().c();
            Z3 z9 = this.e;
            R(z9);
            z9.m();
            return;
        }
        C1440y1 c1440y1 = this.b;
        R(c1440y1);
        if (!c1440y1.m()) {
            b().v().a("No network");
            Z().b();
            Z3 z10 = this.e;
            R(z10);
            z10.m();
            return;
        }
        long jA4 = this.i.f.a();
        U();
        long jMax6 = Math.max(0L, ((Long) C1366j1.s.a(null)).longValue());
        o4 o4Var2 = this.g;
        R(o4Var2);
        if (!o4Var2.M(jA4, jMax6)) {
            jMax2 = Math.max(jMax2, jA4 + jMax6);
        }
        Z().c();
        long jA5 = jMax2 - c().a();
        if (jA5 <= 0) {
            U();
            jA5 = Math.max(0L, ((Long) C1366j1.x.a(null)).longValue());
            this.i.g.b(c().a());
        }
        b().v().b("Upload scheduled in approximately ms", Long.valueOf(jA5));
        Z3 z11 = this.e;
        R(z11);
        z11.n(jA5);
    }

    /* JADX WARN: Code duplicated, block: B:114:0x038e A[Catch: all -> 0x00e6, TryCatch #2 {all -> 0x00e6, blocks: (B:3:0x000e, B:5:0x0025, B:8:0x002d, B:9:0x003f, B:12:0x0051, B:15:0x0078, B:17:0x00ae, B:20:0x00c0, B:22:0x00ca, B:183:0x054d, B:27:0x00f5, B:29:0x0103, B:32:0x0123, B:34:0x0129, B:36:0x013b, B:38:0x0149, B:40:0x0159, B:41:0x0166, B:42:0x016b, B:45:0x0184, B:119:0x03c4, B:120:0x03d0, B:123:0x03de, B:129:0x0401, B:126:0x03f0, B:152:0x0489, B:154:0x0495, B:157:0x04a8, B:159:0x04b9, B:161:0x04c5, B:182:0x0537, B:168:0x04e2, B:170:0x04ee, B:173:0x0501, B:175:0x0512, B:177:0x051e, B:133:0x040d, B:135:0x0419, B:137:0x0425, B:150:0x046b, B:142:0x0443, B:145:0x0455, B:147:0x045b, B:149:0x0465, B:70:0x01e4, B:73:0x01ee, B:75:0x01fc, B:80:0x024a, B:76:0x021a, B:78:0x022a, B:84:0x0253, B:87:0x0284, B:88:0x02ae, B:90:0x02e6, B:92:0x02ed, B:95:0x02f9, B:97:0x0334, B:98:0x034f, B:100:0x0355, B:102:0x0365, B:107:0x037d, B:103:0x036d, B:111:0x0386, B:114:0x038e, B:115:0x03a6, B:186:0x055f, B:188:0x056d, B:190:0x0578, B:202:0x05ad, B:192:0x0582, B:194:0x058d, B:196:0x0593, B:199:0x059f, B:201:0x05a7, B:203:0x05b0, B:204:0x05bc, B:207:0x05c4, B:209:0x05d6, B:210:0x05e2, B:212:0x05ea, B:216:0x060f, B:218:0x0634, B:220:0x0645, B:222:0x064b, B:224:0x0657, B:225:0x0686, B:227:0x068c, B:229:0x069a, B:230:0x069e, B:231:0x06a1, B:232:0x06a4, B:233:0x06b2, B:235:0x06b8, B:237:0x06c8, B:238:0x06cf, B:240:0x06db, B:241:0x06e2, B:242:0x06e5, B:244:0x0723, B:245:0x0736, B:247:0x073c, B:250:0x0757, B:252:0x0772, B:254:0x0789, B:256:0x078e, B:258:0x0792, B:260:0x0796, B:262:0x07a0, B:263:0x07aa, B:265:0x07ae, B:267:0x07b4, B:268:0x07c2, B:269:0x07cb, B:337:0x0a00, B:271:0x07d8, B:273:0x07ef, B:278:0x0809, B:280:0x082e, B:281:0x0836, B:283:0x083c, B:285:0x084e, B:291:0x0864, B:293:0x087a, B:295:0x089f, B:297:0x08ab, B:299:0x08c0, B:300:0x08fc, B:306:0x0918, B:308:0x0923, B:310:0x0927, B:312:0x092b, B:314:0x092f, B:315:0x093b, B:316:0x0940, B:318:0x0946, B:320:0x095e, B:321:0x0963, B:336:0x09fd, B:322:0x097a, B:324:0x097e, B:328:0x09a9, B:330:0x09d1, B:331:0x09d8, B:335:0x09ee, B:325:0x098f, B:276:0x07f5, B:338:0x0a0a, B:340:0x0a18, B:341:0x0a1e, B:342:0x0a26, B:344:0x0a2c, B:347:0x0a46, B:349:0x0a57, B:369:0x0ac7, B:371:0x0acd, B:373:0x0ae5, B:376:0x0aec, B:381:0x0b1b, B:383:0x0b5e, B:386:0x0b93, B:387:0x0b97, B:388:0x0ba2, B:390:0x0be5, B:391:0x0bf2, B:393:0x0c01, B:396:0x0c1a, B:398:0x0c33, B:385:0x0b70, B:377:0x0af4, B:379:0x0b00, B:380:0x0b04, B:399:0x0c4a, B:400:0x0c62, B:403:0x0c6a, B:404:0x0c6f, B:405:0x0c7f, B:407:0x0c99, B:408:0x0cb4, B:409:0x0cbd, B:413:0x0cdb, B:412:0x0cc8, B:350:0x0a6f, B:352:0x0a75, B:354:0x0a7d, B:356:0x0a84, B:362:0x0a92, B:364:0x0a99, B:366:0x0ab8, B:368:0x0abf, B:367:0x0abc, B:363:0x0a96, B:355:0x0a81, B:213:0x05ef, B:215:0x05f5, B:416:0x0cee), top: B:425:0x000e, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x03a6 A[Catch: all -> 0x00e6, TryCatch #2 {all -> 0x00e6, blocks: (B:3:0x000e, B:5:0x0025, B:8:0x002d, B:9:0x003f, B:12:0x0051, B:15:0x0078, B:17:0x00ae, B:20:0x00c0, B:22:0x00ca, B:183:0x054d, B:27:0x00f5, B:29:0x0103, B:32:0x0123, B:34:0x0129, B:36:0x013b, B:38:0x0149, B:40:0x0159, B:41:0x0166, B:42:0x016b, B:45:0x0184, B:119:0x03c4, B:120:0x03d0, B:123:0x03de, B:129:0x0401, B:126:0x03f0, B:152:0x0489, B:154:0x0495, B:157:0x04a8, B:159:0x04b9, B:161:0x04c5, B:182:0x0537, B:168:0x04e2, B:170:0x04ee, B:173:0x0501, B:175:0x0512, B:177:0x051e, B:133:0x040d, B:135:0x0419, B:137:0x0425, B:150:0x046b, B:142:0x0443, B:145:0x0455, B:147:0x045b, B:149:0x0465, B:70:0x01e4, B:73:0x01ee, B:75:0x01fc, B:80:0x024a, B:76:0x021a, B:78:0x022a, B:84:0x0253, B:87:0x0284, B:88:0x02ae, B:90:0x02e6, B:92:0x02ed, B:95:0x02f9, B:97:0x0334, B:98:0x034f, B:100:0x0355, B:102:0x0365, B:107:0x037d, B:103:0x036d, B:111:0x0386, B:114:0x038e, B:115:0x03a6, B:186:0x055f, B:188:0x056d, B:190:0x0578, B:202:0x05ad, B:192:0x0582, B:194:0x058d, B:196:0x0593, B:199:0x059f, B:201:0x05a7, B:203:0x05b0, B:204:0x05bc, B:207:0x05c4, B:209:0x05d6, B:210:0x05e2, B:212:0x05ea, B:216:0x060f, B:218:0x0634, B:220:0x0645, B:222:0x064b, B:224:0x0657, B:225:0x0686, B:227:0x068c, B:229:0x069a, B:230:0x069e, B:231:0x06a1, B:232:0x06a4, B:233:0x06b2, B:235:0x06b8, B:237:0x06c8, B:238:0x06cf, B:240:0x06db, B:241:0x06e2, B:242:0x06e5, B:244:0x0723, B:245:0x0736, B:247:0x073c, B:250:0x0757, B:252:0x0772, B:254:0x0789, B:256:0x078e, B:258:0x0792, B:260:0x0796, B:262:0x07a0, B:263:0x07aa, B:265:0x07ae, B:267:0x07b4, B:268:0x07c2, B:269:0x07cb, B:337:0x0a00, B:271:0x07d8, B:273:0x07ef, B:278:0x0809, B:280:0x082e, B:281:0x0836, B:283:0x083c, B:285:0x084e, B:291:0x0864, B:293:0x087a, B:295:0x089f, B:297:0x08ab, B:299:0x08c0, B:300:0x08fc, B:306:0x0918, B:308:0x0923, B:310:0x0927, B:312:0x092b, B:314:0x092f, B:315:0x093b, B:316:0x0940, B:318:0x0946, B:320:0x095e, B:321:0x0963, B:336:0x09fd, B:322:0x097a, B:324:0x097e, B:328:0x09a9, B:330:0x09d1, B:331:0x09d8, B:335:0x09ee, B:325:0x098f, B:276:0x07f5, B:338:0x0a0a, B:340:0x0a18, B:341:0x0a1e, B:342:0x0a26, B:344:0x0a2c, B:347:0x0a46, B:349:0x0a57, B:369:0x0ac7, B:371:0x0acd, B:373:0x0ae5, B:376:0x0aec, B:381:0x0b1b, B:383:0x0b5e, B:386:0x0b93, B:387:0x0b97, B:388:0x0ba2, B:390:0x0be5, B:391:0x0bf2, B:393:0x0c01, B:396:0x0c1a, B:398:0x0c33, B:385:0x0b70, B:377:0x0af4, B:379:0x0b00, B:380:0x0b04, B:399:0x0c4a, B:400:0x0c62, B:403:0x0c6a, B:404:0x0c6f, B:405:0x0c7f, B:407:0x0c99, B:408:0x0cb4, B:409:0x0cbd, B:413:0x0cdb, B:412:0x0cc8, B:350:0x0a6f, B:352:0x0a75, B:354:0x0a7d, B:356:0x0a84, B:362:0x0a92, B:364:0x0a99, B:366:0x0ab8, B:368:0x0abf, B:367:0x0abc, B:363:0x0a96, B:355:0x0a81, B:213:0x05ef, B:215:0x05f5, B:416:0x0cee), top: B:425:0x000e, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x03c4 A[Catch: all -> 0x00e6, TryCatch #2 {all -> 0x00e6, blocks: (B:3:0x000e, B:5:0x0025, B:8:0x002d, B:9:0x003f, B:12:0x0051, B:15:0x0078, B:17:0x00ae, B:20:0x00c0, B:22:0x00ca, B:183:0x054d, B:27:0x00f5, B:29:0x0103, B:32:0x0123, B:34:0x0129, B:36:0x013b, B:38:0x0149, B:40:0x0159, B:41:0x0166, B:42:0x016b, B:45:0x0184, B:119:0x03c4, B:120:0x03d0, B:123:0x03de, B:129:0x0401, B:126:0x03f0, B:152:0x0489, B:154:0x0495, B:157:0x04a8, B:159:0x04b9, B:161:0x04c5, B:182:0x0537, B:168:0x04e2, B:170:0x04ee, B:173:0x0501, B:175:0x0512, B:177:0x051e, B:133:0x040d, B:135:0x0419, B:137:0x0425, B:150:0x046b, B:142:0x0443, B:145:0x0455, B:147:0x045b, B:149:0x0465, B:70:0x01e4, B:73:0x01ee, B:75:0x01fc, B:80:0x024a, B:76:0x021a, B:78:0x022a, B:84:0x0253, B:87:0x0284, B:88:0x02ae, B:90:0x02e6, B:92:0x02ed, B:95:0x02f9, B:97:0x0334, B:98:0x034f, B:100:0x0355, B:102:0x0365, B:107:0x037d, B:103:0x036d, B:111:0x0386, B:114:0x038e, B:115:0x03a6, B:186:0x055f, B:188:0x056d, B:190:0x0578, B:202:0x05ad, B:192:0x0582, B:194:0x058d, B:196:0x0593, B:199:0x059f, B:201:0x05a7, B:203:0x05b0, B:204:0x05bc, B:207:0x05c4, B:209:0x05d6, B:210:0x05e2, B:212:0x05ea, B:216:0x060f, B:218:0x0634, B:220:0x0645, B:222:0x064b, B:224:0x0657, B:225:0x0686, B:227:0x068c, B:229:0x069a, B:230:0x069e, B:231:0x06a1, B:232:0x06a4, B:233:0x06b2, B:235:0x06b8, B:237:0x06c8, B:238:0x06cf, B:240:0x06db, B:241:0x06e2, B:242:0x06e5, B:244:0x0723, B:245:0x0736, B:247:0x073c, B:250:0x0757, B:252:0x0772, B:254:0x0789, B:256:0x078e, B:258:0x0792, B:260:0x0796, B:262:0x07a0, B:263:0x07aa, B:265:0x07ae, B:267:0x07b4, B:268:0x07c2, B:269:0x07cb, B:337:0x0a00, B:271:0x07d8, B:273:0x07ef, B:278:0x0809, B:280:0x082e, B:281:0x0836, B:283:0x083c, B:285:0x084e, B:291:0x0864, B:293:0x087a, B:295:0x089f, B:297:0x08ab, B:299:0x08c0, B:300:0x08fc, B:306:0x0918, B:308:0x0923, B:310:0x0927, B:312:0x092b, B:314:0x092f, B:315:0x093b, B:316:0x0940, B:318:0x0946, B:320:0x095e, B:321:0x0963, B:336:0x09fd, B:322:0x097a, B:324:0x097e, B:328:0x09a9, B:330:0x09d1, B:331:0x09d8, B:335:0x09ee, B:325:0x098f, B:276:0x07f5, B:338:0x0a0a, B:340:0x0a18, B:341:0x0a1e, B:342:0x0a26, B:344:0x0a2c, B:347:0x0a46, B:349:0x0a57, B:369:0x0ac7, B:371:0x0acd, B:373:0x0ae5, B:376:0x0aec, B:381:0x0b1b, B:383:0x0b5e, B:386:0x0b93, B:387:0x0b97, B:388:0x0ba2, B:390:0x0be5, B:391:0x0bf2, B:393:0x0c01, B:396:0x0c1a, B:398:0x0c33, B:385:0x0b70, B:377:0x0af4, B:379:0x0b00, B:380:0x0b04, B:399:0x0c4a, B:400:0x0c62, B:403:0x0c6a, B:404:0x0c6f, B:405:0x0c7f, B:407:0x0c99, B:408:0x0cb4, B:409:0x0cbd, B:413:0x0cdb, B:412:0x0cc8, B:350:0x0a6f, B:352:0x0a75, B:354:0x0a7d, B:356:0x0a84, B:362:0x0a92, B:364:0x0a99, B:366:0x0ab8, B:368:0x0abf, B:367:0x0abc, B:363:0x0a96, B:355:0x0a81, B:213:0x05ef, B:215:0x05f5, B:416:0x0cee), top: B:425:0x000e, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x03de A[Catch: all -> 0x00e6, TRY_ENTER, TryCatch #2 {all -> 0x00e6, blocks: (B:3:0x000e, B:5:0x0025, B:8:0x002d, B:9:0x003f, B:12:0x0051, B:15:0x0078, B:17:0x00ae, B:20:0x00c0, B:22:0x00ca, B:183:0x054d, B:27:0x00f5, B:29:0x0103, B:32:0x0123, B:34:0x0129, B:36:0x013b, B:38:0x0149, B:40:0x0159, B:41:0x0166, B:42:0x016b, B:45:0x0184, B:119:0x03c4, B:120:0x03d0, B:123:0x03de, B:129:0x0401, B:126:0x03f0, B:152:0x0489, B:154:0x0495, B:157:0x04a8, B:159:0x04b9, B:161:0x04c5, B:182:0x0537, B:168:0x04e2, B:170:0x04ee, B:173:0x0501, B:175:0x0512, B:177:0x051e, B:133:0x040d, B:135:0x0419, B:137:0x0425, B:150:0x046b, B:142:0x0443, B:145:0x0455, B:147:0x045b, B:149:0x0465, B:70:0x01e4, B:73:0x01ee, B:75:0x01fc, B:80:0x024a, B:76:0x021a, B:78:0x022a, B:84:0x0253, B:87:0x0284, B:88:0x02ae, B:90:0x02e6, B:92:0x02ed, B:95:0x02f9, B:97:0x0334, B:98:0x034f, B:100:0x0355, B:102:0x0365, B:107:0x037d, B:103:0x036d, B:111:0x0386, B:114:0x038e, B:115:0x03a6, B:186:0x055f, B:188:0x056d, B:190:0x0578, B:202:0x05ad, B:192:0x0582, B:194:0x058d, B:196:0x0593, B:199:0x059f, B:201:0x05a7, B:203:0x05b0, B:204:0x05bc, B:207:0x05c4, B:209:0x05d6, B:210:0x05e2, B:212:0x05ea, B:216:0x060f, B:218:0x0634, B:220:0x0645, B:222:0x064b, B:224:0x0657, B:225:0x0686, B:227:0x068c, B:229:0x069a, B:230:0x069e, B:231:0x06a1, B:232:0x06a4, B:233:0x06b2, B:235:0x06b8, B:237:0x06c8, B:238:0x06cf, B:240:0x06db, B:241:0x06e2, B:242:0x06e5, B:244:0x0723, B:245:0x0736, B:247:0x073c, B:250:0x0757, B:252:0x0772, B:254:0x0789, B:256:0x078e, B:258:0x0792, B:260:0x0796, B:262:0x07a0, B:263:0x07aa, B:265:0x07ae, B:267:0x07b4, B:268:0x07c2, B:269:0x07cb, B:337:0x0a00, B:271:0x07d8, B:273:0x07ef, B:278:0x0809, B:280:0x082e, B:281:0x0836, B:283:0x083c, B:285:0x084e, B:291:0x0864, B:293:0x087a, B:295:0x089f, B:297:0x08ab, B:299:0x08c0, B:300:0x08fc, B:306:0x0918, B:308:0x0923, B:310:0x0927, B:312:0x092b, B:314:0x092f, B:315:0x093b, B:316:0x0940, B:318:0x0946, B:320:0x095e, B:321:0x0963, B:336:0x09fd, B:322:0x097a, B:324:0x097e, B:328:0x09a9, B:330:0x09d1, B:331:0x09d8, B:335:0x09ee, B:325:0x098f, B:276:0x07f5, B:338:0x0a0a, B:340:0x0a18, B:341:0x0a1e, B:342:0x0a26, B:344:0x0a2c, B:347:0x0a46, B:349:0x0a57, B:369:0x0ac7, B:371:0x0acd, B:373:0x0ae5, B:376:0x0aec, B:381:0x0b1b, B:383:0x0b5e, B:386:0x0b93, B:387:0x0b97, B:388:0x0ba2, B:390:0x0be5, B:391:0x0bf2, B:393:0x0c01, B:396:0x0c1a, B:398:0x0c33, B:385:0x0b70, B:377:0x0af4, B:379:0x0b00, B:380:0x0b04, B:399:0x0c4a, B:400:0x0c62, B:403:0x0c6a, B:404:0x0c6f, B:405:0x0c7f, B:407:0x0c99, B:408:0x0cb4, B:409:0x0cbd, B:413:0x0cdb, B:412:0x0cc8, B:350:0x0a6f, B:352:0x0a75, B:354:0x0a7d, B:356:0x0a84, B:362:0x0a92, B:364:0x0a99, B:366:0x0ab8, B:368:0x0abf, B:367:0x0abc, B:363:0x0a96, B:355:0x0a81, B:213:0x05ef, B:215:0x05f5, B:416:0x0cee), top: B:425:0x000e, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:126:0x03f0 A[Catch: all -> 0x00e6, TryCatch #2 {all -> 0x00e6, blocks: (B:3:0x000e, B:5:0x0025, B:8:0x002d, B:9:0x003f, B:12:0x0051, B:15:0x0078, B:17:0x00ae, B:20:0x00c0, B:22:0x00ca, B:183:0x054d, B:27:0x00f5, B:29:0x0103, B:32:0x0123, B:34:0x0129, B:36:0x013b, B:38:0x0149, B:40:0x0159, B:41:0x0166, B:42:0x016b, B:45:0x0184, B:119:0x03c4, B:120:0x03d0, B:123:0x03de, B:129:0x0401, B:126:0x03f0, B:152:0x0489, B:154:0x0495, B:157:0x04a8, B:159:0x04b9, B:161:0x04c5, B:182:0x0537, B:168:0x04e2, B:170:0x04ee, B:173:0x0501, B:175:0x0512, B:177:0x051e, B:133:0x040d, B:135:0x0419, B:137:0x0425, B:150:0x046b, B:142:0x0443, B:145:0x0455, B:147:0x045b, B:149:0x0465, B:70:0x01e4, B:73:0x01ee, B:75:0x01fc, B:80:0x024a, B:76:0x021a, B:78:0x022a, B:84:0x0253, B:87:0x0284, B:88:0x02ae, B:90:0x02e6, B:92:0x02ed, B:95:0x02f9, B:97:0x0334, B:98:0x034f, B:100:0x0355, B:102:0x0365, B:107:0x037d, B:103:0x036d, B:111:0x0386, B:114:0x038e, B:115:0x03a6, B:186:0x055f, B:188:0x056d, B:190:0x0578, B:202:0x05ad, B:192:0x0582, B:194:0x058d, B:196:0x0593, B:199:0x059f, B:201:0x05a7, B:203:0x05b0, B:204:0x05bc, B:207:0x05c4, B:209:0x05d6, B:210:0x05e2, B:212:0x05ea, B:216:0x060f, B:218:0x0634, B:220:0x0645, B:222:0x064b, B:224:0x0657, B:225:0x0686, B:227:0x068c, B:229:0x069a, B:230:0x069e, B:231:0x06a1, B:232:0x06a4, B:233:0x06b2, B:235:0x06b8, B:237:0x06c8, B:238:0x06cf, B:240:0x06db, B:241:0x06e2, B:242:0x06e5, B:244:0x0723, B:245:0x0736, B:247:0x073c, B:250:0x0757, B:252:0x0772, B:254:0x0789, B:256:0x078e, B:258:0x0792, B:260:0x0796, B:262:0x07a0, B:263:0x07aa, B:265:0x07ae, B:267:0x07b4, B:268:0x07c2, B:269:0x07cb, B:337:0x0a00, B:271:0x07d8, B:273:0x07ef, B:278:0x0809, B:280:0x082e, B:281:0x0836, B:283:0x083c, B:285:0x084e, B:291:0x0864, B:293:0x087a, B:295:0x089f, B:297:0x08ab, B:299:0x08c0, B:300:0x08fc, B:306:0x0918, B:308:0x0923, B:310:0x0927, B:312:0x092b, B:314:0x092f, B:315:0x093b, B:316:0x0940, B:318:0x0946, B:320:0x095e, B:321:0x0963, B:336:0x09fd, B:322:0x097a, B:324:0x097e, B:328:0x09a9, B:330:0x09d1, B:331:0x09d8, B:335:0x09ee, B:325:0x098f, B:276:0x07f5, B:338:0x0a0a, B:340:0x0a18, B:341:0x0a1e, B:342:0x0a26, B:344:0x0a2c, B:347:0x0a46, B:349:0x0a57, B:369:0x0ac7, B:371:0x0acd, B:373:0x0ae5, B:376:0x0aec, B:381:0x0b1b, B:383:0x0b5e, B:386:0x0b93, B:387:0x0b97, B:388:0x0ba2, B:390:0x0be5, B:391:0x0bf2, B:393:0x0c01, B:396:0x0c1a, B:398:0x0c33, B:385:0x0b70, B:377:0x0af4, B:379:0x0b00, B:380:0x0b04, B:399:0x0c4a, B:400:0x0c62, B:403:0x0c6a, B:404:0x0c6f, B:405:0x0c7f, B:407:0x0c99, B:408:0x0cb4, B:409:0x0cbd, B:413:0x0cdb, B:412:0x0cc8, B:350:0x0a6f, B:352:0x0a75, B:354:0x0a7d, B:356:0x0a84, B:362:0x0a92, B:364:0x0a99, B:366:0x0ab8, B:368:0x0abf, B:367:0x0abc, B:363:0x0a96, B:355:0x0a81, B:213:0x05ef, B:215:0x05f5, B:416:0x0cee), top: B:425:0x000e, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x0400  */
    /* JADX WARN: Code duplicated, block: B:132:0x040b  */
    /* JADX WARN: Code duplicated, block: B:133:0x040d A[Catch: all -> 0x00e6, TryCatch #2 {all -> 0x00e6, blocks: (B:3:0x000e, B:5:0x0025, B:8:0x002d, B:9:0x003f, B:12:0x0051, B:15:0x0078, B:17:0x00ae, B:20:0x00c0, B:22:0x00ca, B:183:0x054d, B:27:0x00f5, B:29:0x0103, B:32:0x0123, B:34:0x0129, B:36:0x013b, B:38:0x0149, B:40:0x0159, B:41:0x0166, B:42:0x016b, B:45:0x0184, B:119:0x03c4, B:120:0x03d0, B:123:0x03de, B:129:0x0401, B:126:0x03f0, B:152:0x0489, B:154:0x0495, B:157:0x04a8, B:159:0x04b9, B:161:0x04c5, B:182:0x0537, B:168:0x04e2, B:170:0x04ee, B:173:0x0501, B:175:0x0512, B:177:0x051e, B:133:0x040d, B:135:0x0419, B:137:0x0425, B:150:0x046b, B:142:0x0443, B:145:0x0455, B:147:0x045b, B:149:0x0465, B:70:0x01e4, B:73:0x01ee, B:75:0x01fc, B:80:0x024a, B:76:0x021a, B:78:0x022a, B:84:0x0253, B:87:0x0284, B:88:0x02ae, B:90:0x02e6, B:92:0x02ed, B:95:0x02f9, B:97:0x0334, B:98:0x034f, B:100:0x0355, B:102:0x0365, B:107:0x037d, B:103:0x036d, B:111:0x0386, B:114:0x038e, B:115:0x03a6, B:186:0x055f, B:188:0x056d, B:190:0x0578, B:202:0x05ad, B:192:0x0582, B:194:0x058d, B:196:0x0593, B:199:0x059f, B:201:0x05a7, B:203:0x05b0, B:204:0x05bc, B:207:0x05c4, B:209:0x05d6, B:210:0x05e2, B:212:0x05ea, B:216:0x060f, B:218:0x0634, B:220:0x0645, B:222:0x064b, B:224:0x0657, B:225:0x0686, B:227:0x068c, B:229:0x069a, B:230:0x069e, B:231:0x06a1, B:232:0x06a4, B:233:0x06b2, B:235:0x06b8, B:237:0x06c8, B:238:0x06cf, B:240:0x06db, B:241:0x06e2, B:242:0x06e5, B:244:0x0723, B:245:0x0736, B:247:0x073c, B:250:0x0757, B:252:0x0772, B:254:0x0789, B:256:0x078e, B:258:0x0792, B:260:0x0796, B:262:0x07a0, B:263:0x07aa, B:265:0x07ae, B:267:0x07b4, B:268:0x07c2, B:269:0x07cb, B:337:0x0a00, B:271:0x07d8, B:273:0x07ef, B:278:0x0809, B:280:0x082e, B:281:0x0836, B:283:0x083c, B:285:0x084e, B:291:0x0864, B:293:0x087a, B:295:0x089f, B:297:0x08ab, B:299:0x08c0, B:300:0x08fc, B:306:0x0918, B:308:0x0923, B:310:0x0927, B:312:0x092b, B:314:0x092f, B:315:0x093b, B:316:0x0940, B:318:0x0946, B:320:0x095e, B:321:0x0963, B:336:0x09fd, B:322:0x097a, B:324:0x097e, B:328:0x09a9, B:330:0x09d1, B:331:0x09d8, B:335:0x09ee, B:325:0x098f, B:276:0x07f5, B:338:0x0a0a, B:340:0x0a18, B:341:0x0a1e, B:342:0x0a26, B:344:0x0a2c, B:347:0x0a46, B:349:0x0a57, B:369:0x0ac7, B:371:0x0acd, B:373:0x0ae5, B:376:0x0aec, B:381:0x0b1b, B:383:0x0b5e, B:386:0x0b93, B:387:0x0b97, B:388:0x0ba2, B:390:0x0be5, B:391:0x0bf2, B:393:0x0c01, B:396:0x0c1a, B:398:0x0c33, B:385:0x0b70, B:377:0x0af4, B:379:0x0b00, B:380:0x0b04, B:399:0x0c4a, B:400:0x0c62, B:403:0x0c6a, B:404:0x0c6f, B:405:0x0c7f, B:407:0x0c99, B:408:0x0cb4, B:409:0x0cbd, B:413:0x0cdb, B:412:0x0cc8, B:350:0x0a6f, B:352:0x0a75, B:354:0x0a7d, B:356:0x0a84, B:362:0x0a92, B:364:0x0a99, B:366:0x0ab8, B:368:0x0abf, B:367:0x0abc, B:363:0x0a96, B:355:0x0a81, B:213:0x05ef, B:215:0x05f5, B:416:0x0cee), top: B:425:0x000e, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x0442  */
    /* JADX WARN: Code duplicated, block: B:142:0x0443 A[Catch: all -> 0x00e6, TryCatch #2 {all -> 0x00e6, blocks: (B:3:0x000e, B:5:0x0025, B:8:0x002d, B:9:0x003f, B:12:0x0051, B:15:0x0078, B:17:0x00ae, B:20:0x00c0, B:22:0x00ca, B:183:0x054d, B:27:0x00f5, B:29:0x0103, B:32:0x0123, B:34:0x0129, B:36:0x013b, B:38:0x0149, B:40:0x0159, B:41:0x0166, B:42:0x016b, B:45:0x0184, B:119:0x03c4, B:120:0x03d0, B:123:0x03de, B:129:0x0401, B:126:0x03f0, B:152:0x0489, B:154:0x0495, B:157:0x04a8, B:159:0x04b9, B:161:0x04c5, B:182:0x0537, B:168:0x04e2, B:170:0x04ee, B:173:0x0501, B:175:0x0512, B:177:0x051e, B:133:0x040d, B:135:0x0419, B:137:0x0425, B:150:0x046b, B:142:0x0443, B:145:0x0455, B:147:0x045b, B:149:0x0465, B:70:0x01e4, B:73:0x01ee, B:75:0x01fc, B:80:0x024a, B:76:0x021a, B:78:0x022a, B:84:0x0253, B:87:0x0284, B:88:0x02ae, B:90:0x02e6, B:92:0x02ed, B:95:0x02f9, B:97:0x0334, B:98:0x034f, B:100:0x0355, B:102:0x0365, B:107:0x037d, B:103:0x036d, B:111:0x0386, B:114:0x038e, B:115:0x03a6, B:186:0x055f, B:188:0x056d, B:190:0x0578, B:202:0x05ad, B:192:0x0582, B:194:0x058d, B:196:0x0593, B:199:0x059f, B:201:0x05a7, B:203:0x05b0, B:204:0x05bc, B:207:0x05c4, B:209:0x05d6, B:210:0x05e2, B:212:0x05ea, B:216:0x060f, B:218:0x0634, B:220:0x0645, B:222:0x064b, B:224:0x0657, B:225:0x0686, B:227:0x068c, B:229:0x069a, B:230:0x069e, B:231:0x06a1, B:232:0x06a4, B:233:0x06b2, B:235:0x06b8, B:237:0x06c8, B:238:0x06cf, B:240:0x06db, B:241:0x06e2, B:242:0x06e5, B:244:0x0723, B:245:0x0736, B:247:0x073c, B:250:0x0757, B:252:0x0772, B:254:0x0789, B:256:0x078e, B:258:0x0792, B:260:0x0796, B:262:0x07a0, B:263:0x07aa, B:265:0x07ae, B:267:0x07b4, B:268:0x07c2, B:269:0x07cb, B:337:0x0a00, B:271:0x07d8, B:273:0x07ef, B:278:0x0809, B:280:0x082e, B:281:0x0836, B:283:0x083c, B:285:0x084e, B:291:0x0864, B:293:0x087a, B:295:0x089f, B:297:0x08ab, B:299:0x08c0, B:300:0x08fc, B:306:0x0918, B:308:0x0923, B:310:0x0927, B:312:0x092b, B:314:0x092f, B:315:0x093b, B:316:0x0940, B:318:0x0946, B:320:0x095e, B:321:0x0963, B:336:0x09fd, B:322:0x097a, B:324:0x097e, B:328:0x09a9, B:330:0x09d1, B:331:0x09d8, B:335:0x09ee, B:325:0x098f, B:276:0x07f5, B:338:0x0a0a, B:340:0x0a18, B:341:0x0a1e, B:342:0x0a26, B:344:0x0a2c, B:347:0x0a46, B:349:0x0a57, B:369:0x0ac7, B:371:0x0acd, B:373:0x0ae5, B:376:0x0aec, B:381:0x0b1b, B:383:0x0b5e, B:386:0x0b93, B:387:0x0b97, B:388:0x0ba2, B:390:0x0be5, B:391:0x0bf2, B:393:0x0c01, B:396:0x0c1a, B:398:0x0c33, B:385:0x0b70, B:377:0x0af4, B:379:0x0b00, B:380:0x0b04, B:399:0x0c4a, B:400:0x0c62, B:403:0x0c6a, B:404:0x0c6f, B:405:0x0c7f, B:407:0x0c99, B:408:0x0cb4, B:409:0x0cbd, B:413:0x0cdb, B:412:0x0cc8, B:350:0x0a6f, B:352:0x0a75, B:354:0x0a7d, B:356:0x0a84, B:362:0x0a92, B:364:0x0a99, B:366:0x0ab8, B:368:0x0abf, B:367:0x0abc, B:363:0x0a96, B:355:0x0a81, B:213:0x05ef, B:215:0x05f5, B:416:0x0cee), top: B:425:0x000e, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x0454  */
    /* JADX WARN: Code duplicated, block: B:147:0x045b A[Catch: all -> 0x00e6, TryCatch #2 {all -> 0x00e6, blocks: (B:3:0x000e, B:5:0x0025, B:8:0x002d, B:9:0x003f, B:12:0x0051, B:15:0x0078, B:17:0x00ae, B:20:0x00c0, B:22:0x00ca, B:183:0x054d, B:27:0x00f5, B:29:0x0103, B:32:0x0123, B:34:0x0129, B:36:0x013b, B:38:0x0149, B:40:0x0159, B:41:0x0166, B:42:0x016b, B:45:0x0184, B:119:0x03c4, B:120:0x03d0, B:123:0x03de, B:129:0x0401, B:126:0x03f0, B:152:0x0489, B:154:0x0495, B:157:0x04a8, B:159:0x04b9, B:161:0x04c5, B:182:0x0537, B:168:0x04e2, B:170:0x04ee, B:173:0x0501, B:175:0x0512, B:177:0x051e, B:133:0x040d, B:135:0x0419, B:137:0x0425, B:150:0x046b, B:142:0x0443, B:145:0x0455, B:147:0x045b, B:149:0x0465, B:70:0x01e4, B:73:0x01ee, B:75:0x01fc, B:80:0x024a, B:76:0x021a, B:78:0x022a, B:84:0x0253, B:87:0x0284, B:88:0x02ae, B:90:0x02e6, B:92:0x02ed, B:95:0x02f9, B:97:0x0334, B:98:0x034f, B:100:0x0355, B:102:0x0365, B:107:0x037d, B:103:0x036d, B:111:0x0386, B:114:0x038e, B:115:0x03a6, B:186:0x055f, B:188:0x056d, B:190:0x0578, B:202:0x05ad, B:192:0x0582, B:194:0x058d, B:196:0x0593, B:199:0x059f, B:201:0x05a7, B:203:0x05b0, B:204:0x05bc, B:207:0x05c4, B:209:0x05d6, B:210:0x05e2, B:212:0x05ea, B:216:0x060f, B:218:0x0634, B:220:0x0645, B:222:0x064b, B:224:0x0657, B:225:0x0686, B:227:0x068c, B:229:0x069a, B:230:0x069e, B:231:0x06a1, B:232:0x06a4, B:233:0x06b2, B:235:0x06b8, B:237:0x06c8, B:238:0x06cf, B:240:0x06db, B:241:0x06e2, B:242:0x06e5, B:244:0x0723, B:245:0x0736, B:247:0x073c, B:250:0x0757, B:252:0x0772, B:254:0x0789, B:256:0x078e, B:258:0x0792, B:260:0x0796, B:262:0x07a0, B:263:0x07aa, B:265:0x07ae, B:267:0x07b4, B:268:0x07c2, B:269:0x07cb, B:337:0x0a00, B:271:0x07d8, B:273:0x07ef, B:278:0x0809, B:280:0x082e, B:281:0x0836, B:283:0x083c, B:285:0x084e, B:291:0x0864, B:293:0x087a, B:295:0x089f, B:297:0x08ab, B:299:0x08c0, B:300:0x08fc, B:306:0x0918, B:308:0x0923, B:310:0x0927, B:312:0x092b, B:314:0x092f, B:315:0x093b, B:316:0x0940, B:318:0x0946, B:320:0x095e, B:321:0x0963, B:336:0x09fd, B:322:0x097a, B:324:0x097e, B:328:0x09a9, B:330:0x09d1, B:331:0x09d8, B:335:0x09ee, B:325:0x098f, B:276:0x07f5, B:338:0x0a0a, B:340:0x0a18, B:341:0x0a1e, B:342:0x0a26, B:344:0x0a2c, B:347:0x0a46, B:349:0x0a57, B:369:0x0ac7, B:371:0x0acd, B:373:0x0ae5, B:376:0x0aec, B:381:0x0b1b, B:383:0x0b5e, B:386:0x0b93, B:387:0x0b97, B:388:0x0ba2, B:390:0x0be5, B:391:0x0bf2, B:393:0x0c01, B:396:0x0c1a, B:398:0x0c33, B:385:0x0b70, B:377:0x0af4, B:379:0x0b00, B:380:0x0b04, B:399:0x0c4a, B:400:0x0c62, B:403:0x0c6a, B:404:0x0c6f, B:405:0x0c7f, B:407:0x0c99, B:408:0x0cb4, B:409:0x0cbd, B:413:0x0cdb, B:412:0x0cc8, B:350:0x0a6f, B:352:0x0a75, B:354:0x0a7d, B:356:0x0a84, B:362:0x0a92, B:364:0x0a99, B:366:0x0ab8, B:368:0x0abf, B:367:0x0abc, B:363:0x0a96, B:355:0x0a81, B:213:0x05ef, B:215:0x05f5, B:416:0x0cee), top: B:425:0x000e, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:149:0x0465 A[Catch: all -> 0x00e6, LOOP:3: B:145:0x0455->B:149:0x0465, LOOP_END, TryCatch #2 {all -> 0x00e6, blocks: (B:3:0x000e, B:5:0x0025, B:8:0x002d, B:9:0x003f, B:12:0x0051, B:15:0x0078, B:17:0x00ae, B:20:0x00c0, B:22:0x00ca, B:183:0x054d, B:27:0x00f5, B:29:0x0103, B:32:0x0123, B:34:0x0129, B:36:0x013b, B:38:0x0149, B:40:0x0159, B:41:0x0166, B:42:0x016b, B:45:0x0184, B:119:0x03c4, B:120:0x03d0, B:123:0x03de, B:129:0x0401, B:126:0x03f0, B:152:0x0489, B:154:0x0495, B:157:0x04a8, B:159:0x04b9, B:161:0x04c5, B:182:0x0537, B:168:0x04e2, B:170:0x04ee, B:173:0x0501, B:175:0x0512, B:177:0x051e, B:133:0x040d, B:135:0x0419, B:137:0x0425, B:150:0x046b, B:142:0x0443, B:145:0x0455, B:147:0x045b, B:149:0x0465, B:70:0x01e4, B:73:0x01ee, B:75:0x01fc, B:80:0x024a, B:76:0x021a, B:78:0x022a, B:84:0x0253, B:87:0x0284, B:88:0x02ae, B:90:0x02e6, B:92:0x02ed, B:95:0x02f9, B:97:0x0334, B:98:0x034f, B:100:0x0355, B:102:0x0365, B:107:0x037d, B:103:0x036d, B:111:0x0386, B:114:0x038e, B:115:0x03a6, B:186:0x055f, B:188:0x056d, B:190:0x0578, B:202:0x05ad, B:192:0x0582, B:194:0x058d, B:196:0x0593, B:199:0x059f, B:201:0x05a7, B:203:0x05b0, B:204:0x05bc, B:207:0x05c4, B:209:0x05d6, B:210:0x05e2, B:212:0x05ea, B:216:0x060f, B:218:0x0634, B:220:0x0645, B:222:0x064b, B:224:0x0657, B:225:0x0686, B:227:0x068c, B:229:0x069a, B:230:0x069e, B:231:0x06a1, B:232:0x06a4, B:233:0x06b2, B:235:0x06b8, B:237:0x06c8, B:238:0x06cf, B:240:0x06db, B:241:0x06e2, B:242:0x06e5, B:244:0x0723, B:245:0x0736, B:247:0x073c, B:250:0x0757, B:252:0x0772, B:254:0x0789, B:256:0x078e, B:258:0x0792, B:260:0x0796, B:262:0x07a0, B:263:0x07aa, B:265:0x07ae, B:267:0x07b4, B:268:0x07c2, B:269:0x07cb, B:337:0x0a00, B:271:0x07d8, B:273:0x07ef, B:278:0x0809, B:280:0x082e, B:281:0x0836, B:283:0x083c, B:285:0x084e, B:291:0x0864, B:293:0x087a, B:295:0x089f, B:297:0x08ab, B:299:0x08c0, B:300:0x08fc, B:306:0x0918, B:308:0x0923, B:310:0x0927, B:312:0x092b, B:314:0x092f, B:315:0x093b, B:316:0x0940, B:318:0x0946, B:320:0x095e, B:321:0x0963, B:336:0x09fd, B:322:0x097a, B:324:0x097e, B:328:0x09a9, B:330:0x09d1, B:331:0x09d8, B:335:0x09ee, B:325:0x098f, B:276:0x07f5, B:338:0x0a0a, B:340:0x0a18, B:341:0x0a1e, B:342:0x0a26, B:344:0x0a2c, B:347:0x0a46, B:349:0x0a57, B:369:0x0ac7, B:371:0x0acd, B:373:0x0ae5, B:376:0x0aec, B:381:0x0b1b, B:383:0x0b5e, B:386:0x0b93, B:387:0x0b97, B:388:0x0ba2, B:390:0x0be5, B:391:0x0bf2, B:393:0x0c01, B:396:0x0c1a, B:398:0x0c33, B:385:0x0b70, B:377:0x0af4, B:379:0x0b00, B:380:0x0b04, B:399:0x0c4a, B:400:0x0c62, B:403:0x0c6a, B:404:0x0c6f, B:405:0x0c7f, B:407:0x0c99, B:408:0x0cb4, B:409:0x0cbd, B:413:0x0cdb, B:412:0x0cc8, B:350:0x0a6f, B:352:0x0a75, B:354:0x0a7d, B:356:0x0a84, B:362:0x0a92, B:364:0x0a99, B:366:0x0ab8, B:368:0x0abf, B:367:0x0abc, B:363:0x0a96, B:355:0x0a81, B:213:0x05ef, B:215:0x05f5, B:416:0x0cee), top: B:425:0x000e, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x0484  */
    /* JADX WARN: Code duplicated, block: B:154:0x0495 A[Catch: all -> 0x00e6, TryCatch #2 {all -> 0x00e6, blocks: (B:3:0x000e, B:5:0x0025, B:8:0x002d, B:9:0x003f, B:12:0x0051, B:15:0x0078, B:17:0x00ae, B:20:0x00c0, B:22:0x00ca, B:183:0x054d, B:27:0x00f5, B:29:0x0103, B:32:0x0123, B:34:0x0129, B:36:0x013b, B:38:0x0149, B:40:0x0159, B:41:0x0166, B:42:0x016b, B:45:0x0184, B:119:0x03c4, B:120:0x03d0, B:123:0x03de, B:129:0x0401, B:126:0x03f0, B:152:0x0489, B:154:0x0495, B:157:0x04a8, B:159:0x04b9, B:161:0x04c5, B:182:0x0537, B:168:0x04e2, B:170:0x04ee, B:173:0x0501, B:175:0x0512, B:177:0x051e, B:133:0x040d, B:135:0x0419, B:137:0x0425, B:150:0x046b, B:142:0x0443, B:145:0x0455, B:147:0x045b, B:149:0x0465, B:70:0x01e4, B:73:0x01ee, B:75:0x01fc, B:80:0x024a, B:76:0x021a, B:78:0x022a, B:84:0x0253, B:87:0x0284, B:88:0x02ae, B:90:0x02e6, B:92:0x02ed, B:95:0x02f9, B:97:0x0334, B:98:0x034f, B:100:0x0355, B:102:0x0365, B:107:0x037d, B:103:0x036d, B:111:0x0386, B:114:0x038e, B:115:0x03a6, B:186:0x055f, B:188:0x056d, B:190:0x0578, B:202:0x05ad, B:192:0x0582, B:194:0x058d, B:196:0x0593, B:199:0x059f, B:201:0x05a7, B:203:0x05b0, B:204:0x05bc, B:207:0x05c4, B:209:0x05d6, B:210:0x05e2, B:212:0x05ea, B:216:0x060f, B:218:0x0634, B:220:0x0645, B:222:0x064b, B:224:0x0657, B:225:0x0686, B:227:0x068c, B:229:0x069a, B:230:0x069e, B:231:0x06a1, B:232:0x06a4, B:233:0x06b2, B:235:0x06b8, B:237:0x06c8, B:238:0x06cf, B:240:0x06db, B:241:0x06e2, B:242:0x06e5, B:244:0x0723, B:245:0x0736, B:247:0x073c, B:250:0x0757, B:252:0x0772, B:254:0x0789, B:256:0x078e, B:258:0x0792, B:260:0x0796, B:262:0x07a0, B:263:0x07aa, B:265:0x07ae, B:267:0x07b4, B:268:0x07c2, B:269:0x07cb, B:337:0x0a00, B:271:0x07d8, B:273:0x07ef, B:278:0x0809, B:280:0x082e, B:281:0x0836, B:283:0x083c, B:285:0x084e, B:291:0x0864, B:293:0x087a, B:295:0x089f, B:297:0x08ab, B:299:0x08c0, B:300:0x08fc, B:306:0x0918, B:308:0x0923, B:310:0x0927, B:312:0x092b, B:314:0x092f, B:315:0x093b, B:316:0x0940, B:318:0x0946, B:320:0x095e, B:321:0x0963, B:336:0x09fd, B:322:0x097a, B:324:0x097e, B:328:0x09a9, B:330:0x09d1, B:331:0x09d8, B:335:0x09ee, B:325:0x098f, B:276:0x07f5, B:338:0x0a0a, B:340:0x0a18, B:341:0x0a1e, B:342:0x0a26, B:344:0x0a2c, B:347:0x0a46, B:349:0x0a57, B:369:0x0ac7, B:371:0x0acd, B:373:0x0ae5, B:376:0x0aec, B:381:0x0b1b, B:383:0x0b5e, B:386:0x0b93, B:387:0x0b97, B:388:0x0ba2, B:390:0x0be5, B:391:0x0bf2, B:393:0x0c01, B:396:0x0c1a, B:398:0x0c33, B:385:0x0b70, B:377:0x0af4, B:379:0x0b00, B:380:0x0b04, B:399:0x0c4a, B:400:0x0c62, B:403:0x0c6a, B:404:0x0c6f, B:405:0x0c7f, B:407:0x0c99, B:408:0x0cb4, B:409:0x0cbd, B:413:0x0cdb, B:412:0x0cc8, B:350:0x0a6f, B:352:0x0a75, B:354:0x0a7d, B:356:0x0a84, B:362:0x0a92, B:364:0x0a99, B:366:0x0ab8, B:368:0x0abf, B:367:0x0abc, B:363:0x0a96, B:355:0x0a81, B:213:0x05ef, B:215:0x05f5, B:416:0x0cee), top: B:425:0x000e, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:156:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:157:0x04a8 A[Catch: all -> 0x00e6, TryCatch #2 {all -> 0x00e6, blocks: (B:3:0x000e, B:5:0x0025, B:8:0x002d, B:9:0x003f, B:12:0x0051, B:15:0x0078, B:17:0x00ae, B:20:0x00c0, B:22:0x00ca, B:183:0x054d, B:27:0x00f5, B:29:0x0103, B:32:0x0123, B:34:0x0129, B:36:0x013b, B:38:0x0149, B:40:0x0159, B:41:0x0166, B:42:0x016b, B:45:0x0184, B:119:0x03c4, B:120:0x03d0, B:123:0x03de, B:129:0x0401, B:126:0x03f0, B:152:0x0489, B:154:0x0495, B:157:0x04a8, B:159:0x04b9, B:161:0x04c5, B:182:0x0537, B:168:0x04e2, B:170:0x04ee, B:173:0x0501, B:175:0x0512, B:177:0x051e, B:133:0x040d, B:135:0x0419, B:137:0x0425, B:150:0x046b, B:142:0x0443, B:145:0x0455, B:147:0x045b, B:149:0x0465, B:70:0x01e4, B:73:0x01ee, B:75:0x01fc, B:80:0x024a, B:76:0x021a, B:78:0x022a, B:84:0x0253, B:87:0x0284, B:88:0x02ae, B:90:0x02e6, B:92:0x02ed, B:95:0x02f9, B:97:0x0334, B:98:0x034f, B:100:0x0355, B:102:0x0365, B:107:0x037d, B:103:0x036d, B:111:0x0386, B:114:0x038e, B:115:0x03a6, B:186:0x055f, B:188:0x056d, B:190:0x0578, B:202:0x05ad, B:192:0x0582, B:194:0x058d, B:196:0x0593, B:199:0x059f, B:201:0x05a7, B:203:0x05b0, B:204:0x05bc, B:207:0x05c4, B:209:0x05d6, B:210:0x05e2, B:212:0x05ea, B:216:0x060f, B:218:0x0634, B:220:0x0645, B:222:0x064b, B:224:0x0657, B:225:0x0686, B:227:0x068c, B:229:0x069a, B:230:0x069e, B:231:0x06a1, B:232:0x06a4, B:233:0x06b2, B:235:0x06b8, B:237:0x06c8, B:238:0x06cf, B:240:0x06db, B:241:0x06e2, B:242:0x06e5, B:244:0x0723, B:245:0x0736, B:247:0x073c, B:250:0x0757, B:252:0x0772, B:254:0x0789, B:256:0x078e, B:258:0x0792, B:260:0x0796, B:262:0x07a0, B:263:0x07aa, B:265:0x07ae, B:267:0x07b4, B:268:0x07c2, B:269:0x07cb, B:337:0x0a00, B:271:0x07d8, B:273:0x07ef, B:278:0x0809, B:280:0x082e, B:281:0x0836, B:283:0x083c, B:285:0x084e, B:291:0x0864, B:293:0x087a, B:295:0x089f, B:297:0x08ab, B:299:0x08c0, B:300:0x08fc, B:306:0x0918, B:308:0x0923, B:310:0x0927, B:312:0x092b, B:314:0x092f, B:315:0x093b, B:316:0x0940, B:318:0x0946, B:320:0x095e, B:321:0x0963, B:336:0x09fd, B:322:0x097a, B:324:0x097e, B:328:0x09a9, B:330:0x09d1, B:331:0x09d8, B:335:0x09ee, B:325:0x098f, B:276:0x07f5, B:338:0x0a0a, B:340:0x0a18, B:341:0x0a1e, B:342:0x0a26, B:344:0x0a2c, B:347:0x0a46, B:349:0x0a57, B:369:0x0ac7, B:371:0x0acd, B:373:0x0ae5, B:376:0x0aec, B:381:0x0b1b, B:383:0x0b5e, B:386:0x0b93, B:387:0x0b97, B:388:0x0ba2, B:390:0x0be5, B:391:0x0bf2, B:393:0x0c01, B:396:0x0c1a, B:398:0x0c33, B:385:0x0b70, B:377:0x0af4, B:379:0x0b00, B:380:0x0b04, B:399:0x0c4a, B:400:0x0c62, B:403:0x0c6a, B:404:0x0c6f, B:405:0x0c7f, B:407:0x0c99, B:408:0x0cb4, B:409:0x0cbd, B:413:0x0cdb, B:412:0x0cc8, B:350:0x0a6f, B:352:0x0a75, B:354:0x0a7d, B:356:0x0a84, B:362:0x0a92, B:364:0x0a99, B:366:0x0ab8, B:368:0x0abf, B:367:0x0abc, B:363:0x0a96, B:355:0x0a81, B:213:0x05ef, B:215:0x05f5, B:416:0x0cee), top: B:425:0x000e, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x04df  */
    /* JADX WARN: Code duplicated, block: B:168:0x04e2 A[Catch: all -> 0x00e6, TryCatch #2 {all -> 0x00e6, blocks: (B:3:0x000e, B:5:0x0025, B:8:0x002d, B:9:0x003f, B:12:0x0051, B:15:0x0078, B:17:0x00ae, B:20:0x00c0, B:22:0x00ca, B:183:0x054d, B:27:0x00f5, B:29:0x0103, B:32:0x0123, B:34:0x0129, B:36:0x013b, B:38:0x0149, B:40:0x0159, B:41:0x0166, B:42:0x016b, B:45:0x0184, B:119:0x03c4, B:120:0x03d0, B:123:0x03de, B:129:0x0401, B:126:0x03f0, B:152:0x0489, B:154:0x0495, B:157:0x04a8, B:159:0x04b9, B:161:0x04c5, B:182:0x0537, B:168:0x04e2, B:170:0x04ee, B:173:0x0501, B:175:0x0512, B:177:0x051e, B:133:0x040d, B:135:0x0419, B:137:0x0425, B:150:0x046b, B:142:0x0443, B:145:0x0455, B:147:0x045b, B:149:0x0465, B:70:0x01e4, B:73:0x01ee, B:75:0x01fc, B:80:0x024a, B:76:0x021a, B:78:0x022a, B:84:0x0253, B:87:0x0284, B:88:0x02ae, B:90:0x02e6, B:92:0x02ed, B:95:0x02f9, B:97:0x0334, B:98:0x034f, B:100:0x0355, B:102:0x0365, B:107:0x037d, B:103:0x036d, B:111:0x0386, B:114:0x038e, B:115:0x03a6, B:186:0x055f, B:188:0x056d, B:190:0x0578, B:202:0x05ad, B:192:0x0582, B:194:0x058d, B:196:0x0593, B:199:0x059f, B:201:0x05a7, B:203:0x05b0, B:204:0x05bc, B:207:0x05c4, B:209:0x05d6, B:210:0x05e2, B:212:0x05ea, B:216:0x060f, B:218:0x0634, B:220:0x0645, B:222:0x064b, B:224:0x0657, B:225:0x0686, B:227:0x068c, B:229:0x069a, B:230:0x069e, B:231:0x06a1, B:232:0x06a4, B:233:0x06b2, B:235:0x06b8, B:237:0x06c8, B:238:0x06cf, B:240:0x06db, B:241:0x06e2, B:242:0x06e5, B:244:0x0723, B:245:0x0736, B:247:0x073c, B:250:0x0757, B:252:0x0772, B:254:0x0789, B:256:0x078e, B:258:0x0792, B:260:0x0796, B:262:0x07a0, B:263:0x07aa, B:265:0x07ae, B:267:0x07b4, B:268:0x07c2, B:269:0x07cb, B:337:0x0a00, B:271:0x07d8, B:273:0x07ef, B:278:0x0809, B:280:0x082e, B:281:0x0836, B:283:0x083c, B:285:0x084e, B:291:0x0864, B:293:0x087a, B:295:0x089f, B:297:0x08ab, B:299:0x08c0, B:300:0x08fc, B:306:0x0918, B:308:0x0923, B:310:0x0927, B:312:0x092b, B:314:0x092f, B:315:0x093b, B:316:0x0940, B:318:0x0946, B:320:0x095e, B:321:0x0963, B:336:0x09fd, B:322:0x097a, B:324:0x097e, B:328:0x09a9, B:330:0x09d1, B:331:0x09d8, B:335:0x09ee, B:325:0x098f, B:276:0x07f5, B:338:0x0a0a, B:340:0x0a18, B:341:0x0a1e, B:342:0x0a26, B:344:0x0a2c, B:347:0x0a46, B:349:0x0a57, B:369:0x0ac7, B:371:0x0acd, B:373:0x0ae5, B:376:0x0aec, B:381:0x0b1b, B:383:0x0b5e, B:386:0x0b93, B:387:0x0b97, B:388:0x0ba2, B:390:0x0be5, B:391:0x0bf2, B:393:0x0c01, B:396:0x0c1a, B:398:0x0c33, B:385:0x0b70, B:377:0x0af4, B:379:0x0b00, B:380:0x0b04, B:399:0x0c4a, B:400:0x0c62, B:403:0x0c6a, B:404:0x0c6f, B:405:0x0c7f, B:407:0x0c99, B:408:0x0cb4, B:409:0x0cbd, B:413:0x0cdb, B:412:0x0cc8, B:350:0x0a6f, B:352:0x0a75, B:354:0x0a7d, B:356:0x0a84, B:362:0x0a92, B:364:0x0a99, B:366:0x0ab8, B:368:0x0abf, B:367:0x0abc, B:363:0x0a96, B:355:0x0a81, B:213:0x05ef, B:215:0x05f5, B:416:0x0cee), top: B:425:0x000e, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:170:0x04ee A[Catch: all -> 0x00e6, TryCatch #2 {all -> 0x00e6, blocks: (B:3:0x000e, B:5:0x0025, B:8:0x002d, B:9:0x003f, B:12:0x0051, B:15:0x0078, B:17:0x00ae, B:20:0x00c0, B:22:0x00ca, B:183:0x054d, B:27:0x00f5, B:29:0x0103, B:32:0x0123, B:34:0x0129, B:36:0x013b, B:38:0x0149, B:40:0x0159, B:41:0x0166, B:42:0x016b, B:45:0x0184, B:119:0x03c4, B:120:0x03d0, B:123:0x03de, B:129:0x0401, B:126:0x03f0, B:152:0x0489, B:154:0x0495, B:157:0x04a8, B:159:0x04b9, B:161:0x04c5, B:182:0x0537, B:168:0x04e2, B:170:0x04ee, B:173:0x0501, B:175:0x0512, B:177:0x051e, B:133:0x040d, B:135:0x0419, B:137:0x0425, B:150:0x046b, B:142:0x0443, B:145:0x0455, B:147:0x045b, B:149:0x0465, B:70:0x01e4, B:73:0x01ee, B:75:0x01fc, B:80:0x024a, B:76:0x021a, B:78:0x022a, B:84:0x0253, B:87:0x0284, B:88:0x02ae, B:90:0x02e6, B:92:0x02ed, B:95:0x02f9, B:97:0x0334, B:98:0x034f, B:100:0x0355, B:102:0x0365, B:107:0x037d, B:103:0x036d, B:111:0x0386, B:114:0x038e, B:115:0x03a6, B:186:0x055f, B:188:0x056d, B:190:0x0578, B:202:0x05ad, B:192:0x0582, B:194:0x058d, B:196:0x0593, B:199:0x059f, B:201:0x05a7, B:203:0x05b0, B:204:0x05bc, B:207:0x05c4, B:209:0x05d6, B:210:0x05e2, B:212:0x05ea, B:216:0x060f, B:218:0x0634, B:220:0x0645, B:222:0x064b, B:224:0x0657, B:225:0x0686, B:227:0x068c, B:229:0x069a, B:230:0x069e, B:231:0x06a1, B:232:0x06a4, B:233:0x06b2, B:235:0x06b8, B:237:0x06c8, B:238:0x06cf, B:240:0x06db, B:241:0x06e2, B:242:0x06e5, B:244:0x0723, B:245:0x0736, B:247:0x073c, B:250:0x0757, B:252:0x0772, B:254:0x0789, B:256:0x078e, B:258:0x0792, B:260:0x0796, B:262:0x07a0, B:263:0x07aa, B:265:0x07ae, B:267:0x07b4, B:268:0x07c2, B:269:0x07cb, B:337:0x0a00, B:271:0x07d8, B:273:0x07ef, B:278:0x0809, B:280:0x082e, B:281:0x0836, B:283:0x083c, B:285:0x084e, B:291:0x0864, B:293:0x087a, B:295:0x089f, B:297:0x08ab, B:299:0x08c0, B:300:0x08fc, B:306:0x0918, B:308:0x0923, B:310:0x0927, B:312:0x092b, B:314:0x092f, B:315:0x093b, B:316:0x0940, B:318:0x0946, B:320:0x095e, B:321:0x0963, B:336:0x09fd, B:322:0x097a, B:324:0x097e, B:328:0x09a9, B:330:0x09d1, B:331:0x09d8, B:335:0x09ee, B:325:0x098f, B:276:0x07f5, B:338:0x0a0a, B:340:0x0a18, B:341:0x0a1e, B:342:0x0a26, B:344:0x0a2c, B:347:0x0a46, B:349:0x0a57, B:369:0x0ac7, B:371:0x0acd, B:373:0x0ae5, B:376:0x0aec, B:381:0x0b1b, B:383:0x0b5e, B:386:0x0b93, B:387:0x0b97, B:388:0x0ba2, B:390:0x0be5, B:391:0x0bf2, B:393:0x0c01, B:396:0x0c1a, B:398:0x0c33, B:385:0x0b70, B:377:0x0af4, B:379:0x0b00, B:380:0x0b04, B:399:0x0c4a, B:400:0x0c62, B:403:0x0c6a, B:404:0x0c6f, B:405:0x0c7f, B:407:0x0c99, B:408:0x0cb4, B:409:0x0cbd, B:413:0x0cdb, B:412:0x0cc8, B:350:0x0a6f, B:352:0x0a75, B:354:0x0a7d, B:356:0x0a84, B:362:0x0a92, B:364:0x0a99, B:366:0x0ab8, B:368:0x0abf, B:367:0x0abc, B:363:0x0a96, B:355:0x0a81, B:213:0x05ef, B:215:0x05f5, B:416:0x0cee), top: B:425:0x000e, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:172:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:173:0x0501 A[Catch: all -> 0x00e6, TryCatch #2 {all -> 0x00e6, blocks: (B:3:0x000e, B:5:0x0025, B:8:0x002d, B:9:0x003f, B:12:0x0051, B:15:0x0078, B:17:0x00ae, B:20:0x00c0, B:22:0x00ca, B:183:0x054d, B:27:0x00f5, B:29:0x0103, B:32:0x0123, B:34:0x0129, B:36:0x013b, B:38:0x0149, B:40:0x0159, B:41:0x0166, B:42:0x016b, B:45:0x0184, B:119:0x03c4, B:120:0x03d0, B:123:0x03de, B:129:0x0401, B:126:0x03f0, B:152:0x0489, B:154:0x0495, B:157:0x04a8, B:159:0x04b9, B:161:0x04c5, B:182:0x0537, B:168:0x04e2, B:170:0x04ee, B:173:0x0501, B:175:0x0512, B:177:0x051e, B:133:0x040d, B:135:0x0419, B:137:0x0425, B:150:0x046b, B:142:0x0443, B:145:0x0455, B:147:0x045b, B:149:0x0465, B:70:0x01e4, B:73:0x01ee, B:75:0x01fc, B:80:0x024a, B:76:0x021a, B:78:0x022a, B:84:0x0253, B:87:0x0284, B:88:0x02ae, B:90:0x02e6, B:92:0x02ed, B:95:0x02f9, B:97:0x0334, B:98:0x034f, B:100:0x0355, B:102:0x0365, B:107:0x037d, B:103:0x036d, B:111:0x0386, B:114:0x038e, B:115:0x03a6, B:186:0x055f, B:188:0x056d, B:190:0x0578, B:202:0x05ad, B:192:0x0582, B:194:0x058d, B:196:0x0593, B:199:0x059f, B:201:0x05a7, B:203:0x05b0, B:204:0x05bc, B:207:0x05c4, B:209:0x05d6, B:210:0x05e2, B:212:0x05ea, B:216:0x060f, B:218:0x0634, B:220:0x0645, B:222:0x064b, B:224:0x0657, B:225:0x0686, B:227:0x068c, B:229:0x069a, B:230:0x069e, B:231:0x06a1, B:232:0x06a4, B:233:0x06b2, B:235:0x06b8, B:237:0x06c8, B:238:0x06cf, B:240:0x06db, B:241:0x06e2, B:242:0x06e5, B:244:0x0723, B:245:0x0736, B:247:0x073c, B:250:0x0757, B:252:0x0772, B:254:0x0789, B:256:0x078e, B:258:0x0792, B:260:0x0796, B:262:0x07a0, B:263:0x07aa, B:265:0x07ae, B:267:0x07b4, B:268:0x07c2, B:269:0x07cb, B:337:0x0a00, B:271:0x07d8, B:273:0x07ef, B:278:0x0809, B:280:0x082e, B:281:0x0836, B:283:0x083c, B:285:0x084e, B:291:0x0864, B:293:0x087a, B:295:0x089f, B:297:0x08ab, B:299:0x08c0, B:300:0x08fc, B:306:0x0918, B:308:0x0923, B:310:0x0927, B:312:0x092b, B:314:0x092f, B:315:0x093b, B:316:0x0940, B:318:0x0946, B:320:0x095e, B:321:0x0963, B:336:0x09fd, B:322:0x097a, B:324:0x097e, B:328:0x09a9, B:330:0x09d1, B:331:0x09d8, B:335:0x09ee, B:325:0x098f, B:276:0x07f5, B:338:0x0a0a, B:340:0x0a18, B:341:0x0a1e, B:342:0x0a26, B:344:0x0a2c, B:347:0x0a46, B:349:0x0a57, B:369:0x0ac7, B:371:0x0acd, B:373:0x0ae5, B:376:0x0aec, B:381:0x0b1b, B:383:0x0b5e, B:386:0x0b93, B:387:0x0b97, B:388:0x0ba2, B:390:0x0be5, B:391:0x0bf2, B:393:0x0c01, B:396:0x0c1a, B:398:0x0c33, B:385:0x0b70, B:377:0x0af4, B:379:0x0b00, B:380:0x0b04, B:399:0x0c4a, B:400:0x0c62, B:403:0x0c6a, B:404:0x0c6f, B:405:0x0c7f, B:407:0x0c99, B:408:0x0cb4, B:409:0x0cbd, B:413:0x0cdb, B:412:0x0cc8, B:350:0x0a6f, B:352:0x0a75, B:354:0x0a7d, B:356:0x0a84, B:362:0x0a92, B:364:0x0a99, B:366:0x0ab8, B:368:0x0abf, B:367:0x0abc, B:363:0x0a96, B:355:0x0a81, B:213:0x05ef, B:215:0x05f5, B:416:0x0cee), top: B:425:0x000e, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:180:0x052e  */
    /* JADX WARN: Code duplicated, block: B:192:0x0582 A[Catch: all -> 0x00e6, TryCatch #2 {all -> 0x00e6, blocks: (B:3:0x000e, B:5:0x0025, B:8:0x002d, B:9:0x003f, B:12:0x0051, B:15:0x0078, B:17:0x00ae, B:20:0x00c0, B:22:0x00ca, B:183:0x054d, B:27:0x00f5, B:29:0x0103, B:32:0x0123, B:34:0x0129, B:36:0x013b, B:38:0x0149, B:40:0x0159, B:41:0x0166, B:42:0x016b, B:45:0x0184, B:119:0x03c4, B:120:0x03d0, B:123:0x03de, B:129:0x0401, B:126:0x03f0, B:152:0x0489, B:154:0x0495, B:157:0x04a8, B:159:0x04b9, B:161:0x04c5, B:182:0x0537, B:168:0x04e2, B:170:0x04ee, B:173:0x0501, B:175:0x0512, B:177:0x051e, B:133:0x040d, B:135:0x0419, B:137:0x0425, B:150:0x046b, B:142:0x0443, B:145:0x0455, B:147:0x045b, B:149:0x0465, B:70:0x01e4, B:73:0x01ee, B:75:0x01fc, B:80:0x024a, B:76:0x021a, B:78:0x022a, B:84:0x0253, B:87:0x0284, B:88:0x02ae, B:90:0x02e6, B:92:0x02ed, B:95:0x02f9, B:97:0x0334, B:98:0x034f, B:100:0x0355, B:102:0x0365, B:107:0x037d, B:103:0x036d, B:111:0x0386, B:114:0x038e, B:115:0x03a6, B:186:0x055f, B:188:0x056d, B:190:0x0578, B:202:0x05ad, B:192:0x0582, B:194:0x058d, B:196:0x0593, B:199:0x059f, B:201:0x05a7, B:203:0x05b0, B:204:0x05bc, B:207:0x05c4, B:209:0x05d6, B:210:0x05e2, B:212:0x05ea, B:216:0x060f, B:218:0x0634, B:220:0x0645, B:222:0x064b, B:224:0x0657, B:225:0x0686, B:227:0x068c, B:229:0x069a, B:230:0x069e, B:231:0x06a1, B:232:0x06a4, B:233:0x06b2, B:235:0x06b8, B:237:0x06c8, B:238:0x06cf, B:240:0x06db, B:241:0x06e2, B:242:0x06e5, B:244:0x0723, B:245:0x0736, B:247:0x073c, B:250:0x0757, B:252:0x0772, B:254:0x0789, B:256:0x078e, B:258:0x0792, B:260:0x0796, B:262:0x07a0, B:263:0x07aa, B:265:0x07ae, B:267:0x07b4, B:268:0x07c2, B:269:0x07cb, B:337:0x0a00, B:271:0x07d8, B:273:0x07ef, B:278:0x0809, B:280:0x082e, B:281:0x0836, B:283:0x083c, B:285:0x084e, B:291:0x0864, B:293:0x087a, B:295:0x089f, B:297:0x08ab, B:299:0x08c0, B:300:0x08fc, B:306:0x0918, B:308:0x0923, B:310:0x0927, B:312:0x092b, B:314:0x092f, B:315:0x093b, B:316:0x0940, B:318:0x0946, B:320:0x095e, B:321:0x0963, B:336:0x09fd, B:322:0x097a, B:324:0x097e, B:328:0x09a9, B:330:0x09d1, B:331:0x09d8, B:335:0x09ee, B:325:0x098f, B:276:0x07f5, B:338:0x0a0a, B:340:0x0a18, B:341:0x0a1e, B:342:0x0a26, B:344:0x0a2c, B:347:0x0a46, B:349:0x0a57, B:369:0x0ac7, B:371:0x0acd, B:373:0x0ae5, B:376:0x0aec, B:381:0x0b1b, B:383:0x0b5e, B:386:0x0b93, B:387:0x0b97, B:388:0x0ba2, B:390:0x0be5, B:391:0x0bf2, B:393:0x0c01, B:396:0x0c1a, B:398:0x0c33, B:385:0x0b70, B:377:0x0af4, B:379:0x0b00, B:380:0x0b04, B:399:0x0c4a, B:400:0x0c62, B:403:0x0c6a, B:404:0x0c6f, B:405:0x0c7f, B:407:0x0c99, B:408:0x0cb4, B:409:0x0cbd, B:413:0x0cdb, B:412:0x0cc8, B:350:0x0a6f, B:352:0x0a75, B:354:0x0a7d, B:356:0x0a84, B:362:0x0a92, B:364:0x0a99, B:366:0x0ab8, B:368:0x0abf, B:367:0x0abc, B:363:0x0a96, B:355:0x0a81, B:213:0x05ef, B:215:0x05f5, B:416:0x0cee), top: B:425:0x000e, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:194:0x058d A[Catch: all -> 0x00e6, TryCatch #2 {all -> 0x00e6, blocks: (B:3:0x000e, B:5:0x0025, B:8:0x002d, B:9:0x003f, B:12:0x0051, B:15:0x0078, B:17:0x00ae, B:20:0x00c0, B:22:0x00ca, B:183:0x054d, B:27:0x00f5, B:29:0x0103, B:32:0x0123, B:34:0x0129, B:36:0x013b, B:38:0x0149, B:40:0x0159, B:41:0x0166, B:42:0x016b, B:45:0x0184, B:119:0x03c4, B:120:0x03d0, B:123:0x03de, B:129:0x0401, B:126:0x03f0, B:152:0x0489, B:154:0x0495, B:157:0x04a8, B:159:0x04b9, B:161:0x04c5, B:182:0x0537, B:168:0x04e2, B:170:0x04ee, B:173:0x0501, B:175:0x0512, B:177:0x051e, B:133:0x040d, B:135:0x0419, B:137:0x0425, B:150:0x046b, B:142:0x0443, B:145:0x0455, B:147:0x045b, B:149:0x0465, B:70:0x01e4, B:73:0x01ee, B:75:0x01fc, B:80:0x024a, B:76:0x021a, B:78:0x022a, B:84:0x0253, B:87:0x0284, B:88:0x02ae, B:90:0x02e6, B:92:0x02ed, B:95:0x02f9, B:97:0x0334, B:98:0x034f, B:100:0x0355, B:102:0x0365, B:107:0x037d, B:103:0x036d, B:111:0x0386, B:114:0x038e, B:115:0x03a6, B:186:0x055f, B:188:0x056d, B:190:0x0578, B:202:0x05ad, B:192:0x0582, B:194:0x058d, B:196:0x0593, B:199:0x059f, B:201:0x05a7, B:203:0x05b0, B:204:0x05bc, B:207:0x05c4, B:209:0x05d6, B:210:0x05e2, B:212:0x05ea, B:216:0x060f, B:218:0x0634, B:220:0x0645, B:222:0x064b, B:224:0x0657, B:225:0x0686, B:227:0x068c, B:229:0x069a, B:230:0x069e, B:231:0x06a1, B:232:0x06a4, B:233:0x06b2, B:235:0x06b8, B:237:0x06c8, B:238:0x06cf, B:240:0x06db, B:241:0x06e2, B:242:0x06e5, B:244:0x0723, B:245:0x0736, B:247:0x073c, B:250:0x0757, B:252:0x0772, B:254:0x0789, B:256:0x078e, B:258:0x0792, B:260:0x0796, B:262:0x07a0, B:263:0x07aa, B:265:0x07ae, B:267:0x07b4, B:268:0x07c2, B:269:0x07cb, B:337:0x0a00, B:271:0x07d8, B:273:0x07ef, B:278:0x0809, B:280:0x082e, B:281:0x0836, B:283:0x083c, B:285:0x084e, B:291:0x0864, B:293:0x087a, B:295:0x089f, B:297:0x08ab, B:299:0x08c0, B:300:0x08fc, B:306:0x0918, B:308:0x0923, B:310:0x0927, B:312:0x092b, B:314:0x092f, B:315:0x093b, B:316:0x0940, B:318:0x0946, B:320:0x095e, B:321:0x0963, B:336:0x09fd, B:322:0x097a, B:324:0x097e, B:328:0x09a9, B:330:0x09d1, B:331:0x09d8, B:335:0x09ee, B:325:0x098f, B:276:0x07f5, B:338:0x0a0a, B:340:0x0a18, B:341:0x0a1e, B:342:0x0a26, B:344:0x0a2c, B:347:0x0a46, B:349:0x0a57, B:369:0x0ac7, B:371:0x0acd, B:373:0x0ae5, B:376:0x0aec, B:381:0x0b1b, B:383:0x0b5e, B:386:0x0b93, B:387:0x0b97, B:388:0x0ba2, B:390:0x0be5, B:391:0x0bf2, B:393:0x0c01, B:396:0x0c1a, B:398:0x0c33, B:385:0x0b70, B:377:0x0af4, B:379:0x0b00, B:380:0x0b04, B:399:0x0c4a, B:400:0x0c62, B:403:0x0c6a, B:404:0x0c6f, B:405:0x0c7f, B:407:0x0c99, B:408:0x0cb4, B:409:0x0cbd, B:413:0x0cdb, B:412:0x0cc8, B:350:0x0a6f, B:352:0x0a75, B:354:0x0a7d, B:356:0x0a84, B:362:0x0a92, B:364:0x0a99, B:366:0x0ab8, B:368:0x0abf, B:367:0x0abc, B:363:0x0a96, B:355:0x0a81, B:213:0x05ef, B:215:0x05f5, B:416:0x0cee), top: B:425:0x000e, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:196:0x0593 A[Catch: all -> 0x00e6, TryCatch #2 {all -> 0x00e6, blocks: (B:3:0x000e, B:5:0x0025, B:8:0x002d, B:9:0x003f, B:12:0x0051, B:15:0x0078, B:17:0x00ae, B:20:0x00c0, B:22:0x00ca, B:183:0x054d, B:27:0x00f5, B:29:0x0103, B:32:0x0123, B:34:0x0129, B:36:0x013b, B:38:0x0149, B:40:0x0159, B:41:0x0166, B:42:0x016b, B:45:0x0184, B:119:0x03c4, B:120:0x03d0, B:123:0x03de, B:129:0x0401, B:126:0x03f0, B:152:0x0489, B:154:0x0495, B:157:0x04a8, B:159:0x04b9, B:161:0x04c5, B:182:0x0537, B:168:0x04e2, B:170:0x04ee, B:173:0x0501, B:175:0x0512, B:177:0x051e, B:133:0x040d, B:135:0x0419, B:137:0x0425, B:150:0x046b, B:142:0x0443, B:145:0x0455, B:147:0x045b, B:149:0x0465, B:70:0x01e4, B:73:0x01ee, B:75:0x01fc, B:80:0x024a, B:76:0x021a, B:78:0x022a, B:84:0x0253, B:87:0x0284, B:88:0x02ae, B:90:0x02e6, B:92:0x02ed, B:95:0x02f9, B:97:0x0334, B:98:0x034f, B:100:0x0355, B:102:0x0365, B:107:0x037d, B:103:0x036d, B:111:0x0386, B:114:0x038e, B:115:0x03a6, B:186:0x055f, B:188:0x056d, B:190:0x0578, B:202:0x05ad, B:192:0x0582, B:194:0x058d, B:196:0x0593, B:199:0x059f, B:201:0x05a7, B:203:0x05b0, B:204:0x05bc, B:207:0x05c4, B:209:0x05d6, B:210:0x05e2, B:212:0x05ea, B:216:0x060f, B:218:0x0634, B:220:0x0645, B:222:0x064b, B:224:0x0657, B:225:0x0686, B:227:0x068c, B:229:0x069a, B:230:0x069e, B:231:0x06a1, B:232:0x06a4, B:233:0x06b2, B:235:0x06b8, B:237:0x06c8, B:238:0x06cf, B:240:0x06db, B:241:0x06e2, B:242:0x06e5, B:244:0x0723, B:245:0x0736, B:247:0x073c, B:250:0x0757, B:252:0x0772, B:254:0x0789, B:256:0x078e, B:258:0x0792, B:260:0x0796, B:262:0x07a0, B:263:0x07aa, B:265:0x07ae, B:267:0x07b4, B:268:0x07c2, B:269:0x07cb, B:337:0x0a00, B:271:0x07d8, B:273:0x07ef, B:278:0x0809, B:280:0x082e, B:281:0x0836, B:283:0x083c, B:285:0x084e, B:291:0x0864, B:293:0x087a, B:295:0x089f, B:297:0x08ab, B:299:0x08c0, B:300:0x08fc, B:306:0x0918, B:308:0x0923, B:310:0x0927, B:312:0x092b, B:314:0x092f, B:315:0x093b, B:316:0x0940, B:318:0x0946, B:320:0x095e, B:321:0x0963, B:336:0x09fd, B:322:0x097a, B:324:0x097e, B:328:0x09a9, B:330:0x09d1, B:331:0x09d8, B:335:0x09ee, B:325:0x098f, B:276:0x07f5, B:338:0x0a0a, B:340:0x0a18, B:341:0x0a1e, B:342:0x0a26, B:344:0x0a2c, B:347:0x0a46, B:349:0x0a57, B:369:0x0ac7, B:371:0x0acd, B:373:0x0ae5, B:376:0x0aec, B:381:0x0b1b, B:383:0x0b5e, B:386:0x0b93, B:387:0x0b97, B:388:0x0ba2, B:390:0x0be5, B:391:0x0bf2, B:393:0x0c01, B:396:0x0c1a, B:398:0x0c33, B:385:0x0b70, B:377:0x0af4, B:379:0x0b00, B:380:0x0b04, B:399:0x0c4a, B:400:0x0c62, B:403:0x0c6a, B:404:0x0c6f, B:405:0x0c7f, B:407:0x0c99, B:408:0x0cb4, B:409:0x0cbd, B:413:0x0cdb, B:412:0x0cc8, B:350:0x0a6f, B:352:0x0a75, B:354:0x0a7d, B:356:0x0a84, B:362:0x0a92, B:364:0x0a99, B:366:0x0ab8, B:368:0x0abf, B:367:0x0abc, B:363:0x0a96, B:355:0x0a81, B:213:0x05ef, B:215:0x05f5, B:416:0x0cee), top: B:425:0x000e, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:197:0x059c  */
    /* JADX WARN: Code duplicated, block: B:385:0x0b70 A[Catch: all -> 0x00e6, TryCatch #2 {all -> 0x00e6, blocks: (B:3:0x000e, B:5:0x0025, B:8:0x002d, B:9:0x003f, B:12:0x0051, B:15:0x0078, B:17:0x00ae, B:20:0x00c0, B:22:0x00ca, B:183:0x054d, B:27:0x00f5, B:29:0x0103, B:32:0x0123, B:34:0x0129, B:36:0x013b, B:38:0x0149, B:40:0x0159, B:41:0x0166, B:42:0x016b, B:45:0x0184, B:119:0x03c4, B:120:0x03d0, B:123:0x03de, B:129:0x0401, B:126:0x03f0, B:152:0x0489, B:154:0x0495, B:157:0x04a8, B:159:0x04b9, B:161:0x04c5, B:182:0x0537, B:168:0x04e2, B:170:0x04ee, B:173:0x0501, B:175:0x0512, B:177:0x051e, B:133:0x040d, B:135:0x0419, B:137:0x0425, B:150:0x046b, B:142:0x0443, B:145:0x0455, B:147:0x045b, B:149:0x0465, B:70:0x01e4, B:73:0x01ee, B:75:0x01fc, B:80:0x024a, B:76:0x021a, B:78:0x022a, B:84:0x0253, B:87:0x0284, B:88:0x02ae, B:90:0x02e6, B:92:0x02ed, B:95:0x02f9, B:97:0x0334, B:98:0x034f, B:100:0x0355, B:102:0x0365, B:107:0x037d, B:103:0x036d, B:111:0x0386, B:114:0x038e, B:115:0x03a6, B:186:0x055f, B:188:0x056d, B:190:0x0578, B:202:0x05ad, B:192:0x0582, B:194:0x058d, B:196:0x0593, B:199:0x059f, B:201:0x05a7, B:203:0x05b0, B:204:0x05bc, B:207:0x05c4, B:209:0x05d6, B:210:0x05e2, B:212:0x05ea, B:216:0x060f, B:218:0x0634, B:220:0x0645, B:222:0x064b, B:224:0x0657, B:225:0x0686, B:227:0x068c, B:229:0x069a, B:230:0x069e, B:231:0x06a1, B:232:0x06a4, B:233:0x06b2, B:235:0x06b8, B:237:0x06c8, B:238:0x06cf, B:240:0x06db, B:241:0x06e2, B:242:0x06e5, B:244:0x0723, B:245:0x0736, B:247:0x073c, B:250:0x0757, B:252:0x0772, B:254:0x0789, B:256:0x078e, B:258:0x0792, B:260:0x0796, B:262:0x07a0, B:263:0x07aa, B:265:0x07ae, B:267:0x07b4, B:268:0x07c2, B:269:0x07cb, B:337:0x0a00, B:271:0x07d8, B:273:0x07ef, B:278:0x0809, B:280:0x082e, B:281:0x0836, B:283:0x083c, B:285:0x084e, B:291:0x0864, B:293:0x087a, B:295:0x089f, B:297:0x08ab, B:299:0x08c0, B:300:0x08fc, B:306:0x0918, B:308:0x0923, B:310:0x0927, B:312:0x092b, B:314:0x092f, B:315:0x093b, B:316:0x0940, B:318:0x0946, B:320:0x095e, B:321:0x0963, B:336:0x09fd, B:322:0x097a, B:324:0x097e, B:328:0x09a9, B:330:0x09d1, B:331:0x09d8, B:335:0x09ee, B:325:0x098f, B:276:0x07f5, B:338:0x0a0a, B:340:0x0a18, B:341:0x0a1e, B:342:0x0a26, B:344:0x0a2c, B:347:0x0a46, B:349:0x0a57, B:369:0x0ac7, B:371:0x0acd, B:373:0x0ae5, B:376:0x0aec, B:381:0x0b1b, B:383:0x0b5e, B:386:0x0b93, B:387:0x0b97, B:388:0x0ba2, B:390:0x0be5, B:391:0x0bf2, B:393:0x0c01, B:396:0x0c1a, B:398:0x0c33, B:385:0x0b70, B:377:0x0af4, B:379:0x0b00, B:380:0x0b04, B:399:0x0c4a, B:400:0x0c62, B:403:0x0c6a, B:404:0x0c6f, B:405:0x0c7f, B:407:0x0c99, B:408:0x0cb4, B:409:0x0cbd, B:413:0x0cdb, B:412:0x0cc8, B:350:0x0a6f, B:352:0x0a75, B:354:0x0a7d, B:356:0x0a84, B:362:0x0a92, B:364:0x0a99, B:366:0x0ab8, B:368:0x0abf, B:367:0x0abc, B:363:0x0a96, B:355:0x0a81, B:213:0x05ef, B:215:0x05f5, B:416:0x0cee), top: B:425:0x000e, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:436:0x0408 A[EDGE_INSN: B:436:0x0408->B:130:0x0408 BREAK  A[LOOP:2: B:120:0x03d0->B:129:0x0401], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:439:0x0401 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:441:0x046b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x01c9  */
    private final boolean N(String str, long j) {
        int i;
        long j2;
        long j3;
        long j4;
        long j9;
        int iR;
        C1037y1 c1037y1N;
        Long lValueOf;
        String str2;
        boolean z;
        int i2;
        int i3;
        boolean z2;
        int i4;
        int i9;
        int i10;
        k4 k4Var;
        int i11;
        int i12;
        int i13;
        C1002t1 c1002t1;
        ArrayList arrayList;
        int i14;
        int i15;
        int i16;
        String strD;
        int iCharCount;
        int iCodePointAt;
        byte b;
        String str3 = "_ai";
        C1374l c1374l = this.c;
        R(c1374l);
        c1374l.e0();
        try {
            k4 k4Var2 = new k4(this, null);
            C1374l c1374l2 = this.c;
            R(c1374l2);
            c1374l2.G(null, j, this.z, k4Var2);
            List list = k4Var2.c;
            if (list != null && !list.isEmpty()) {
                com.google.android.gms.internal.measurement.E1 e1 = (com.google.android.gms.internal.measurement.E1) k4Var2.a.t();
                e1.N0();
                C1002t1 c1002t2 = null;
                C1002t1 c1002t3 = null;
                int i17 = 0;
                int i18 = 0;
                int i19 = -1;
                int i20 = -1;
                int i21 = 0;
                while (true) {
                    i = i18;
                    C1002t1 c1002t4 = c1002t2;
                    if (i17 >= k4Var2.c.size()) {
                        break;
                    }
                    C1002t1 c1002t5 = (C1002t1) ((C1009u1) k4Var2.c.get(i17)).t();
                    Q1 q1 = this.a;
                    R(q1);
                    C1002t1 c1002t6 = c1002t3;
                    if (q1.F(k4Var2.a.P1(), c1002t5.L())) {
                        b().w().c("Dropping blocked raw event. appId", C1410s1.z(k4Var2.a.P1()), this.l.D().d(c1002t5.L()));
                        Q1 q2 = this.a;
                        R(q2);
                        if (!q2.D(k4Var2.a.P1())) {
                            Q1 q3 = this.a;
                            R(q3);
                            if (!q3.G(k4Var2.a.P1()) && !"_err".equals(c1002t5.L())) {
                                h0().B(this.E, k4Var2.a.P1(), 11, "_ev", c1002t5.L(), 0);
                            }
                        }
                        str2 = str3;
                        i13 = i17;
                        i18 = i;
                        c1002t3 = c1002t6;
                    } else {
                        if (c1002t5.L().equals(T4.o.a(str3))) {
                            c1002t5.D(str3);
                            b().v().a("Renaming ad_impression to _ai");
                            if (Log.isLoggable(b().C(), 5)) {
                                int i22 = 0;
                                while (i22 < c1002t5.v()) {
                                    String str4 = str3;
                                    if ("ad_platform".equals(c1002t5.K(i22).C()) && !c1002t5.K(i22).D().isEmpty() && "admob".equalsIgnoreCase(c1002t5.K(i22).D())) {
                                        b().x().a("AdMob ad impression logged from app. Potentially duplicative.");
                                    }
                                    i22++;
                                    str3 = str4;
                                }
                            }
                        }
                        str2 = str3;
                        Q1 q4 = this.a;
                        R(q4);
                        boolean zE = q4.E(k4Var2.a.P1(), c1002t5.L());
                        if (zE) {
                            z = zE;
                            i2 = i17;
                            i3 = i21;
                        } else {
                            R(this.g);
                            String strL = c1002t5.L();
                            C0819m.f(strL);
                            z = zE;
                            int iHashCode = strL.hashCode();
                            i3 = i21;
                            i2 = i17;
                            if (iHashCode != 94660) {
                                if (iHashCode != 95025) {
                                    if (iHashCode == 95027 && strL.equals("_ui")) {
                                        b = 1;
                                    } else {
                                        b = -1;
                                    }
                                } else if (strL.equals("_ug")) {
                                    b = 2;
                                } else {
                                    b = -1;
                                }
                            } else if (strL.equals("_in")) {
                                b = 0;
                            } else {
                                b = -1;
                            }
                            if (b != 0 && b != 1 && b != 2) {
                                i19 = i19;
                                i10 = i3;
                                z = false;
                            }
                            if (z) {
                                arrayList = new ArrayList(c1002t5.M());
                                i14 = 0;
                                i15 = -1;
                                i16 = -1;
                                while (true) {
                                    i11 = i10;
                                    k4Var = k4Var2;
                                    if (i14 < arrayList.size()) {
                                        break;
                                    }
                                    if ("value".equals(((C1037y1) arrayList.get(i14)).C())) {
                                        i15 = i14;
                                    } else if ("currency".equals(((C1037y1) arrayList.get(i14)).C())) {
                                        i16 = i14;
                                    }
                                    i14++;
                                    i10 = i11;
                                    k4Var2 = k4Var;
                                }
                                if (i15 != -1) {
                                    if (!((C1037y1) arrayList.get(i15)).V() || ((C1037y1) arrayList.get(i15)).S()) {
                                        if (i16 == -1) {
                                            strD = ((C1037y1) arrayList.get(i16)).D();
                                            if (strD.length() == 3) {
                                                iCharCount = 0;
                                                while (iCharCount < strD.length()) {
                                                    iCodePointAt = strD.codePointAt(iCharCount);
                                                    if (Character.isLetter(iCodePointAt)) {
                                                        iCharCount += Character.charCount(iCodePointAt);
                                                    }
                                                }
                                            }
                                        }
                                        b().x().a("Value parameter discarded. You must also supply a 3-letter ISO_4217 currency code in the currency parameter.");
                                        c1002t5.C(i15);
                                        H(c1002t5, "_c");
                                        G(c1002t5, 19, "currency");
                                        break;
                                    }
                                    b().x().a("Value must be specified with a numeric type.");
                                    c1002t5.C(i15);
                                    H(c1002t5, "_c");
                                    G(c1002t5, 18, "value");
                                }
                                if ("_e".equals(c1002t5.L())) {
                                    R(this.g);
                                    if (o4.n((C1009u1) c1002t5.s(), "_fr") != null) {
                                        i19 = i19;
                                    } else if (c1002t6 != null || Math.abs(c1002t6.x() - c1002t5.x()) > 1000) {
                                        c1002t4 = c1002t5;
                                        i19 = i;
                                    } else {
                                        C1002t1 c1002t7 = (C1002t1) c1002t6.clone();
                                        if (P(c1002t5, c1002t7)) {
                                            e1.U(i20, c1002t7);
                                            i19 = i19;
                                            c1002t1 = null;
                                            c1002t3 = null;
                                        } else {
                                            c1002t1 = c1002t5;
                                            i19 = i;
                                            c1002t3 = c1002t6;
                                        }
                                        c1002t4 = c1002t1;
                                    }
                                    c1002t3 = c1002t6;
                                } else {
                                    if ("_vs".equals(c1002t5.L())) {
                                        R(this.g);
                                        if (o4.n((C1009u1) c1002t5.s(), "_et") == null) {
                                            if (c1002t4 != null || Math.abs(c1002t4.x() - c1002t5.x()) > 1000) {
                                                i19 = i19;
                                                c1002t3 = c1002t5;
                                                i20 = i;
                                            } else {
                                                C1002t1 c1002t8 = (C1002t1) c1002t4.clone();
                                                if (P(c1002t8, c1002t5)) {
                                                    i12 = i19;
                                                    e1.U(i12, c1002t8);
                                                    c1002t3 = null;
                                                    c1002t4 = null;
                                                } else {
                                                    i12 = i19;
                                                    c1002t3 = c1002t5;
                                                    i20 = i;
                                                }
                                                i19 = i12;
                                            }
                                        }
                                    }
                                    i19 = i19;
                                    c1002t3 = c1002t6;
                                }
                                k4Var2 = k4Var;
                                i13 = i2;
                                k4Var2.c.set(i13, (C1009u1) c1002t5.s());
                                i18 = i + 1;
                                e1.G0(c1002t5);
                                i21 = i11;
                            } else {
                                k4Var = k4Var2;
                                i11 = i10;
                            }
                            if ("_e".equals(c1002t5.L())) {
                                R(this.g);
                                if (o4.n((C1009u1) c1002t5.s(), "_fr") != null) {
                                    if (c1002t6 != null) {
                                    }
                                    c1002t4 = c1002t5;
                                    i19 = i;
                                } else {
                                    i19 = i19;
                                }
                                c1002t3 = c1002t6;
                            } else {
                                if ("_vs".equals(c1002t5.L())) {
                                    R(this.g);
                                    if (o4.n((C1009u1) c1002t5.s(), "_et") == null) {
                                        if (c1002t4 != null) {
                                            i19 = i19;
                                            c1002t3 = c1002t5;
                                            i20 = i;
                                        } else {
                                            i19 = i19;
                                            c1002t3 = c1002t5;
                                            i20 = i;
                                        }
                                    }
                                }
                                i19 = i19;
                                c1002t3 = c1002t6;
                            }
                            k4Var2 = k4Var;
                            i13 = i2;
                            k4Var2.c.set(i13, (C1009u1) c1002t5.s());
                            i18 = i + 1;
                            e1.G0(c1002t5);
                            i21 = i11;
                        }
                        int i23 = 0;
                        boolean z3 = false;
                        boolean z8 = false;
                        while (true) {
                            z2 = z3;
                            if (i23 >= c1002t5.v()) {
                                break;
                            }
                            if ("_c".equals(c1002t5.K(i23).C())) {
                                C1030x1 c1030x1 = (C1030x1) c1002t5.K(i23).t();
                                c1030x1.D(1L);
                                c1002t5.H(i23, (C1037y1) c1030x1.s());
                                z8 = z8;
                                z3 = true;
                            } else {
                                boolean z9 = z8;
                                if ("_r".equals(c1002t5.K(i23).C())) {
                                    C1030x1 c1030x2 = (C1030x1) c1002t5.K(i23).t();
                                    c1030x2.D(1L);
                                    c1002t5.H(i23, (C1037y1) c1030x2.s());
                                    z3 = z2;
                                    z8 = true;
                                } else {
                                    z3 = z2;
                                    z8 = z9;
                                }
                            }
                            i23++;
                        }
                        boolean z10 = z8;
                        if (!z2 && z) {
                            b().v().b("Marking event as conversion", this.l.D().d(c1002t5.L()));
                            C1030x1 c1030x1A = C1037y1.A();
                            c1030x1A.F("_c");
                            c1030x1A.D(1L);
                            c1002t5.z(c1030x1A);
                        }
                        if (!z10) {
                            b().v().b("Marking event as real-time", this.l.D().d(c1002t5.L()));
                            C1030x1 c1030x1A2 = C1037y1.A();
                            c1030x1A2.F("_r");
                            c1030x1A2.D(1L);
                            c1002t5.z(c1030x1A2);
                        }
                        C1374l c1374l3 = this.c;
                        R(c1374l3);
                        if (c1374l3.T(F(), k4Var2.a.P1(), false, false, false, false, true).e > U().o(k4Var2.a.P1(), C1366j1.p)) {
                            H(c1002t5, "_r");
                            i4 = i3;
                        } else {
                            i4 = 1;
                        }
                        if (t4.X(c1002t5.L()) && z) {
                            C1374l c1374l4 = this.c;
                            R(c1374l4);
                            i9 = i4;
                            if (c1374l4.T(F(), k4Var2.a.P1(), false, false, true, false, false).c > U().o(k4Var2.a.P1(), C1366j1.o)) {
                                b().w().b("Too many conversions. Not logging as conversion. appId", C1410s1.z(k4Var2.a.P1()));
                                C1030x1 c1030x3 = null;
                                boolean z11 = false;
                                int i24 = -1;
                                for (int i25 = 0; i25 < c1002t5.v(); i25++) {
                                    C1037y1 c1037y1K = c1002t5.K(i25);
                                    C1030x1 c1030x4 = c1030x3;
                                    if ("_c".equals(c1037y1K.C())) {
                                        c1030x3 = (C1030x1) c1037y1K.t();
                                        i24 = i25;
                                    } else if ("_err".equals(c1037y1K.C())) {
                                        c1030x3 = c1030x4;
                                        z11 = true;
                                    } else {
                                        c1030x3 = c1030x4;
                                    }
                                }
                                C1030x1 c1030x5 = c1030x3;
                                if (z11) {
                                    if (c1030x5 != null) {
                                        c1002t5.C(i24);
                                    } else {
                                        c1030x5 = null;
                                        if (c1030x5 != null) {
                                            C1030x1 c1030x6 = (C1030x1) c1030x5.clone();
                                            c1030x6.F("_err");
                                            c1030x6.D(10L);
                                            c1002t5.H(i24, (C1037y1) c1030x6.s());
                                        } else {
                                            b().r().b("Did not find conversion parameter. appId", C1410s1.z(k4Var2.a.P1()));
                                        }
                                    }
                                } else if (c1030x5 != null) {
                                    C1030x1 c1030x7 = (C1030x1) c1030x5.clone();
                                    c1030x7.F("_err");
                                    c1030x7.D(10L);
                                    c1002t5.H(i24, (C1037y1) c1030x7.s());
                                } else {
                                    b().r().b("Did not find conversion parameter. appId", C1410s1.z(k4Var2.a.P1()));
                                }
                            }
                        } else {
                            i9 = i4;
                        }
                        i10 = i9;
                        if (z) {
                            arrayList = new ArrayList(c1002t5.M());
                            i14 = 0;
                            i15 = -1;
                            i16 = -1;
                            while (true) {
                                i11 = i10;
                                k4Var = k4Var2;
                                if (i14 < arrayList.size()) {
                                    break;
                                    break;
                                }
                                if ("value".equals(((C1037y1) arrayList.get(i14)).C())) {
                                    i15 = i14;
                                } else if ("currency".equals(((C1037y1) arrayList.get(i14)).C())) {
                                    i16 = i14;
                                }
                                i14++;
                                i10 = i11;
                                k4Var2 = k4Var;
                            }
                            if (i15 != -1) {
                                if (((C1037y1) arrayList.get(i15)).V()) {
                                }
                                if (i16 == -1) {
                                    strD = ((C1037y1) arrayList.get(i16)).D();
                                    if (strD.length() == 3) {
                                        iCharCount = 0;
                                        while (iCharCount < strD.length()) {
                                            iCodePointAt = strD.codePointAt(iCharCount);
                                            if (Character.isLetter(iCodePointAt)) {
                                                iCharCount += Character.charCount(iCodePointAt);
                                            }
                                        }
                                    }
                                }
                                b().x().a("Value parameter discarded. You must also supply a 3-letter ISO_4217 currency code in the currency parameter.");
                                c1002t5.C(i15);
                                H(c1002t5, "_c");
                                G(c1002t5, 19, "currency");
                                break;
                            }
                            if ("_e".equals(c1002t5.L())) {
                                R(this.g);
                                if (o4.n((C1009u1) c1002t5.s(), "_fr") != null) {
                                    if (c1002t6 != null) {
                                    }
                                    c1002t4 = c1002t5;
                                    i19 = i;
                                } else {
                                    i19 = i19;
                                }
                                c1002t3 = c1002t6;
                            } else {
                                if ("_vs".equals(c1002t5.L())) {
                                    R(this.g);
                                    if (o4.n((C1009u1) c1002t5.s(), "_et") == null) {
                                        if (c1002t4 != null) {
                                            i19 = i19;
                                            c1002t3 = c1002t5;
                                            i20 = i;
                                        } else {
                                            i19 = i19;
                                            c1002t3 = c1002t5;
                                            i20 = i;
                                        }
                                    }
                                }
                                i19 = i19;
                                c1002t3 = c1002t6;
                            }
                            k4Var2 = k4Var;
                            i13 = i2;
                            k4Var2.c.set(i13, (C1009u1) c1002t5.s());
                            i18 = i + 1;
                            e1.G0(c1002t5);
                            i21 = i11;
                        } else {
                            k4Var = k4Var2;
                            i11 = i10;
                        }
                        if ("_e".equals(c1002t5.L())) {
                            R(this.g);
                            if (o4.n((C1009u1) c1002t5.s(), "_fr") != null) {
                                if (c1002t6 != null) {
                                }
                                c1002t4 = c1002t5;
                                i19 = i;
                            } else {
                                i19 = i19;
                            }
                            c1002t3 = c1002t6;
                        } else {
                            if ("_vs".equals(c1002t5.L())) {
                                R(this.g);
                                if (o4.n((C1009u1) c1002t5.s(), "_et") == null) {
                                    if (c1002t4 != null) {
                                        i19 = i19;
                                        c1002t3 = c1002t5;
                                        i20 = i;
                                    } else {
                                        i19 = i19;
                                        c1002t3 = c1002t5;
                                        i20 = i;
                                    }
                                }
                            }
                            i19 = i19;
                            c1002t3 = c1002t6;
                        }
                        k4Var2 = k4Var;
                        i13 = i2;
                        k4Var2.c.set(i13, (C1009u1) c1002t5.s());
                        i18 = i + 1;
                        e1.G0(c1002t5);
                        i21 = i11;
                    }
                    c1002t2 = c1002t4;
                    i17 = i13 + 1;
                    str3 = str2;
                }
                int i26 = i21;
                long j10 = 0;
                long jLongValue = 0;
                int i27 = i;
                int i28 = 0;
                while (i28 < i27) {
                    C1009u1 c1009u1A0 = e1.A0(i28);
                    if ("_e".equals(c1009u1A0.D())) {
                        R(this.g);
                        if (o4.n(c1009u1A0, "_fr") != null) {
                            e1.v(i28);
                            i27--;
                            i28--;
                        } else {
                            R(this.g);
                            c1037y1N = o4.n(c1009u1A0, "_et");
                            if (c1037y1N != null) {
                                if (c1037y1N.V()) {
                                    lValueOf = Long.valueOf(c1037y1N.z());
                                } else {
                                    lValueOf = null;
                                }
                                if (lValueOf != null && lValueOf.longValue() > 0) {
                                    jLongValue += lValueOf.longValue();
                                }
                            }
                        }
                    } else {
                        R(this.g);
                        c1037y1N = o4.n(c1009u1A0, "_et");
                        if (c1037y1N != null) {
                            if (c1037y1N.V()) {
                                lValueOf = Long.valueOf(c1037y1N.z());
                            } else {
                                lValueOf = null;
                            }
                            if (lValueOf != null) {
                                jLongValue += lValueOf.longValue();
                            }
                        }
                    }
                    i28++;
                }
                L(e1, jLongValue, false);
                Iterator it = e1.v0().iterator();
                while (it.hasNext()) {
                    if ("_s".equals(((C1009u1) it.next()).D())) {
                        C1374l c1374l5 = this.c;
                        R(c1374l5);
                        c1374l5.m(e1.s0(), "_se");
                        break;
                    }
                }
                if (o4.w(e1, "_sid") >= 0) {
                    L(e1, jLongValue, true);
                } else {
                    int iW = o4.w(e1, "_se");
                    if (iW >= 0) {
                        e1.w(iW);
                        b().r().b("Session engagement user property is in the bundle without session ID. appId", C1410s1.z(k4Var2.a.P1()));
                    }
                }
                o4 o4Var = this.g;
                R(o4Var);
                o4Var.a.b().v().a("Checking account type status for ad personalization signals");
                Q1 q9 = o4Var.b.a;
                R(q9);
                if (q9.B(e1.s0())) {
                    C1374l c1374l6 = o4Var.b.c;
                    R(c1374l6);
                    C1406r2 c1406r2R = c1374l6.R(e1.s0());
                    if (c1406r2R != null && c1406r2R.I() && o4Var.a.A().s()) {
                        o4Var.a.b().q().a("Turning off ad personalization due to account type");
                        com.google.android.gms.internal.measurement.N1 n1Z = com.google.android.gms.internal.measurement.O1.z();
                        n1Z.A("_npa");
                        n1Z.B(o4Var.a.A().o());
                        n1Z.z(1L);
                        com.google.android.gms.internal.measurement.O1 o1 = (com.google.android.gms.internal.measurement.O1) n1Z.s();
                        int i29 = 0;
                        while (true) {
                            if (i29 >= e1.x0()) {
                                e1.I0(o1);
                                break;
                            }
                            if ("_npa".equals(e1.r0(i29).B())) {
                                e1.p0(i29, o1);
                                break;
                            }
                            i29++;
                        }
                    }
                }
                e1.l0(Long.MAX_VALUE);
                e1.N(Long.MIN_VALUE);
                for (int i30 = 0; i30 < e1.c0(); i30++) {
                    C1009u1 c1009u1A1 = e1.A0(i30);
                    if (c1009u1A1.z() < e1.z0()) {
                        e1.l0(c1009u1A1.z());
                    }
                    if (c1009u1A1.z() > e1.y0()) {
                        e1.N(c1009u1A1.z());
                    }
                }
                e1.V0();
                e1.K0();
                C1319b c1319b = this.f;
                R(c1319b);
                e1.B0(c1319b.m(e1.s0(), e1.v0(), e1.w0(), Long.valueOf(e1.z0()), Long.valueOf(e1.y0())));
                if (U().F(k4Var2.a.P1())) {
                    HashMap map = new HashMap();
                    ArrayList arrayList2 = new ArrayList();
                    SecureRandom secureRandomU = h0().u();
                    int i31 = 0;
                    while (i31 < e1.c0()) {
                        C1002t1 c1002t9 = (C1002t1) e1.A0(i31).t();
                        if (c1002t9.L().equals("_ep")) {
                            R(this.g);
                            String str5 = (String) o4.o((C1009u1) c1002t9.s(), "_en");
                            r rVarV = (r) map.get(str5);
                            if (rVarV == null) {
                                C1374l c1374l7 = this.c;
                                R(c1374l7);
                                rVarV = c1374l7.V(k4Var2.a.P1(), (String) C0819m.l(str5));
                                if (rVarV != null) {
                                    map.put(str5, rVarV);
                                }
                            }
                            if (rVarV != null && rVarV.i == null) {
                                Long l = rVarV.j;
                                if (l != null && l.longValue() > 1) {
                                    R(this.g);
                                    o4.P(c1002t9, "_sr", rVarV.j);
                                }
                                Boolean bool = rVarV.k;
                                if (bool != null && bool.booleanValue()) {
                                    R(this.g);
                                    o4.P(c1002t9, "_efs", 1L);
                                }
                                arrayList2.add((C1009u1) c1002t9.s());
                            }
                            e1.U(i31, c1002t9);
                            j4 = j10;
                        } else {
                            Q1 q10 = this.a;
                            R(q10);
                            String strP1 = k4Var2.a.P1();
                            String strE = q10.e(strP1, "measurement.account.time_zone_offset_minutes");
                            if (TextUtils.isEmpty(strE)) {
                                j3 = j10;
                            } else {
                                try {
                                    j3 = Long.parseLong(strE);
                                } catch (NumberFormatException e) {
                                    q10.a.b().w().c("Unable to parse timezone offset. appId", C1410s1.z(strP1), e);
                                    j3 = j10;
                                }
                            }
                            long j11 = j10;
                            long jS0 = h0().s0(c1002t9.x(), j3);
                            C1009u1 c1009u1 = (C1009u1) c1002t9.s();
                            j4 = j11;
                            Long l2 = 1L;
                            if (TextUtils.isEmpty("_dbg")) {
                                j9 = j3;
                                Q1 q11 = this.a;
                                R(q11);
                                iR = q11.r(k4Var2.a.P1(), c1002t9.L());
                            } else {
                                Iterator it2 = c1009u1.E().iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        C1037y1 c1037y1 = (C1037y1) it2.next();
                                        j9 = j3;
                                        if (!"_dbg".equals(c1037y1.C())) {
                                            j3 = j9;
                                        } else if (l2.equals(Long.valueOf(c1037y1.z()))) {
                                            iR = 1;
                                        } else {
                                            Q1 q12 = this.a;
                                            R(q12);
                                            iR = q12.r(k4Var2.a.P1(), c1002t9.L());
                                        }
                                    } else {
                                        j9 = j3;
                                        Q1 q13 = this.a;
                                        R(q13);
                                        iR = q13.r(k4Var2.a.P1(), c1002t9.L());
                                    }
                                }
                            }
                            if (iR <= 0) {
                                b().w().c("Sample rate must be positive. event, rate", c1002t9.L(), Integer.valueOf(iR));
                                arrayList2.add((C1009u1) c1002t9.s());
                                e1.U(i31, c1002t9);
                            } else {
                                r rVarA = (r) map.get(c1002t9.L());
                                if (rVarA == null) {
                                    C1374l c1374l8 = this.c;
                                    R(c1374l8);
                                    rVarA = c1374l8.V(k4Var2.a.P1(), c1002t9.L());
                                    if (rVarA == null) {
                                        b().w().c("Event being bundled has no eventAggregate. appId, eventName", k4Var2.a.P1(), c1002t9.L());
                                        rVarA = new r(k4Var2.a.P1(), c1002t9.L(), 1L, 1L, 1L, c1002t9.x(), 0L, null, null, null, null);
                                    }
                                }
                                R(this.g);
                                Long l3 = (Long) o4.o((C1009u1) c1002t9.s(), "_eid");
                                boolean z12 = l3 != null;
                                if (iR == 1) {
                                    arrayList2.add((C1009u1) c1002t9.s());
                                    if (z12 && (rVarA.i != null || rVarA.j != null || rVarA.k != null)) {
                                        map.put(c1002t9.L(), rVarA.a(null, null, null));
                                    }
                                    e1.U(i31, c1002t9);
                                } else {
                                    if (secureRandomU.nextInt(iR) == 0) {
                                        R(this.g);
                                        Long lValueOf2 = Long.valueOf(iR);
                                        o4.P(c1002t9, "_sr", lValueOf2);
                                        arrayList2.add((C1009u1) c1002t9.s());
                                        if (z12) {
                                            rVarA = rVarA.a(null, lValueOf2, null);
                                        }
                                        map.put(c1002t9.L(), rVarA.b(c1002t9.x(), jS0));
                                        secureRandomU = secureRandomU;
                                        k4Var2 = k4Var2;
                                    } else {
                                        Long l4 = rVarA.h;
                                        if ((l4 != null ? l4.longValue() : h0().s0(c1002t9.w(), j9)) != jS0) {
                                            R(this.g);
                                            o4.P(c1002t9, "_efs", 1L);
                                            R(this.g);
                                            Long lValueOf3 = Long.valueOf(iR);
                                            o4.P(c1002t9, "_sr", lValueOf3);
                                            arrayList2.add((C1009u1) c1002t9.s());
                                            if (z12) {
                                                rVarA = rVarA.a(null, lValueOf3, Boolean.TRUE);
                                            }
                                            map.put(c1002t9.L(), rVarA.b(c1002t9.x(), jS0));
                                        } else if (z12) {
                                            map.put(c1002t9.L(), rVarA.a(l3, null, null));
                                        }
                                        e1 = e1;
                                    }
                                    e1.U(i31, c1002t9);
                                }
                                i31++;
                                secureRandomU = secureRandomU;
                                j10 = j4;
                                k4Var2 = k4Var2;
                            }
                        }
                        k4Var2 = k4Var2;
                        i31++;
                        secureRandomU = secureRandomU;
                        j10 = j4;
                        k4Var2 = k4Var2;
                    }
                    j2 = j10;
                    k4 k4Var3 = k4Var2;
                    if (arrayList2.size() < e1.c0()) {
                        e1.N0();
                        e1.C0(arrayList2);
                    }
                    for (Map.Entry entry : map.entrySet()) {
                        C1374l c1374l9 = this.c;
                        R(c1374l9);
                        c1374l9.q((r) entry.getValue());
                    }
                    k4Var2 = k4Var3;
                } else {
                    j2 = 0;
                }
                String strP2 = k4Var2.a.P1();
                C1374l c1374l10 = this.c;
                R(c1374l10);
                C1406r2 c1406r2R2 = c1374l10.R(strP2);
                if (c1406r2R2 == null) {
                    b().r().b("Bundling raw events w/o app info. appId", C1410s1.z(k4Var2.a.P1()));
                } else if (e1.c0() > 0) {
                    long jX = c1406r2R2.X();
                    if (jX != j2) {
                        e1.e0(jX);
                    } else {
                        e1.R0();
                    }
                    long jZ = c1406r2R2.Z();
                    if (jZ != j2) {
                        jX = jZ;
                    }
                    if (jX != j2) {
                        e1.f0(jX);
                    } else {
                        e1.S0();
                    }
                    c1406r2R2.e();
                    e1.D((int) c1406r2R2.Y());
                    c1406r2R2.C(e1.z0());
                    c1406r2R2.z(e1.y0());
                    String strC0 = c1406r2R2.c0();
                    if (strC0 != null) {
                        e1.Y(strC0);
                    } else {
                        e1.O0();
                    }
                    C1374l c1374l11 = this.c;
                    R(c1374l11);
                    c1374l11.p(c1406r2R2);
                }
                if (e1.c0() > 0) {
                    this.l.d();
                    Q1 q14 = this.a;
                    R(q14);
                    C0906g1 c0906g1T = q14.t(k4Var2.a.P1());
                    if (c0906g1T != null && c0906g1T.N()) {
                        e1.H(c0906g1T.y());
                    } else if (k4Var2.a.B().isEmpty()) {
                        e1.H(-1L);
                    } else {
                        b().w().b("Did not find measurement config or missing version info. appId", C1410s1.z(k4Var2.a.P1()));
                    }
                    C1374l c1374l12 = this.c;
                    R(c1374l12);
                    com.google.android.gms.internal.measurement.F1 f1 = (com.google.android.gms.internal.measurement.F1) e1.s();
                    c1374l12.h();
                    c1374l12.i();
                    C0819m.l(f1);
                    C0819m.f(f1.P1());
                    C0819m.p(f1.i1());
                    c1374l12.h0();
                    long jA = c1374l12.a.c().a();
                    long jD1 = f1.D1();
                    c1374l12.a.z();
                    if (jD1 >= jA - C1354h.i()) {
                        long jD2 = f1.D1();
                        c1374l12.a.z();
                        if (jD2 > C1354h.i() + jA) {
                            c1374l12.a.b().w().d("Storing bundle outside of the max uploading time span. appId, now, timestamp", C1410s1.z(f1.P1()), Long.valueOf(jA), Long.valueOf(f1.D1()));
                        }
                    } else {
                        c1374l12.a.b().w().d("Storing bundle outside of the max uploading time span. appId, now, timestamp", C1410s1.z(f1.P1()), Long.valueOf(jA), Long.valueOf(f1.D1()));
                    }
                    byte[] bArrI = f1.i();
                    try {
                        o4 o4Var2 = c1374l12.b.g;
                        R(o4Var2);
                        byte[] bArrO = o4Var2.O(bArrI);
                        c1374l12.a.b().v().b("Saving bundle, size", Integer.valueOf(bArrO.length));
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("app_id", f1.P1());
                        contentValues.put("bundle_end_timestamp", Long.valueOf(f1.D1()));
                        contentValues.put("data", bArrO);
                        contentValues.put("has_realtime", Integer.valueOf(i26));
                        if (f1.o1()) {
                            contentValues.put("retry_count", Integer.valueOf(f1.x1()));
                        }
                        try {
                            if (c1374l12.P().insert("queue", null, contentValues) == -1) {
                                c1374l12.a.b().r().b("Failed to insert bundle (got -1). appId", C1410s1.z(f1.P1()));
                            }
                        } catch (SQLiteException e2) {
                            c1374l12.a.b().r().c("Error storing bundle. appId", C1410s1.z(f1.P1()), e2);
                        }
                    } catch (IOException e3) {
                        c1374l12.a.b().r().c("Data loss. Failed to serialize bundle. appId", C1410s1.z(f1.P1()), e3);
                    }
                }
                C1374l c1374l13 = this.c;
                R(c1374l13);
                List list2 = k4Var2.b;
                C0819m.l(list2);
                c1374l13.h();
                c1374l13.i();
                StringBuilder sb = new StringBuilder("rowid in (");
                for (int i32 = 0; i32 < list2.size(); i32++) {
                    if (i32 != 0) {
                        sb.append(",");
                    }
                    sb.append(((Long) list2.get(i32)).longValue());
                }
                sb.append(")");
                int iDelete = c1374l13.P().delete("raw_events", sb.toString(), null);
                if (iDelete != list2.size()) {
                    c1374l13.a.b().r().c("Deleted fewer rows from raw events table than expected", Integer.valueOf(iDelete), Integer.valueOf(list2.size()));
                }
                C1374l c1374l14 = this.c;
                R(c1374l14);
                try {
                    c1374l14.P().execSQL("delete from raw_events_metadata where app_id=? and metadata_fingerprint not in (select distinct metadata_fingerprint from raw_events where app_id=?)", new String[]{strP2, strP2});
                } catch (SQLiteException e4) {
                    c1374l14.a.b().r().c("Failed to remove unused event metadata. appId", C1410s1.z(strP2), e4);
                }
                C1374l c1374l15 = this.c;
                R(c1374l15);
                c1374l15.o();
                C1374l c1374l16 = this.c;
                R(c1374l16);
                c1374l16.f0();
                return true;
            }
            C1374l c1374l17 = this.c;
            R(c1374l17);
            c1374l17.o();
            C1374l c1374l18 = this.c;
            R(c1374l18);
            c1374l18.f0();
            return false;
        } catch (Throwable th) {
            C1374l c1374l19 = this.c;
            R(c1374l19);
            c1374l19.f0();
            throw th;
        }
    }

    private final boolean O() {
        a().h();
        g();
        C1374l c1374l = this.c;
        R(c1374l);
        if (c1374l.r()) {
            return true;
        }
        C1374l c1374l2 = this.c;
        R(c1374l2);
        return !TextUtils.isEmpty(c1374l2.Z());
    }

    private final boolean P(C1002t1 c1002t1, C1002t1 c1002t2) {
        C0819m.a("_e".equals(c1002t1.L()));
        R(this.g);
        C1037y1 c1037y1N = o4.n((C1009u1) c1002t1.s(), "_sc");
        String strD = c1037y1N == null ? null : c1037y1N.D();
        R(this.g);
        C1037y1 c1037y1N2 = o4.n((C1009u1) c1002t2.s(), "_pc");
        String strD2 = c1037y1N2 != null ? c1037y1N2.D() : null;
        if (strD2 == null || !strD2.equals(strD)) {
            return false;
        }
        C0819m.a("_e".equals(c1002t1.L()));
        R(this.g);
        C1037y1 c1037y1N3 = o4.n((C1009u1) c1002t1.s(), "_et");
        if (c1037y1N3 == null || !c1037y1N3.V() || c1037y1N3.z() <= 0) {
            return true;
        }
        long jZ = c1037y1N3.z();
        R(this.g);
        C1037y1 c1037y1N4 = o4.n((C1009u1) c1002t2.s(), "_et");
        if (c1037y1N4 != null && c1037y1N4.z() > 0) {
            jZ += c1037y1N4.z();
        }
        R(this.g);
        o4.P(c1002t2, "_et", Long.valueOf(jZ));
        R(this.g);
        o4.P(c1002t1, "_fr", 1L);
        return true;
    }

    private static final boolean Q(y4 y4Var) {
        return (TextUtils.isEmpty(y4Var.b) && TextUtils.isEmpty(y4Var.q)) ? false : true;
    }

    private static final AbstractC1324b4 R(AbstractC1324b4 abstractC1324b4) {
        if (abstractC1324b4 == null) {
            throw new IllegalStateException("Upload Component not created");
        }
        if (abstractC1324b4.k()) {
            return abstractC1324b4;
        }
        throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(abstractC1324b4.getClass())));
    }

    public static m4 f0(Context context) {
        C0819m.l(context);
        C0819m.l(context.getApplicationContext());
        if (F == null) {
            synchronized (m4.class) {
                try {
                    if (F == null) {
                        F = new m4((n4) C0819m.l(new n4(context)), null);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return F;
    }

    static /* bridge */ /* synthetic */ void k0(m4 m4Var, n4 n4Var) {
        m4Var.a().h();
        m4Var.k = new J1(m4Var);
        C1374l c1374l = new C1374l(m4Var);
        c1374l.j();
        m4Var.c = c1374l;
        m4Var.U().z((InterfaceC1349g) C0819m.l(m4Var.a));
        J3 j3 = new J3(m4Var);
        j3.j();
        m4Var.i = j3;
        C1319b c1319b = new C1319b(m4Var);
        c1319b.j();
        m4Var.f = c1319b;
        Y2 y2 = new Y2(m4Var);
        y2.j();
        m4Var.h = y2;
        Z3 z3 = new Z3(m4Var);
        z3.j();
        m4Var.e = z3;
        m4Var.d = new A1(m4Var);
        if (m4Var.q != m4Var.r) {
            m4Var.b().r().c("Not all upload components initialized", Integer.valueOf(m4Var.q), Integer.valueOf(m4Var.r));
        }
        m4Var.m = true;
    }

    final void A(String str, C0755b c0755b) {
        a().h();
        g();
        this.A.put(str, c0755b);
        C1374l c1374l = this.c;
        R(c1374l);
        C0819m.l(str);
        C0819m.l(c0755b);
        c1374l.h();
        c1374l.i();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("consent_state", c0755b.h());
        try {
            if (c1374l.P().insertWithOnConflict("consent_settings", null, contentValues, 5) == -1) {
                c1374l.a.b().r().b("Failed to insert/update consent setting (got -1). appId", C1410s1.z(str));
            }
        } catch (SQLiteException e) {
            c1374l.a.b().r().c("Error storing consent setting. appId, error", C1410s1.z(str), e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00df  */
    /* JADX WARN: Code duplicated, block: B:43:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:44:0x010f  */
    final void B(p4 p4Var, y4 y4Var) {
        r rVarV;
        long jLongValue;
        a().h();
        g();
        if (Q(y4Var)) {
            if (!y4Var.h) {
                S(y4Var);
                return;
            }
            int iN0 = h0().n0(p4Var.b);
            int length = 0;
            if (iN0 != 0) {
                t4 t4VarH0 = h0();
                String str = p4Var.b;
                U();
                String strR = t4VarH0.r(str, 24, true);
                String str2 = p4Var.b;
                h0().B(this.E, y4Var.a, iN0, "_ev", strR, str2 != null ? str2.length() : 0);
                return;
            }
            int iJ0 = h0().j0(p4Var.b, p4Var.zza());
            if (iJ0 != 0) {
                t4 t4VarH1 = h0();
                String str3 = p4Var.b;
                U();
                String strR2 = t4VarH1.r(str3, 24, true);
                Object objZza = p4Var.zza();
                if (objZza != null && ((objZza instanceof String) || (objZza instanceof CharSequence))) {
                    length = objZza.toString().length();
                }
                h0().B(this.E, y4Var.a, iJ0, "_ev", strR2, length);
                return;
            }
            Object objP = h0().p(p4Var.b, p4Var.zza());
            if (objP == null) {
                return;
            }
            if ("_sid".equals(p4Var.b)) {
                long j = p4Var.c;
                String str4 = p4Var.f;
                String str5 = (String) C0819m.l(y4Var.a);
                C1374l c1374l = this.c;
                R(c1374l);
                r4 r4VarX = c1374l.X(str5, "_sno");
                if (r4VarX != null) {
                    Object obj = r4VarX.e;
                    if (obj instanceof Long) {
                        jLongValue = ((Long) obj).longValue();
                    } else {
                        if (r4VarX != null) {
                            b().w().b("Retrieved last session number from database does not contain a valid (long) value", r4VarX.e);
                        }
                        C1374l c1374l2 = this.c;
                        R(c1374l2);
                        rVarV = c1374l2.V(str5, "_s");
                        if (rVarV != null) {
                            jLongValue = rVarV.c;
                            b().v().b("Backfill the session number. Last used session number", Long.valueOf(jLongValue));
                        } else {
                            jLongValue = 0;
                        }
                    }
                } else {
                    if (r4VarX != null) {
                        b().w().b("Retrieved last session number from database does not contain a valid (long) value", r4VarX.e);
                    }
                    C1374l c1374l3 = this.c;
                    R(c1374l3);
                    rVarV = c1374l3.V(str5, "_s");
                    if (rVarV != null) {
                        jLongValue = rVarV.c;
                        b().v().b("Backfill the session number. Last used session number", Long.valueOf(jLongValue));
                    } else {
                        jLongValue = 0;
                    }
                }
                B(new p4("_sno", j, Long.valueOf(jLongValue + 1), str4), y4Var);
            }
            r4 r4Var = new r4((String) C0819m.l(y4Var.a), (String) C0819m.l(p4Var.f), p4Var.b, p4Var.c, objP);
            b().v().c("Setting user property", this.l.D().f(r4Var.c), objP);
            C1374l c1374l4 = this.c;
            R(c1374l4);
            c1374l4.e0();
            try {
                if ("_id".equals(r4Var.c)) {
                    C1374l c1374l5 = this.c;
                    R(c1374l5);
                    r4 r4VarX2 = c1374l5.X(y4Var.a, "_id");
                    if (r4VarX2 != null && !r4Var.e.equals(r4VarX2.e)) {
                        C1374l c1374l6 = this.c;
                        R(c1374l6);
                        c1374l6.m(y4Var.a, "_lair");
                    }
                }
                S(y4Var);
                C1374l c1374l7 = this.c;
                R(c1374l7);
                boolean zX = c1374l7.x(r4Var);
                C1374l c1374l8 = this.c;
                R(c1374l8);
                c1374l8.o();
                if (!zX) {
                    b().r().c("Too many unique user properties are set. Ignoring user property", this.l.D().f(r4Var.c), r4Var.e);
                    h0().B(this.E, y4Var.a, 9, null, null, 0);
                }
            } finally {
                C1374l c1374l9 = this.c;
                R(c1374l9);
                c1374l9.f0();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x020c A[Catch: all -> 0x01a3, SQLiteException -> 0x01f9, TryCatch #1 {all -> 0x01a3, blocks: (B:77:0x0194, B:79:0x019a, B:87:0x01af, B:88:0x01b5, B:89:0x01b9, B:91:0x01bf, B:92:0x01c6, B:93:0x01db, B:95:0x01e1, B:96:0x01eb, B:98:0x01f1, B:104:0x01fb, B:106:0x0206, B:108:0x020c, B:109:0x0213, B:112:0x022a), top: B:262:0x0194 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x0242  */
    /* JADX WARN: Code duplicated, block: B:135:0x0283 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:152:0x02bf A[Catch: all -> 0x0293, TRY_ENTER, TryCatch #16 {all -> 0x0293, blocks: (B:3:0x0010, B:11:0x0038, B:15:0x004e, B:20:0x005c, B:24:0x0077, B:28:0x0095, B:34:0x00bd, B:38:0x00e0, B:40:0x00f1, B:67:0x013a, B:71:0x0162, B:75:0x016a, B:153:0x02c2, B:155:0x02c8, B:157:0x02d4, B:158:0x02d8, B:160:0x02de, B:162:0x02f2, B:166:0x02fb, B:168:0x0301, B:174:0x0326, B:171:0x0316, B:173:0x0320, B:175:0x0329, B:177:0x0344, B:181:0x0354, B:183:0x0379, B:185:0x03b1, B:187:0x03b6, B:189:0x03be, B:190:0x03c1, B:192:0x03c6, B:193:0x03c9, B:195:0x03d5, B:196:0x03eb, B:197:0x03f1, B:199:0x0400, B:201:0x0412, B:203:0x0434, B:205:0x0445, B:208:0x048d, B:210:0x049f, B:212:0x04b4, B:214:0x04bf, B:215:0x04c8, B:211:0x04ad, B:217:0x050c, B:206:0x047a, B:207:0x0484, B:138:0x028e, B:221:0x0522, B:222:0x0525, B:152:0x02bf, B:223:0x0526, B:228:0x0563, B:248:0x0590, B:250:0x0596, B:252:0x05a1, B:236:0x0571, B:256:0x05ac, B:257:0x05af), top: B:276:0x0010, inners: #9 }] */
    /* JADX WARN: Code duplicated, block: B:155:0x02c8 A[Catch: all -> 0x0293, TryCatch #16 {all -> 0x0293, blocks: (B:3:0x0010, B:11:0x0038, B:15:0x004e, B:20:0x005c, B:24:0x0077, B:28:0x0095, B:34:0x00bd, B:38:0x00e0, B:40:0x00f1, B:67:0x013a, B:71:0x0162, B:75:0x016a, B:153:0x02c2, B:155:0x02c8, B:157:0x02d4, B:158:0x02d8, B:160:0x02de, B:162:0x02f2, B:166:0x02fb, B:168:0x0301, B:174:0x0326, B:171:0x0316, B:173:0x0320, B:175:0x0329, B:177:0x0344, B:181:0x0354, B:183:0x0379, B:185:0x03b1, B:187:0x03b6, B:189:0x03be, B:190:0x03c1, B:192:0x03c6, B:193:0x03c9, B:195:0x03d5, B:196:0x03eb, B:197:0x03f1, B:199:0x0400, B:201:0x0412, B:203:0x0434, B:205:0x0445, B:208:0x048d, B:210:0x049f, B:212:0x04b4, B:214:0x04bf, B:215:0x04c8, B:211:0x04ad, B:217:0x050c, B:206:0x047a, B:207:0x0484, B:138:0x028e, B:221:0x0522, B:222:0x0525, B:152:0x02bf, B:223:0x0526, B:228:0x0563, B:248:0x0590, B:250:0x0596, B:252:0x05a1, B:236:0x0571, B:256:0x05ac, B:257:0x05af), top: B:276:0x0010, inners: #9 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x02d4 A[Catch: all -> 0x0293, TryCatch #16 {all -> 0x0293, blocks: (B:3:0x0010, B:11:0x0038, B:15:0x004e, B:20:0x005c, B:24:0x0077, B:28:0x0095, B:34:0x00bd, B:38:0x00e0, B:40:0x00f1, B:67:0x013a, B:71:0x0162, B:75:0x016a, B:153:0x02c2, B:155:0x02c8, B:157:0x02d4, B:158:0x02d8, B:160:0x02de, B:162:0x02f2, B:166:0x02fb, B:168:0x0301, B:174:0x0326, B:171:0x0316, B:173:0x0320, B:175:0x0329, B:177:0x0344, B:181:0x0354, B:183:0x0379, B:185:0x03b1, B:187:0x03b6, B:189:0x03be, B:190:0x03c1, B:192:0x03c6, B:193:0x03c9, B:195:0x03d5, B:196:0x03eb, B:197:0x03f1, B:199:0x0400, B:201:0x0412, B:203:0x0434, B:205:0x0445, B:208:0x048d, B:210:0x049f, B:212:0x04b4, B:214:0x04bf, B:215:0x04c8, B:211:0x04ad, B:217:0x050c, B:206:0x047a, B:207:0x0484, B:138:0x028e, B:221:0x0522, B:222:0x0525, B:152:0x02bf, B:223:0x0526, B:228:0x0563, B:248:0x0590, B:250:0x0596, B:252:0x05a1, B:236:0x0571, B:256:0x05ac, B:257:0x05af), top: B:276:0x0010, inners: #9 }] */
    /* JADX WARN: Code duplicated, block: B:160:0x02de A[Catch: all -> 0x0293, TryCatch #16 {all -> 0x0293, blocks: (B:3:0x0010, B:11:0x0038, B:15:0x004e, B:20:0x005c, B:24:0x0077, B:28:0x0095, B:34:0x00bd, B:38:0x00e0, B:40:0x00f1, B:67:0x013a, B:71:0x0162, B:75:0x016a, B:153:0x02c2, B:155:0x02c8, B:157:0x02d4, B:158:0x02d8, B:160:0x02de, B:162:0x02f2, B:166:0x02fb, B:168:0x0301, B:174:0x0326, B:171:0x0316, B:173:0x0320, B:175:0x0329, B:177:0x0344, B:181:0x0354, B:183:0x0379, B:185:0x03b1, B:187:0x03b6, B:189:0x03be, B:190:0x03c1, B:192:0x03c6, B:193:0x03c9, B:195:0x03d5, B:196:0x03eb, B:197:0x03f1, B:199:0x0400, B:201:0x0412, B:203:0x0434, B:205:0x0445, B:208:0x048d, B:210:0x049f, B:212:0x04b4, B:214:0x04bf, B:215:0x04c8, B:211:0x04ad, B:217:0x050c, B:206:0x047a, B:207:0x0484, B:138:0x028e, B:221:0x0522, B:222:0x0525, B:152:0x02bf, B:223:0x0526, B:228:0x0563, B:248:0x0590, B:250:0x0596, B:252:0x05a1, B:236:0x0571, B:256:0x05ac, B:257:0x05af), top: B:276:0x0010, inners: #9 }] */
    /* JADX WARN: Code duplicated, block: B:165:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:168:0x0301 A[Catch: all -> 0x0293, TryCatch #16 {all -> 0x0293, blocks: (B:3:0x0010, B:11:0x0038, B:15:0x004e, B:20:0x005c, B:24:0x0077, B:28:0x0095, B:34:0x00bd, B:38:0x00e0, B:40:0x00f1, B:67:0x013a, B:71:0x0162, B:75:0x016a, B:153:0x02c2, B:155:0x02c8, B:157:0x02d4, B:158:0x02d8, B:160:0x02de, B:162:0x02f2, B:166:0x02fb, B:168:0x0301, B:174:0x0326, B:171:0x0316, B:173:0x0320, B:175:0x0329, B:177:0x0344, B:181:0x0354, B:183:0x0379, B:185:0x03b1, B:187:0x03b6, B:189:0x03be, B:190:0x03c1, B:192:0x03c6, B:193:0x03c9, B:195:0x03d5, B:196:0x03eb, B:197:0x03f1, B:199:0x0400, B:201:0x0412, B:203:0x0434, B:205:0x0445, B:208:0x048d, B:210:0x049f, B:212:0x04b4, B:214:0x04bf, B:215:0x04c8, B:211:0x04ad, B:217:0x050c, B:206:0x047a, B:207:0x0484, B:138:0x028e, B:221:0x0522, B:222:0x0525, B:152:0x02bf, B:223:0x0526, B:228:0x0563, B:248:0x0590, B:250:0x0596, B:252:0x05a1, B:236:0x0571, B:256:0x05ac, B:257:0x05af), top: B:276:0x0010, inners: #9 }] */
    /* JADX WARN: Code duplicated, block: B:170:0x0315 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:171:0x0316 A[Catch: all -> 0x0293, TryCatch #16 {all -> 0x0293, blocks: (B:3:0x0010, B:11:0x0038, B:15:0x004e, B:20:0x005c, B:24:0x0077, B:28:0x0095, B:34:0x00bd, B:38:0x00e0, B:40:0x00f1, B:67:0x013a, B:71:0x0162, B:75:0x016a, B:153:0x02c2, B:155:0x02c8, B:157:0x02d4, B:158:0x02d8, B:160:0x02de, B:162:0x02f2, B:166:0x02fb, B:168:0x0301, B:174:0x0326, B:171:0x0316, B:173:0x0320, B:175:0x0329, B:177:0x0344, B:181:0x0354, B:183:0x0379, B:185:0x03b1, B:187:0x03b6, B:189:0x03be, B:190:0x03c1, B:192:0x03c6, B:193:0x03c9, B:195:0x03d5, B:196:0x03eb, B:197:0x03f1, B:199:0x0400, B:201:0x0412, B:203:0x0434, B:205:0x0445, B:208:0x048d, B:210:0x049f, B:212:0x04b4, B:214:0x04bf, B:215:0x04c8, B:211:0x04ad, B:217:0x050c, B:206:0x047a, B:207:0x0484, B:138:0x028e, B:221:0x0522, B:222:0x0525, B:152:0x02bf, B:223:0x0526, B:228:0x0563, B:248:0x0590, B:250:0x0596, B:252:0x05a1, B:236:0x0571, B:256:0x05ac, B:257:0x05af), top: B:276:0x0010, inners: #9 }] */
    /* JADX WARN: Code duplicated, block: B:177:0x0344 A[Catch: all -> 0x0293, TryCatch #16 {all -> 0x0293, blocks: (B:3:0x0010, B:11:0x0038, B:15:0x004e, B:20:0x005c, B:24:0x0077, B:28:0x0095, B:34:0x00bd, B:38:0x00e0, B:40:0x00f1, B:67:0x013a, B:71:0x0162, B:75:0x016a, B:153:0x02c2, B:155:0x02c8, B:157:0x02d4, B:158:0x02d8, B:160:0x02de, B:162:0x02f2, B:166:0x02fb, B:168:0x0301, B:174:0x0326, B:171:0x0316, B:173:0x0320, B:175:0x0329, B:177:0x0344, B:181:0x0354, B:183:0x0379, B:185:0x03b1, B:187:0x03b6, B:189:0x03be, B:190:0x03c1, B:192:0x03c6, B:193:0x03c9, B:195:0x03d5, B:196:0x03eb, B:197:0x03f1, B:199:0x0400, B:201:0x0412, B:203:0x0434, B:205:0x0445, B:208:0x048d, B:210:0x049f, B:212:0x04b4, B:214:0x04bf, B:215:0x04c8, B:211:0x04ad, B:217:0x050c, B:206:0x047a, B:207:0x0484, B:138:0x028e, B:221:0x0522, B:222:0x0525, B:152:0x02bf, B:223:0x0526, B:228:0x0563, B:248:0x0590, B:250:0x0596, B:252:0x05a1, B:236:0x0571, B:256:0x05ac, B:257:0x05af), top: B:276:0x0010, inners: #9 }] */
    /* JADX WARN: Code duplicated, block: B:180:0x0353  */
    /* JADX WARN: Code duplicated, block: B:183:0x0379 A[Catch: all -> 0x0293, TryCatch #16 {all -> 0x0293, blocks: (B:3:0x0010, B:11:0x0038, B:15:0x004e, B:20:0x005c, B:24:0x0077, B:28:0x0095, B:34:0x00bd, B:38:0x00e0, B:40:0x00f1, B:67:0x013a, B:71:0x0162, B:75:0x016a, B:153:0x02c2, B:155:0x02c8, B:157:0x02d4, B:158:0x02d8, B:160:0x02de, B:162:0x02f2, B:166:0x02fb, B:168:0x0301, B:174:0x0326, B:171:0x0316, B:173:0x0320, B:175:0x0329, B:177:0x0344, B:181:0x0354, B:183:0x0379, B:185:0x03b1, B:187:0x03b6, B:189:0x03be, B:190:0x03c1, B:192:0x03c6, B:193:0x03c9, B:195:0x03d5, B:196:0x03eb, B:197:0x03f1, B:199:0x0400, B:201:0x0412, B:203:0x0434, B:205:0x0445, B:208:0x048d, B:210:0x049f, B:212:0x04b4, B:214:0x04bf, B:215:0x04c8, B:211:0x04ad, B:217:0x050c, B:206:0x047a, B:207:0x0484, B:138:0x028e, B:221:0x0522, B:222:0x0525, B:152:0x02bf, B:223:0x0526, B:228:0x0563, B:248:0x0590, B:250:0x0596, B:252:0x05a1, B:236:0x0571, B:256:0x05ac, B:257:0x05af), top: B:276:0x0010, inners: #9 }] */
    /* JADX WARN: Code duplicated, block: B:185:0x03b1 A[Catch: all -> 0x0293, TryCatch #16 {all -> 0x0293, blocks: (B:3:0x0010, B:11:0x0038, B:15:0x004e, B:20:0x005c, B:24:0x0077, B:28:0x0095, B:34:0x00bd, B:38:0x00e0, B:40:0x00f1, B:67:0x013a, B:71:0x0162, B:75:0x016a, B:153:0x02c2, B:155:0x02c8, B:157:0x02d4, B:158:0x02d8, B:160:0x02de, B:162:0x02f2, B:166:0x02fb, B:168:0x0301, B:174:0x0326, B:171:0x0316, B:173:0x0320, B:175:0x0329, B:177:0x0344, B:181:0x0354, B:183:0x0379, B:185:0x03b1, B:187:0x03b6, B:189:0x03be, B:190:0x03c1, B:192:0x03c6, B:193:0x03c9, B:195:0x03d5, B:196:0x03eb, B:197:0x03f1, B:199:0x0400, B:201:0x0412, B:203:0x0434, B:205:0x0445, B:208:0x048d, B:210:0x049f, B:212:0x04b4, B:214:0x04bf, B:215:0x04c8, B:211:0x04ad, B:217:0x050c, B:206:0x047a, B:207:0x0484, B:138:0x028e, B:221:0x0522, B:222:0x0525, B:152:0x02bf, B:223:0x0526, B:228:0x0563, B:248:0x0590, B:250:0x0596, B:252:0x05a1, B:236:0x0571, B:256:0x05ac, B:257:0x05af), top: B:276:0x0010, inners: #9 }] */
    /* JADX WARN: Code duplicated, block: B:187:0x03b6 A[Catch: all -> 0x0293, TryCatch #16 {all -> 0x0293, blocks: (B:3:0x0010, B:11:0x0038, B:15:0x004e, B:20:0x005c, B:24:0x0077, B:28:0x0095, B:34:0x00bd, B:38:0x00e0, B:40:0x00f1, B:67:0x013a, B:71:0x0162, B:75:0x016a, B:153:0x02c2, B:155:0x02c8, B:157:0x02d4, B:158:0x02d8, B:160:0x02de, B:162:0x02f2, B:166:0x02fb, B:168:0x0301, B:174:0x0326, B:171:0x0316, B:173:0x0320, B:175:0x0329, B:177:0x0344, B:181:0x0354, B:183:0x0379, B:185:0x03b1, B:187:0x03b6, B:189:0x03be, B:190:0x03c1, B:192:0x03c6, B:193:0x03c9, B:195:0x03d5, B:196:0x03eb, B:197:0x03f1, B:199:0x0400, B:201:0x0412, B:203:0x0434, B:205:0x0445, B:208:0x048d, B:210:0x049f, B:212:0x04b4, B:214:0x04bf, B:215:0x04c8, B:211:0x04ad, B:217:0x050c, B:206:0x047a, B:207:0x0484, B:138:0x028e, B:221:0x0522, B:222:0x0525, B:152:0x02bf, B:223:0x0526, B:228:0x0563, B:248:0x0590, B:250:0x0596, B:252:0x05a1, B:236:0x0571, B:256:0x05ac, B:257:0x05af), top: B:276:0x0010, inners: #9 }] */
    /* JADX WARN: Code duplicated, block: B:189:0x03be A[Catch: all -> 0x0293, TryCatch #16 {all -> 0x0293, blocks: (B:3:0x0010, B:11:0x0038, B:15:0x004e, B:20:0x005c, B:24:0x0077, B:28:0x0095, B:34:0x00bd, B:38:0x00e0, B:40:0x00f1, B:67:0x013a, B:71:0x0162, B:75:0x016a, B:153:0x02c2, B:155:0x02c8, B:157:0x02d4, B:158:0x02d8, B:160:0x02de, B:162:0x02f2, B:166:0x02fb, B:168:0x0301, B:174:0x0326, B:171:0x0316, B:173:0x0320, B:175:0x0329, B:177:0x0344, B:181:0x0354, B:183:0x0379, B:185:0x03b1, B:187:0x03b6, B:189:0x03be, B:190:0x03c1, B:192:0x03c6, B:193:0x03c9, B:195:0x03d5, B:196:0x03eb, B:197:0x03f1, B:199:0x0400, B:201:0x0412, B:203:0x0434, B:205:0x0445, B:208:0x048d, B:210:0x049f, B:212:0x04b4, B:214:0x04bf, B:215:0x04c8, B:211:0x04ad, B:217:0x050c, B:206:0x047a, B:207:0x0484, B:138:0x028e, B:221:0x0522, B:222:0x0525, B:152:0x02bf, B:223:0x0526, B:228:0x0563, B:248:0x0590, B:250:0x0596, B:252:0x05a1, B:236:0x0571, B:256:0x05ac, B:257:0x05af), top: B:276:0x0010, inners: #9 }] */
    /* JADX WARN: Code duplicated, block: B:192:0x03c6 A[Catch: all -> 0x0293, TryCatch #16 {all -> 0x0293, blocks: (B:3:0x0010, B:11:0x0038, B:15:0x004e, B:20:0x005c, B:24:0x0077, B:28:0x0095, B:34:0x00bd, B:38:0x00e0, B:40:0x00f1, B:67:0x013a, B:71:0x0162, B:75:0x016a, B:153:0x02c2, B:155:0x02c8, B:157:0x02d4, B:158:0x02d8, B:160:0x02de, B:162:0x02f2, B:166:0x02fb, B:168:0x0301, B:174:0x0326, B:171:0x0316, B:173:0x0320, B:175:0x0329, B:177:0x0344, B:181:0x0354, B:183:0x0379, B:185:0x03b1, B:187:0x03b6, B:189:0x03be, B:190:0x03c1, B:192:0x03c6, B:193:0x03c9, B:195:0x03d5, B:196:0x03eb, B:197:0x03f1, B:199:0x0400, B:201:0x0412, B:203:0x0434, B:205:0x0445, B:208:0x048d, B:210:0x049f, B:212:0x04b4, B:214:0x04bf, B:215:0x04c8, B:211:0x04ad, B:217:0x050c, B:206:0x047a, B:207:0x0484, B:138:0x028e, B:221:0x0522, B:222:0x0525, B:152:0x02bf, B:223:0x0526, B:228:0x0563, B:248:0x0590, B:250:0x0596, B:252:0x05a1, B:236:0x0571, B:256:0x05ac, B:257:0x05af), top: B:276:0x0010, inners: #9 }] */
    /* JADX WARN: Code duplicated, block: B:195:0x03d5 A[Catch: all -> 0x0293, TryCatch #16 {all -> 0x0293, blocks: (B:3:0x0010, B:11:0x0038, B:15:0x004e, B:20:0x005c, B:24:0x0077, B:28:0x0095, B:34:0x00bd, B:38:0x00e0, B:40:0x00f1, B:67:0x013a, B:71:0x0162, B:75:0x016a, B:153:0x02c2, B:155:0x02c8, B:157:0x02d4, B:158:0x02d8, B:160:0x02de, B:162:0x02f2, B:166:0x02fb, B:168:0x0301, B:174:0x0326, B:171:0x0316, B:173:0x0320, B:175:0x0329, B:177:0x0344, B:181:0x0354, B:183:0x0379, B:185:0x03b1, B:187:0x03b6, B:189:0x03be, B:190:0x03c1, B:192:0x03c6, B:193:0x03c9, B:195:0x03d5, B:196:0x03eb, B:197:0x03f1, B:199:0x0400, B:201:0x0412, B:203:0x0434, B:205:0x0445, B:208:0x048d, B:210:0x049f, B:212:0x04b4, B:214:0x04bf, B:215:0x04c8, B:211:0x04ad, B:217:0x050c, B:206:0x047a, B:207:0x0484, B:138:0x028e, B:221:0x0522, B:222:0x0525, B:152:0x02bf, B:223:0x0526, B:228:0x0563, B:248:0x0590, B:250:0x0596, B:252:0x05a1, B:236:0x0571, B:256:0x05ac, B:257:0x05af), top: B:276:0x0010, inners: #9 }] */
    /* JADX WARN: Code duplicated, block: B:199:0x0400 A[Catch: all -> 0x0293, TryCatch #16 {all -> 0x0293, blocks: (B:3:0x0010, B:11:0x0038, B:15:0x004e, B:20:0x005c, B:24:0x0077, B:28:0x0095, B:34:0x00bd, B:38:0x00e0, B:40:0x00f1, B:67:0x013a, B:71:0x0162, B:75:0x016a, B:153:0x02c2, B:155:0x02c8, B:157:0x02d4, B:158:0x02d8, B:160:0x02de, B:162:0x02f2, B:166:0x02fb, B:168:0x0301, B:174:0x0326, B:171:0x0316, B:173:0x0320, B:175:0x0329, B:177:0x0344, B:181:0x0354, B:183:0x0379, B:185:0x03b1, B:187:0x03b6, B:189:0x03be, B:190:0x03c1, B:192:0x03c6, B:193:0x03c9, B:195:0x03d5, B:196:0x03eb, B:197:0x03f1, B:199:0x0400, B:201:0x0412, B:203:0x0434, B:205:0x0445, B:208:0x048d, B:210:0x049f, B:212:0x04b4, B:214:0x04bf, B:215:0x04c8, B:211:0x04ad, B:217:0x050c, B:206:0x047a, B:207:0x0484, B:138:0x028e, B:221:0x0522, B:222:0x0525, B:152:0x02bf, B:223:0x0526, B:228:0x0563, B:248:0x0590, B:250:0x0596, B:252:0x05a1, B:236:0x0571, B:256:0x05ac, B:257:0x05af), top: B:276:0x0010, inners: #9 }] */
    /* JADX WARN: Code duplicated, block: B:200:0x0411  */
    /* JADX WARN: Code duplicated, block: B:203:0x0434 A[Catch: all -> 0x0293, TryCatch #16 {all -> 0x0293, blocks: (B:3:0x0010, B:11:0x0038, B:15:0x004e, B:20:0x005c, B:24:0x0077, B:28:0x0095, B:34:0x00bd, B:38:0x00e0, B:40:0x00f1, B:67:0x013a, B:71:0x0162, B:75:0x016a, B:153:0x02c2, B:155:0x02c8, B:157:0x02d4, B:158:0x02d8, B:160:0x02de, B:162:0x02f2, B:166:0x02fb, B:168:0x0301, B:174:0x0326, B:171:0x0316, B:173:0x0320, B:175:0x0329, B:177:0x0344, B:181:0x0354, B:183:0x0379, B:185:0x03b1, B:187:0x03b6, B:189:0x03be, B:190:0x03c1, B:192:0x03c6, B:193:0x03c9, B:195:0x03d5, B:196:0x03eb, B:197:0x03f1, B:199:0x0400, B:201:0x0412, B:203:0x0434, B:205:0x0445, B:208:0x048d, B:210:0x049f, B:212:0x04b4, B:214:0x04bf, B:215:0x04c8, B:211:0x04ad, B:217:0x050c, B:206:0x047a, B:207:0x0484, B:138:0x028e, B:221:0x0522, B:222:0x0525, B:152:0x02bf, B:223:0x0526, B:228:0x0563, B:248:0x0590, B:250:0x0596, B:252:0x05a1, B:236:0x0571, B:256:0x05ac, B:257:0x05af), top: B:276:0x0010, inners: #9 }] */
    /* JADX WARN: Code duplicated, block: B:205:0x0445 A[Catch: all -> 0x0293, TryCatch #16 {all -> 0x0293, blocks: (B:3:0x0010, B:11:0x0038, B:15:0x004e, B:20:0x005c, B:24:0x0077, B:28:0x0095, B:34:0x00bd, B:38:0x00e0, B:40:0x00f1, B:67:0x013a, B:71:0x0162, B:75:0x016a, B:153:0x02c2, B:155:0x02c8, B:157:0x02d4, B:158:0x02d8, B:160:0x02de, B:162:0x02f2, B:166:0x02fb, B:168:0x0301, B:174:0x0326, B:171:0x0316, B:173:0x0320, B:175:0x0329, B:177:0x0344, B:181:0x0354, B:183:0x0379, B:185:0x03b1, B:187:0x03b6, B:189:0x03be, B:190:0x03c1, B:192:0x03c6, B:193:0x03c9, B:195:0x03d5, B:196:0x03eb, B:197:0x03f1, B:199:0x0400, B:201:0x0412, B:203:0x0434, B:205:0x0445, B:208:0x048d, B:210:0x049f, B:212:0x04b4, B:214:0x04bf, B:215:0x04c8, B:211:0x04ad, B:217:0x050c, B:206:0x047a, B:207:0x0484, B:138:0x028e, B:221:0x0522, B:222:0x0525, B:152:0x02bf, B:223:0x0526, B:228:0x0563, B:248:0x0590, B:250:0x0596, B:252:0x05a1, B:236:0x0571, B:256:0x05ac, B:257:0x05af), top: B:276:0x0010, inners: #9 }] */
    /* JADX WARN: Code duplicated, block: B:206:0x047a A[Catch: all -> 0x0293, TryCatch #16 {all -> 0x0293, blocks: (B:3:0x0010, B:11:0x0038, B:15:0x004e, B:20:0x005c, B:24:0x0077, B:28:0x0095, B:34:0x00bd, B:38:0x00e0, B:40:0x00f1, B:67:0x013a, B:71:0x0162, B:75:0x016a, B:153:0x02c2, B:155:0x02c8, B:157:0x02d4, B:158:0x02d8, B:160:0x02de, B:162:0x02f2, B:166:0x02fb, B:168:0x0301, B:174:0x0326, B:171:0x0316, B:173:0x0320, B:175:0x0329, B:177:0x0344, B:181:0x0354, B:183:0x0379, B:185:0x03b1, B:187:0x03b6, B:189:0x03be, B:190:0x03c1, B:192:0x03c6, B:193:0x03c9, B:195:0x03d5, B:196:0x03eb, B:197:0x03f1, B:199:0x0400, B:201:0x0412, B:203:0x0434, B:205:0x0445, B:208:0x048d, B:210:0x049f, B:212:0x04b4, B:214:0x04bf, B:215:0x04c8, B:211:0x04ad, B:217:0x050c, B:206:0x047a, B:207:0x0484, B:138:0x028e, B:221:0x0522, B:222:0x0525, B:152:0x02bf, B:223:0x0526, B:228:0x0563, B:248:0x0590, B:250:0x0596, B:252:0x05a1, B:236:0x0571, B:256:0x05ac, B:257:0x05af), top: B:276:0x0010, inners: #9 }] */
    /* JADX WARN: Code duplicated, block: B:207:0x0484 A[Catch: all -> 0x0293, TRY_LEAVE, TryCatch #16 {all -> 0x0293, blocks: (B:3:0x0010, B:11:0x0038, B:15:0x004e, B:20:0x005c, B:24:0x0077, B:28:0x0095, B:34:0x00bd, B:38:0x00e0, B:40:0x00f1, B:67:0x013a, B:71:0x0162, B:75:0x016a, B:153:0x02c2, B:155:0x02c8, B:157:0x02d4, B:158:0x02d8, B:160:0x02de, B:162:0x02f2, B:166:0x02fb, B:168:0x0301, B:174:0x0326, B:171:0x0316, B:173:0x0320, B:175:0x0329, B:177:0x0344, B:181:0x0354, B:183:0x0379, B:185:0x03b1, B:187:0x03b6, B:189:0x03be, B:190:0x03c1, B:192:0x03c6, B:193:0x03c9, B:195:0x03d5, B:196:0x03eb, B:197:0x03f1, B:199:0x0400, B:201:0x0412, B:203:0x0434, B:205:0x0445, B:208:0x048d, B:210:0x049f, B:212:0x04b4, B:214:0x04bf, B:215:0x04c8, B:211:0x04ad, B:217:0x050c, B:206:0x047a, B:207:0x0484, B:138:0x028e, B:221:0x0522, B:222:0x0525, B:152:0x02bf, B:223:0x0526, B:228:0x0563, B:248:0x0590, B:250:0x0596, B:252:0x05a1, B:236:0x0571, B:256:0x05ac, B:257:0x05af), top: B:276:0x0010, inners: #9 }] */
    /* JADX WARN: Code duplicated, block: B:210:0x049f A[Catch: all -> 0x0293, MalformedURLException -> 0x050c, TryCatch #9 {MalformedURLException -> 0x050c, blocks: (B:208:0x048d, B:210:0x049f, B:212:0x04b4, B:214:0x04bf, B:215:0x04c8, B:211:0x04ad), top: B:266:0x048d, outer: #16 }] */
    /* JADX WARN: Code duplicated, block: B:211:0x04ad A[Catch: all -> 0x0293, MalformedURLException -> 0x050c, TryCatch #9 {MalformedURLException -> 0x050c, blocks: (B:208:0x048d, B:210:0x049f, B:212:0x04b4, B:214:0x04bf, B:215:0x04c8, B:211:0x04ad), top: B:266:0x048d, outer: #16 }] */
    /* JADX WARN: Code duplicated, block: B:214:0x04bf A[Catch: all -> 0x0293, MalformedURLException -> 0x050c, TryCatch #9 {MalformedURLException -> 0x050c, blocks: (B:208:0x048d, B:210:0x049f, B:212:0x04b4, B:214:0x04bf, B:215:0x04c8, B:211:0x04ad), top: B:266:0x048d, outer: #16 }] */
    /* JADX WARN: Code duplicated, block: B:221:0x0522 A[Catch: all -> 0x0293, TryCatch #16 {all -> 0x0293, blocks: (B:3:0x0010, B:11:0x0038, B:15:0x004e, B:20:0x005c, B:24:0x0077, B:28:0x0095, B:34:0x00bd, B:38:0x00e0, B:40:0x00f1, B:67:0x013a, B:71:0x0162, B:75:0x016a, B:153:0x02c2, B:155:0x02c8, B:157:0x02d4, B:158:0x02d8, B:160:0x02de, B:162:0x02f2, B:166:0x02fb, B:168:0x0301, B:174:0x0326, B:171:0x0316, B:173:0x0320, B:175:0x0329, B:177:0x0344, B:181:0x0354, B:183:0x0379, B:185:0x03b1, B:187:0x03b6, B:189:0x03be, B:190:0x03c1, B:192:0x03c6, B:193:0x03c9, B:195:0x03d5, B:196:0x03eb, B:197:0x03f1, B:199:0x0400, B:201:0x0412, B:203:0x0434, B:205:0x0445, B:208:0x048d, B:210:0x049f, B:212:0x04b4, B:214:0x04bf, B:215:0x04c8, B:211:0x04ad, B:217:0x050c, B:206:0x047a, B:207:0x0484, B:138:0x028e, B:221:0x0522, B:222:0x0525, B:152:0x02bf, B:223:0x0526, B:228:0x0563, B:248:0x0590, B:250:0x0596, B:252:0x05a1, B:236:0x0571, B:256:0x05ac, B:257:0x05af), top: B:276:0x0010, inners: #9 }] */
    /* JADX WARN: Code duplicated, block: B:250:0x0596 A[Catch: all -> 0x0293, TryCatch #16 {all -> 0x0293, blocks: (B:3:0x0010, B:11:0x0038, B:15:0x004e, B:20:0x005c, B:24:0x0077, B:28:0x0095, B:34:0x00bd, B:38:0x00e0, B:40:0x00f1, B:67:0x013a, B:71:0x0162, B:75:0x016a, B:153:0x02c2, B:155:0x02c8, B:157:0x02d4, B:158:0x02d8, B:160:0x02de, B:162:0x02f2, B:166:0x02fb, B:168:0x0301, B:174:0x0326, B:171:0x0316, B:173:0x0320, B:175:0x0329, B:177:0x0344, B:181:0x0354, B:183:0x0379, B:185:0x03b1, B:187:0x03b6, B:189:0x03be, B:190:0x03c1, B:192:0x03c6, B:193:0x03c9, B:195:0x03d5, B:196:0x03eb, B:197:0x03f1, B:199:0x0400, B:201:0x0412, B:203:0x0434, B:205:0x0445, B:208:0x048d, B:210:0x049f, B:212:0x04b4, B:214:0x04bf, B:215:0x04c8, B:211:0x04ad, B:217:0x050c, B:206:0x047a, B:207:0x0484, B:138:0x028e, B:221:0x0522, B:222:0x0525, B:152:0x02bf, B:223:0x0526, B:228:0x0563, B:248:0x0590, B:250:0x0596, B:252:0x05a1, B:236:0x0571, B:256:0x05ac, B:257:0x05af), top: B:276:0x0010, inners: #9 }] */
    /* JADX WARN: Code duplicated, block: B:252:0x05a1 A[Catch: all -> 0x0293, TRY_LEAVE, TryCatch #16 {all -> 0x0293, blocks: (B:3:0x0010, B:11:0x0038, B:15:0x004e, B:20:0x005c, B:24:0x0077, B:28:0x0095, B:34:0x00bd, B:38:0x00e0, B:40:0x00f1, B:67:0x013a, B:71:0x0162, B:75:0x016a, B:153:0x02c2, B:155:0x02c8, B:157:0x02d4, B:158:0x02d8, B:160:0x02de, B:162:0x02f2, B:166:0x02fb, B:168:0x0301, B:174:0x0326, B:171:0x0316, B:173:0x0320, B:175:0x0329, B:177:0x0344, B:181:0x0354, B:183:0x0379, B:185:0x03b1, B:187:0x03b6, B:189:0x03be, B:190:0x03c1, B:192:0x03c6, B:193:0x03c9, B:195:0x03d5, B:196:0x03eb, B:197:0x03f1, B:199:0x0400, B:201:0x0412, B:203:0x0434, B:205:0x0445, B:208:0x048d, B:210:0x049f, B:212:0x04b4, B:214:0x04bf, B:215:0x04c8, B:211:0x04ad, B:217:0x050c, B:206:0x047a, B:207:0x0484, B:138:0x028e, B:221:0x0522, B:222:0x0525, B:152:0x02bf, B:223:0x0526, B:228:0x0563, B:248:0x0590, B:250:0x0596, B:252:0x05a1, B:236:0x0571, B:256:0x05ac, B:257:0x05af), top: B:276:0x0010, inners: #9 }] */
    /* JADX WARN: Code duplicated, block: B:294:0x02f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:295:0x02f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:296:? A[LOOP:1: B:158:0x02d8->B:296:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:303:0x03eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:304:0x028e A[ADDED_TO_REGION, EDGE_INSN: B:304:0x028e->B:138:0x028e BREAK  A[LOOP:4: B:88:0x01b5->B:137:0x0286], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:308:0x01e1 A[EDGE_INSN: B:308:0x01e1->B:95:0x01e1 BREAK  A[LOOP:5: B:93:0x01db->B:118:0x0248], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x0136 A[Catch: all -> 0x0034, TryCatch #7 {all -> 0x0034, blocks: (B:5:0x0021, B:13:0x003e, B:18:0x0056, B:22:0x0067, B:26:0x0082, B:31:0x00b4, B:37:0x00c9, B:43:0x00f7, B:47:0x010c, B:63:0x0131, B:65:0x0136, B:66:0x0139, B:80:0x019c), top: B:265:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:69:0x015f  */
    /* JADX WARN: Code duplicated, block: B:70:0x0161  */
    /* JADX WARN: Code duplicated, block: B:73:0x0167  */
    /* JADX WARN: Code duplicated, block: B:74:0x0169  */
    /* JADX WARN: Code duplicated, block: B:79:0x019a A[Catch: all -> 0x01a3, SQLiteException -> 0x01a8, TRY_LEAVE, TryCatch #1 {all -> 0x01a3, blocks: (B:77:0x0194, B:79:0x019a, B:87:0x01af, B:88:0x01b5, B:89:0x01b9, B:91:0x01bf, B:92:0x01c6, B:93:0x01db, B:95:0x01e1, B:96:0x01eb, B:98:0x01f1, B:104:0x01fb, B:106:0x0206, B:108:0x020c, B:109:0x0213, B:112:0x022a), top: B:262:0x0194 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x01af A[Catch: all -> 0x01a3, SQLiteException -> 0x01a8, TRY_ENTER, TryCatch #1 {all -> 0x01a3, blocks: (B:77:0x0194, B:79:0x019a, B:87:0x01af, B:88:0x01b5, B:89:0x01b9, B:91:0x01bf, B:92:0x01c6, B:93:0x01db, B:95:0x01e1, B:96:0x01eb, B:98:0x01f1, B:104:0x01fb, B:106:0x0206, B:108:0x020c, B:109:0x0213, B:112:0x022a), top: B:262:0x0194 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:205:0x0445, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x0575: MOVE (r9 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY]) (LINE:1398), block:B:238:0x0575 */
    final void C() {
        boolean z;
        Cursor cursor;
        Cursor cursor2;
        Cursor cursorRawQuery;
        String string;
        C1406r2 c1406r2R;
        int iO;
        int iMax;
        C1374l c1374l;
        boolean z2;
        boolean z3;
        Cursor cursor3;
        int i;
        Cursor cursor4;
        List listSubList;
        com.google.android.gms.internal.measurement.B1 b1W;
        int size;
        ArrayList arrayList;
        int i2;
        boolean zI;
        boolean zI2;
        boolean zB;
        int i3;
        String strD;
        C1330c4 c1330c4;
        String string2;
        String strW;
        com.google.android.gms.internal.measurement.E1 e1;
        Iterator it;
        String strF;
        int i4;
        com.google.android.gms.internal.measurement.F1 f1;
        com.google.android.gms.internal.measurement.F1 f2;
        Cursor cursorQuery;
        Cursor cursor5;
        ArrayList arrayList2;
        int length;
        long j;
        GZIPInputStream gZIPInputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] bArr;
        int i9;
        byte[] byteArray;
        com.google.android.gms.internal.measurement.E1 e2;
        Cursor cursorRawQuery2;
        a().h();
        g();
        int i10 = 1;
        this.u = true;
        int i11 = 0;
        try {
            this.l.d();
            Boolean boolJ = this.l.L().J();
            try {
                if (boolJ == null) {
                    b().w().a("Upload data called on the client side before use of service was decided");
                    this.u = false;
                } else if (boolJ.booleanValue()) {
                    b().r().a("Upload called in the client side when service should be used");
                    this.u = false;
                } else if (this.o > 0) {
                    M();
                    this.u = false;
                } else {
                    a().h();
                    if (this.x != null) {
                        b().v().a("Uploading requested multiple times");
                        this.u = false;
                    } else {
                        C1440y1 c1440y1 = this.b;
                        R(c1440y1);
                        if (c1440y1.m()) {
                            long jA = c().a();
                            Cursor cursor6 = null;
                            int iO2 = U().o(null, C1366j1.R);
                            U();
                            long jI = jA - C1354h.I();
                            for (int i12 = 0; i12 < iO2 && N(null, jI); i12++) {
                            }
                            long jA2 = this.i.g.a();
                            if (jA2 != 0) {
                                b().q().b("Uploading events. Elapsed time since last upload attempt (ms)", Long.valueOf(Math.abs(jA - jA2)));
                            }
                            C1374l c1374l2 = this.c;
                            R(c1374l2);
                            String strZ = c1374l2.Z();
                            long j2 = -1;
                            if (TextUtils.isEmpty(strZ)) {
                                try {
                                    this.z = -1L;
                                    C1374l c1374l3 = this.c;
                                    R(c1374l3);
                                    U();
                                    long jI2 = jA - C1354h.I();
                                    c1374l3.h();
                                    c1374l3.i();
                                    try {
                                        cursorRawQuery = c1374l3.P().rawQuery("select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;", new String[]{String.valueOf(jI2)});
                                        try {
                                            if (cursorRawQuery.moveToFirst()) {
                                                string = cursorRawQuery.getString(0);
                                                cursorRawQuery.close();
                                            } else {
                                                c1374l3.a.b().v().a("No expired configs for apps with pending events");
                                                cursorRawQuery.close();
                                                string = null;
                                            }
                                        } catch (SQLiteException e) {
                                            e = e;
                                            c1374l3.a.b().r().b("Error selecting expired configs", e);
                                            if (cursorRawQuery != null) {
                                            }
                                            string = null;
                                            if (!TextUtils.isEmpty(string)) {
                                                C1374l c1374l4 = this.c;
                                                R(c1374l4);
                                                c1406r2R = c1374l4.R(string);
                                                if (c1406r2R != null) {
                                                    i(c1406r2R);
                                                }
                                            }
                                            this.u = false;
                                            K();
                                        }
                                    } catch (SQLiteException e3) {
                                        e = e3;
                                        cursorRawQuery = null;
                                    } catch (Throwable th) {
                                        th = th;
                                        cursor2 = null;
                                        if (cursor2 != null) {
                                            cursor2.close();
                                        }
                                        throw th;
                                    }
                                    if (!TextUtils.isEmpty(string)) {
                                        C1374l c1374l5 = this.c;
                                        R(c1374l5);
                                        c1406r2R = c1374l5.R(string);
                                        if (c1406r2R != null) {
                                            i(c1406r2R);
                                        }
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    cursor2 = cursor;
                                }
                            } else {
                                if (this.z == -1) {
                                    C1374l c1374l6 = this.c;
                                    R(c1374l6);
                                    try {
                                        cursorRawQuery2 = c1374l6.P().rawQuery("select rowid from raw_events order by rowid desc limit 1;", null);
                                        try {
                                            try {
                                                if (cursorRawQuery2.moveToFirst()) {
                                                    j2 = cursorRawQuery2.getLong(0);
                                                }
                                            } catch (SQLiteException e4) {
                                                e = e4;
                                                c1374l6.a.b().r().b("Error querying raw events", e);
                                                if (cursorRawQuery2 != null) {
                                                }
                                                this.z = j2;
                                                iO = U().o(strZ, C1366j1.h);
                                                iMax = Math.max(0, U().o(strZ, C1366j1.i));
                                                c1374l = this.c;
                                                R(c1374l);
                                                c1374l.h();
                                                c1374l.i();
                                                if (iO > 0) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                C0819m.a(z2);
                                                if (iMax > 0) {
                                                    z3 = true;
                                                } else {
                                                    z3 = false;
                                                }
                                                C0819m.a(z3);
                                                C0819m.f(strZ);
                                                cursorQuery = c1374l.P().query("queue", new String[]{"rowid", "data", "retry_count"}, "app_id=?", new String[]{strZ}, null, null, "rowid", String.valueOf(iO));
                                                try {
                                                    try {
                                                        if (cursorQuery.moveToFirst()) {
                                                            arrayList2 = new ArrayList();
                                                            length = 0;
                                                            while (true) {
                                                                j = cursorQuery.getLong(i11);
                                                                try {
                                                                    byte[] blob = cursorQuery.getBlob(i10);
                                                                    i = i10;
                                                                    try {
                                                                        try {
                                                                            o4 o4Var = c1374l.b.g;
                                                                            R(o4Var);
                                                                            try {
                                                                                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(blob);
                                                                                gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                                                                                byteArrayOutputStream = new ByteArrayOutputStream();
                                                                                bArr = new byte[1024];
                                                                                while (true) {
                                                                                    i9 = gZIPInputStream.read(bArr);
                                                                                    if (i9 <= 0) {
                                                                                        break;
                                                                                    }
                                                                                    cursor5 = cursorQuery;
                                                                                    try {
                                                                                        byteArrayOutputStream.write(bArr, 0, i9);
                                                                                        cursorQuery = cursor5;
                                                                                    } catch (IOException e9) {
                                                                                        e = e9;
                                                                                    }
                                                                                }
                                                                                gZIPInputStream.close();
                                                                                byteArrayInputStream.close();
                                                                                byteArray = byteArrayOutputStream.toByteArray();
                                                                                if (arrayList2.isEmpty()) {
                                                                                }
                                                                                try {
                                                                                    e2 = (com.google.android.gms.internal.measurement.E1) o4.C(com.google.android.gms.internal.measurement.F1.L1(), byteArray);
                                                                                    if (!cursorQuery.isNull(2)) {
                                                                                        e2.i0(cursorQuery.getInt(2));
                                                                                    }
                                                                                    length += byteArray.length;
                                                                                    arrayList2.add(Pair.create((com.google.android.gms.internal.measurement.F1) e2.s(), Long.valueOf(j)));
                                                                                } catch (IOException e10) {
                                                                                    c1374l.a.b().r().c("Failed to merge queued bundle. appId", C1410s1.z(strZ), e10);
                                                                                }
                                                                                cursor5 = cursorQuery;
                                                                            } catch (IOException e11) {
                                                                                e = e11;
                                                                                cursor5 = cursorQuery;
                                                                            }
                                                                        } catch (SQLiteException e12) {
                                                                            e = e12;
                                                                            cursor5 = cursorQuery;
                                                                            cursor4 = cursor5;
                                                                            try {
                                                                                c1374l.a.b().r().c("Error querying bundles. appId", C1410s1.z(strZ), e);
                                                                                listSubList = Collections.EMPTY_LIST;
                                                                                if (cursor4 != null) {
                                                                                    cursor4.close();
                                                                                }
                                                                                if (!listSubList.isEmpty()) {
                                                                                    if (V(strZ).i(EnumC0754a.AD_STORAGE)) {
                                                                                        it = listSubList.iterator();
                                                                                        while (true) {
                                                                                            if (!it.hasNext()) {
                                                                                                strF = null;
                                                                                                break;
                                                                                            }
                                                                                            f2 = (com.google.android.gms.internal.measurement.F1) ((Pair) it.next()).first;
                                                                                            if (!f2.F().isEmpty()) {
                                                                                                strF = f2.F();
                                                                                                break;
                                                                                            }
                                                                                        }
                                                                                        if (strF != null) {
                                                                                            for (i4 = 0; i4 < listSubList.size(); i4++) {
                                                                                                f1 = (com.google.android.gms.internal.measurement.F1) ((Pair) listSubList.get(i4)).first;
                                                                                                if (f1.F().isEmpty()) {
                                                                                                    listSubList = listSubList.subList(0, i4);
                                                                                                    break;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    b1W = com.google.android.gms.internal.measurement.D1.w();
                                                                                    size = listSubList.size();
                                                                                    arrayList = new ArrayList(listSubList.size());
                                                                                    if (U().C(strZ)) {
                                                                                        i2 = 0;
                                                                                    } else {
                                                                                        i2 = 0;
                                                                                    }
                                                                                    zI = V(strZ).i(EnumC0754a.AD_STORAGE);
                                                                                    zI2 = V(strZ).i(EnumC0754a.ANALYTICS_STORAGE);
                                                                                    n6.b();
                                                                                    zB = U().B(null, C1366j1.A0);
                                                                                    for (i3 = 0; i3 < size; i3++) {
                                                                                        e1 = (com.google.android.gms.internal.measurement.E1) ((com.google.android.gms.internal.measurement.F1) ((Pair) listSubList.get(i3)).first).t();
                                                                                        arrayList.add((Long) ((Pair) listSubList.get(i3)).second);
                                                                                        U().q();
                                                                                        e1.o0(68000L);
                                                                                        e1.n0(jA);
                                                                                        this.l.d();
                                                                                        e1.j0(false);
                                                                                        if (i2 == 0) {
                                                                                            e1.M0();
                                                                                        }
                                                                                        if (!zI) {
                                                                                            e1.T0();
                                                                                            e1.P0();
                                                                                        }
                                                                                        if (!zI2) {
                                                                                            e1.J0();
                                                                                        }
                                                                                        h(strZ, e1);
                                                                                        if (!zB) {
                                                                                            e1.U0();
                                                                                        }
                                                                                        if (U().B(strZ, C1366j1.V)) {
                                                                                            byte[] bArrI = ((com.google.android.gms.internal.measurement.F1) e1.s()).i();
                                                                                            o4 o4Var2 = this.g;
                                                                                            R(o4Var2);
                                                                                            e1.F(o4Var2.x(bArrI));
                                                                                        }
                                                                                        b1W.v(e1);
                                                                                    }
                                                                                    if (Log.isLoggable(b().C(), 2)) {
                                                                                        o4 o4Var3 = this.g;
                                                                                        R(o4Var3);
                                                                                        strD = o4Var3.D((com.google.android.gms.internal.measurement.D1) b1W.s());
                                                                                    } else {
                                                                                        strD = null;
                                                                                    }
                                                                                    R(this.g);
                                                                                    byte[] bArrI2 = ((com.google.android.gms.internal.measurement.D1) b1W.s()).i();
                                                                                    c1330c4 = this.j;
                                                                                    C0919h6.b();
                                                                                    if (c1330c4.a.z().B(strZ, C1366j1.w0)) {
                                                                                        Q1 q1 = c1330c4.b.a;
                                                                                        R(q1);
                                                                                        strW = q1.w(strZ);
                                                                                        if (TextUtils.isEmpty(strW)) {
                                                                                            string2 = (String) C1366j1.r.a(null);
                                                                                        } else {
                                                                                            Uri uri = Uri.parse((String) C1366j1.r.a(null));
                                                                                            Uri.Builder builderBuildUpon = uri.buildUpon();
                                                                                            builderBuildUpon.authority(strW + "." + uri.getAuthority());
                                                                                            string2 = builderBuildUpon.build().toString();
                                                                                        }
                                                                                    } else {
                                                                                        string2 = (String) C1366j1.r.a(null);
                                                                                    }
                                                                                    try {
                                                                                        URL url = new URL(string2);
                                                                                        C0819m.a(!arrayList.isEmpty());
                                                                                        if (this.x != null) {
                                                                                            b().r().a("Set uploading progress before finishing the previous upload");
                                                                                        } else {
                                                                                            this.x = new ArrayList(arrayList);
                                                                                        }
                                                                                        this.i.h.b(jA);
                                                                                        b().v().d("Uploading data. app, uncompressed size, data", size > 0 ? b1W.w(0).P1() : "?", Integer.valueOf(bArrI2.length), strD);
                                                                                        this.t = i;
                                                                                        C1440y1 c1440y2 = this.b;
                                                                                        R(c1440y2);
                                                                                        C1342e4 c1342e4 = new C1342e4(this, strZ);
                                                                                        c1440y2.h();
                                                                                        c1440y2.i();
                                                                                        C0819m.l(url);
                                                                                        C0819m.l(bArrI2);
                                                                                        C0819m.l(c1342e4);
                                                                                        c1440y2.a.a().y(new RunnableC1430w1(c1440y2, strZ, url, bArrI2, null, c1342e4));
                                                                                    } catch (MalformedURLException unused) {
                                                                                        b().r().c("Failed to parse upload URL. Not uploading. appId", C1410s1.z(strZ), string2);
                                                                                    }
                                                                                }
                                                                                this.u = false;
                                                                                K();
                                                                            } catch (Throwable th3) {
                                                                                th = th3;
                                                                                cursor3 = cursor4;
                                                                                if (cursor3 != null) {
                                                                                    cursor3.close();
                                                                                }
                                                                                throw th;
                                                                            }
                                                                        }
                                                                    } catch (IOException e13) {
                                                                        e = e13;
                                                                        cursor5 = cursorQuery;
                                                                        c1374l.a.b().r().c("Failed to unzip queued bundle. appId", C1410s1.z(strZ), e);
                                                                        if (cursor5.moveToNext()) {
                                                                            break;
                                                                        } else {
                                                                            break;
                                                                        }
                                                                        cursor5.close();
                                                                        listSubList = arrayList2;
                                                                        if (!listSubList.isEmpty()) {
                                                                            if (V(strZ).i(EnumC0754a.AD_STORAGE)) {
                                                                                it = listSubList.iterator();
                                                                                while (true) {
                                                                                    if (!it.hasNext()) {
                                                                                        strF = null;
                                                                                        break;
                                                                                    }
                                                                                    f2 = (com.google.android.gms.internal.measurement.F1) ((Pair) it.next()).first;
                                                                                    if (!f2.F().isEmpty()) {
                                                                                        strF = f2.F();
                                                                                        break;
                                                                                    }
                                                                                }
                                                                                if (strF != null) {
                                                                                    while (i4 < listSubList.size()) {
                                                                                        f1 = (com.google.android.gms.internal.measurement.F1) ((Pair) listSubList.get(i4)).first;
                                                                                        if (f1.F().isEmpty()) {
                                                                                            listSubList = listSubList.subList(0, i4);
                                                                                            break;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            b1W = com.google.android.gms.internal.measurement.D1.w();
                                                                            size = listSubList.size();
                                                                            arrayList = new ArrayList(listSubList.size());
                                                                            if (U().C(strZ)) {
                                                                                i2 = 0;
                                                                            } else {
                                                                                i2 = 0;
                                                                            }
                                                                            zI = V(strZ).i(EnumC0754a.AD_STORAGE);
                                                                            zI2 = V(strZ).i(EnumC0754a.ANALYTICS_STORAGE);
                                                                            n6.b();
                                                                            zB = U().B(null, C1366j1.A0);
                                                                            while (i3 < size) {
                                                                                e1 = (com.google.android.gms.internal.measurement.E1) ((com.google.android.gms.internal.measurement.F1) ((Pair) listSubList.get(i3)).first).t();
                                                                                arrayList.add((Long) ((Pair) listSubList.get(i3)).second);
                                                                                U().q();
                                                                                e1.o0(68000L);
                                                                                e1.n0(jA);
                                                                                this.l.d();
                                                                                e1.j0(false);
                                                                                if (i2 == 0) {
                                                                                    e1.M0();
                                                                                }
                                                                                if (!zI) {
                                                                                    e1.T0();
                                                                                    e1.P0();
                                                                                }
                                                                                if (!zI2) {
                                                                                    e1.J0();
                                                                                }
                                                                                h(strZ, e1);
                                                                                if (!zB) {
                                                                                    e1.U0();
                                                                                }
                                                                                if (U().B(strZ, C1366j1.V)) {
                                                                                    byte[] bArrI3 = ((com.google.android.gms.internal.measurement.F1) e1.s()).i();
                                                                                    o4 o4Var4 = this.g;
                                                                                    R(o4Var4);
                                                                                    e1.F(o4Var4.x(bArrI3));
                                                                                }
                                                                                b1W.v(e1);
                                                                            }
                                                                            if (Log.isLoggable(b().C(), 2)) {
                                                                                o4 o4Var5 = this.g;
                                                                                R(o4Var5);
                                                                                strD = o4Var5.D((com.google.android.gms.internal.measurement.D1) b1W.s());
                                                                            } else {
                                                                                strD = null;
                                                                            }
                                                                            R(this.g);
                                                                            byte[] bArrI4 = ((com.google.android.gms.internal.measurement.D1) b1W.s()).i();
                                                                            c1330c4 = this.j;
                                                                            C0919h6.b();
                                                                            if (c1330c4.a.z().B(strZ, C1366j1.w0)) {
                                                                                Q1 q2 = c1330c4.b.a;
                                                                                R(q2);
                                                                                strW = q2.w(strZ);
                                                                                if (TextUtils.isEmpty(strW)) {
                                                                                    Uri uri2 = Uri.parse((String) C1366j1.r.a(null));
                                                                                    Uri.Builder builderBuildUpon2 = uri2.buildUpon();
                                                                                    builderBuildUpon2.authority(strW + "." + uri2.getAuthority());
                                                                                    string2 = builderBuildUpon2.build().toString();
                                                                                } else {
                                                                                    string2 = (String) C1366j1.r.a(null);
                                                                                }
                                                                            } else {
                                                                                string2 = (String) C1366j1.r.a(null);
                                                                            }
                                                                            URL url2 = new URL(string2);
                                                                            C0819m.a(!arrayList.isEmpty());
                                                                            if (this.x != null) {
                                                                                b().r().a("Set uploading progress before finishing the previous upload");
                                                                            } else {
                                                                                this.x = new ArrayList(arrayList);
                                                                            }
                                                                            this.i.h.b(jA);
                                                                            b().v().d("Uploading data. app, uncompressed size, data", size > 0 ? b1W.w(0).P1() : "?", Integer.valueOf(bArrI4.length), strD);
                                                                            this.t = i;
                                                                            C1440y1 c1440y3 = this.b;
                                                                            R(c1440y3);
                                                                            C1342e4 c1342e5 = new C1342e4(this, strZ);
                                                                            c1440y3.h();
                                                                            c1440y3.i();
                                                                            C0819m.l(url2);
                                                                            C0819m.l(bArrI4);
                                                                            C0819m.l(c1342e5);
                                                                            c1440y3.a.a().y(new RunnableC1430w1(c1440y3, strZ, url2, bArrI4, null, c1342e5));
                                                                        }
                                                                        this.u = false;
                                                                        K();
                                                                    }
                                                                } catch (IOException e14) {
                                                                    e = e14;
                                                                    i = i10;
                                                                }
                                                                try {
                                                                    if (cursor5.moveToNext()) {
                                                                        break;
                                                                        break;
                                                                    } else {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    i10 = i;
                                                                    cursorQuery = cursor5;
                                                                    i11 = 0;
                                                                } catch (SQLiteException e15) {
                                                                    e = e15;
                                                                    cursor4 = cursor5;
                                                                    c1374l.a.b().r().c("Error querying bundles. appId", C1410s1.z(strZ), e);
                                                                    listSubList = Collections.EMPTY_LIST;
                                                                    if (cursor4 != null) {
                                                                        cursor4.close();
                                                                    }
                                                                } catch (Throwable th4) {
                                                                    th = th4;
                                                                    cursor3 = cursor5;
                                                                    if (cursor3 != null) {
                                                                        cursor3.close();
                                                                    }
                                                                    throw th;
                                                                }
                                                            }
                                                            cursor5.close();
                                                            listSubList = arrayList2;
                                                        } else {
                                                            listSubList = Collections.EMPTY_LIST;
                                                            cursorQuery.close();
                                                            i = 1;
                                                        }
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                        cursor5 = cursorQuery;
                                                    }
                                                } catch (SQLiteException e16) {
                                                    e = e16;
                                                    i = 1;
                                                }
                                                if (!listSubList.isEmpty()) {
                                                    if (V(strZ).i(EnumC0754a.AD_STORAGE)) {
                                                        it = listSubList.iterator();
                                                        while (true) {
                                                            if (!it.hasNext()) {
                                                                strF = null;
                                                                break;
                                                            }
                                                            f2 = (com.google.android.gms.internal.measurement.F1) ((Pair) it.next()).first;
                                                            if (!f2.F().isEmpty()) {
                                                                strF = f2.F();
                                                                break;
                                                            }
                                                        }
                                                        if (strF != null) {
                                                            while (i4 < listSubList.size()) {
                                                                f1 = (com.google.android.gms.internal.measurement.F1) ((Pair) listSubList.get(i4)).first;
                                                                if (f1.F().isEmpty()) {
                                                                    listSubList = listSubList.subList(0, i4);
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                    }
                                                    b1W = com.google.android.gms.internal.measurement.D1.w();
                                                    size = listSubList.size();
                                                    arrayList = new ArrayList(listSubList.size());
                                                    if (U().C(strZ)) {
                                                        i2 = 0;
                                                    } else {
                                                        i2 = 0;
                                                    }
                                                    zI = V(strZ).i(EnumC0754a.AD_STORAGE);
                                                    zI2 = V(strZ).i(EnumC0754a.ANALYTICS_STORAGE);
                                                    n6.b();
                                                    zB = U().B(null, C1366j1.A0);
                                                    while (i3 < size) {
                                                        e1 = (com.google.android.gms.internal.measurement.E1) ((com.google.android.gms.internal.measurement.F1) ((Pair) listSubList.get(i3)).first).t();
                                                        arrayList.add((Long) ((Pair) listSubList.get(i3)).second);
                                                        U().q();
                                                        e1.o0(68000L);
                                                        e1.n0(jA);
                                                        this.l.d();
                                                        e1.j0(false);
                                                        if (i2 == 0) {
                                                            e1.M0();
                                                        }
                                                        if (!zI) {
                                                            e1.T0();
                                                            e1.P0();
                                                        }
                                                        if (!zI2) {
                                                            e1.J0();
                                                        }
                                                        h(strZ, e1);
                                                        if (!zB) {
                                                            e1.U0();
                                                        }
                                                        if (U().B(strZ, C1366j1.V)) {
                                                            byte[] bArrI5 = ((com.google.android.gms.internal.measurement.F1) e1.s()).i();
                                                            o4 o4Var6 = this.g;
                                                            R(o4Var6);
                                                            e1.F(o4Var6.x(bArrI5));
                                                        }
                                                        b1W.v(e1);
                                                    }
                                                    if (Log.isLoggable(b().C(), 2)) {
                                                        o4 o4Var7 = this.g;
                                                        R(o4Var7);
                                                        strD = o4Var7.D((com.google.android.gms.internal.measurement.D1) b1W.s());
                                                    } else {
                                                        strD = null;
                                                    }
                                                    R(this.g);
                                                    byte[] bArrI6 = ((com.google.android.gms.internal.measurement.D1) b1W.s()).i();
                                                    c1330c4 = this.j;
                                                    C0919h6.b();
                                                    if (c1330c4.a.z().B(strZ, C1366j1.w0)) {
                                                        Q1 q3 = c1330c4.b.a;
                                                        R(q3);
                                                        strW = q3.w(strZ);
                                                        if (TextUtils.isEmpty(strW)) {
                                                            Uri uri3 = Uri.parse((String) C1366j1.r.a(null));
                                                            Uri.Builder builderBuildUpon3 = uri3.buildUpon();
                                                            builderBuildUpon3.authority(strW + "." + uri3.getAuthority());
                                                            string2 = builderBuildUpon3.build().toString();
                                                        } else {
                                                            string2 = (String) C1366j1.r.a(null);
                                                        }
                                                    } else {
                                                        string2 = (String) C1366j1.r.a(null);
                                                    }
                                                    URL url3 = new URL(string2);
                                                    C0819m.a(!arrayList.isEmpty());
                                                    if (this.x != null) {
                                                        b().r().a("Set uploading progress before finishing the previous upload");
                                                    } else {
                                                        this.x = new ArrayList(arrayList);
                                                    }
                                                    this.i.h.b(jA);
                                                    b().v().d("Uploading data. app, uncompressed size, data", size > 0 ? b1W.w(0).P1() : "?", Integer.valueOf(bArrI6.length), strD);
                                                    this.t = i;
                                                    C1440y1 c1440y4 = this.b;
                                                    R(c1440y4);
                                                    C1342e4 c1342e6 = new C1342e4(this, strZ);
                                                    c1440y4.h();
                                                    c1440y4.i();
                                                    C0819m.l(url3);
                                                    C0819m.l(bArrI6);
                                                    C0819m.l(c1342e6);
                                                    c1440y4.a.a().y(new RunnableC1430w1(c1440y4, strZ, url3, bArrI6, null, c1342e6));
                                                }
                                                this.u = false;
                                                K();
                                            }
                                        } catch (Throwable th6) {
                                            th = th6;
                                            cursor6 = cursorRawQuery2;
                                            if (cursor6 != null) {
                                                cursor6.close();
                                            }
                                            throw th;
                                        }
                                    } catch (SQLiteException e17) {
                                        e = e17;
                                        cursorRawQuery2 = null;
                                    } catch (Throwable th7) {
                                        th = th7;
                                        if (cursor6 != null) {
                                            cursor6.close();
                                        }
                                        throw th;
                                    }
                                    cursorRawQuery2.close();
                                    this.z = j2;
                                }
                                iO = U().o(strZ, C1366j1.h);
                                iMax = Math.max(0, U().o(strZ, C1366j1.i));
                                c1374l = this.c;
                                R(c1374l);
                                c1374l.h();
                                c1374l.i();
                                if (iO > 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                C0819m.a(z2);
                                if (iMax > 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                C0819m.a(z3);
                                C0819m.f(strZ);
                                try {
                                    cursorQuery = c1374l.P().query("queue", new String[]{"rowid", "data", "retry_count"}, "app_id=?", new String[]{strZ}, null, null, "rowid", String.valueOf(iO));
                                    if (cursorQuery.moveToFirst()) {
                                        listSubList = Collections.EMPTY_LIST;
                                        cursorQuery.close();
                                        i = 1;
                                    } else {
                                        arrayList2 = new ArrayList();
                                        length = 0;
                                        while (true) {
                                            j = cursorQuery.getLong(i11);
                                            byte[] blob2 = cursorQuery.getBlob(i10);
                                            i = i10;
                                            o4 o4Var8 = c1374l.b.g;
                                            R(o4Var8);
                                            ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(blob2);
                                            gZIPInputStream = new GZIPInputStream(byteArrayInputStream2);
                                            byteArrayOutputStream = new ByteArrayOutputStream();
                                            bArr = new byte[1024];
                                            while (true) {
                                                i9 = gZIPInputStream.read(bArr);
                                                if (i9 <= 0) {
                                                    break;
                                                    break;
                                                } else {
                                                    cursor5 = cursorQuery;
                                                    byteArrayOutputStream.write(bArr, 0, i9);
                                                    cursorQuery = cursor5;
                                                }
                                                try {
                                                    o4Var8.a.b().r().b("Failed to ungzip content", e);
                                                    throw e;
                                                } catch (IOException e18) {
                                                    e = e18;
                                                    c1374l.a.b().r().c("Failed to unzip queued bundle. appId", C1410s1.z(strZ), e);
                                                    if (cursor5.moveToNext()) {
                                                        break;
                                                        break;
                                                    } else {
                                                        break;
                                                        break;
                                                    }
                                                    cursor5.close();
                                                    listSubList = arrayList2;
                                                    if (!listSubList.isEmpty()) {
                                                        if (V(strZ).i(EnumC0754a.AD_STORAGE)) {
                                                            it = listSubList.iterator();
                                                            while (true) {
                                                                if (!it.hasNext()) {
                                                                    strF = null;
                                                                    break;
                                                                }
                                                                f2 = (com.google.android.gms.internal.measurement.F1) ((Pair) it.next()).first;
                                                                if (!f2.F().isEmpty()) {
                                                                    strF = f2.F();
                                                                    break;
                                                                }
                                                            }
                                                            if (strF != null) {
                                                                while (i4 < listSubList.size()) {
                                                                    f1 = (com.google.android.gms.internal.measurement.F1) ((Pair) listSubList.get(i4)).first;
                                                                    if (f1.F().isEmpty()) {
                                                                        listSubList = listSubList.subList(0, i4);
                                                                        break;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        b1W = com.google.android.gms.internal.measurement.D1.w();
                                                        size = listSubList.size();
                                                        arrayList = new ArrayList(listSubList.size());
                                                        if (U().C(strZ)) {
                                                            i2 = 0;
                                                        } else {
                                                            i2 = 0;
                                                        }
                                                        zI = V(strZ).i(EnumC0754a.AD_STORAGE);
                                                        zI2 = V(strZ).i(EnumC0754a.ANALYTICS_STORAGE);
                                                        n6.b();
                                                        zB = U().B(null, C1366j1.A0);
                                                        while (i3 < size) {
                                                            e1 = (com.google.android.gms.internal.measurement.E1) ((com.google.android.gms.internal.measurement.F1) ((Pair) listSubList.get(i3)).first).t();
                                                            arrayList.add((Long) ((Pair) listSubList.get(i3)).second);
                                                            U().q();
                                                            e1.o0(68000L);
                                                            e1.n0(jA);
                                                            this.l.d();
                                                            e1.j0(false);
                                                            if (i2 == 0) {
                                                                e1.M0();
                                                            }
                                                            if (!zI) {
                                                                e1.T0();
                                                                e1.P0();
                                                            }
                                                            if (!zI2) {
                                                                e1.J0();
                                                            }
                                                            h(strZ, e1);
                                                            if (!zB) {
                                                                e1.U0();
                                                            }
                                                            if (U().B(strZ, C1366j1.V)) {
                                                                byte[] bArrI7 = ((com.google.android.gms.internal.measurement.F1) e1.s()).i();
                                                                o4 o4Var9 = this.g;
                                                                R(o4Var9);
                                                                e1.F(o4Var9.x(bArrI7));
                                                            }
                                                            b1W.v(e1);
                                                        }
                                                        if (Log.isLoggable(b().C(), 2)) {
                                                            o4 o4Var10 = this.g;
                                                            R(o4Var10);
                                                            strD = o4Var10.D((com.google.android.gms.internal.measurement.D1) b1W.s());
                                                        } else {
                                                            strD = null;
                                                        }
                                                        R(this.g);
                                                        byte[] bArrI8 = ((com.google.android.gms.internal.measurement.D1) b1W.s()).i();
                                                        c1330c4 = this.j;
                                                        C0919h6.b();
                                                        if (c1330c4.a.z().B(strZ, C1366j1.w0)) {
                                                            Q1 q4 = c1330c4.b.a;
                                                            R(q4);
                                                            strW = q4.w(strZ);
                                                            if (TextUtils.isEmpty(strW)) {
                                                                Uri uri4 = Uri.parse((String) C1366j1.r.a(null));
                                                                Uri.Builder builderBuildUpon4 = uri4.buildUpon();
                                                                builderBuildUpon4.authority(strW + "." + uri4.getAuthority());
                                                                string2 = builderBuildUpon4.build().toString();
                                                            } else {
                                                                string2 = (String) C1366j1.r.a(null);
                                                            }
                                                        } else {
                                                            string2 = (String) C1366j1.r.a(null);
                                                        }
                                                        URL url4 = new URL(string2);
                                                        C0819m.a(!arrayList.isEmpty());
                                                        if (this.x != null) {
                                                            b().r().a("Set uploading progress before finishing the previous upload");
                                                        } else {
                                                            this.x = new ArrayList(arrayList);
                                                        }
                                                        this.i.h.b(jA);
                                                        b().v().d("Uploading data. app, uncompressed size, data", size > 0 ? b1W.w(0).P1() : "?", Integer.valueOf(bArrI8.length), strD);
                                                        this.t = i;
                                                        C1440y1 c1440y5 = this.b;
                                                        R(c1440y5);
                                                        C1342e4 c1342e7 = new C1342e4(this, strZ);
                                                        c1440y5.h();
                                                        c1440y5.i();
                                                        C0819m.l(url4);
                                                        C0819m.l(bArrI8);
                                                        C0819m.l(c1342e7);
                                                        c1440y5.a.a().y(new RunnableC1430w1(c1440y5, strZ, url4, bArrI8, null, c1342e7));
                                                    }
                                                    this.u = false;
                                                    K();
                                                }
                                            }
                                            gZIPInputStream.close();
                                            byteArrayInputStream2.close();
                                            byteArray = byteArrayOutputStream.toByteArray();
                                            if (arrayList2.isEmpty() && byteArray.length + length > iMax) {
                                                cursor5 = cursorQuery;
                                                break;
                                            }
                                            e2 = (com.google.android.gms.internal.measurement.E1) o4.C(com.google.android.gms.internal.measurement.F1.L1(), byteArray);
                                            if (!cursorQuery.isNull(2)) {
                                                e2.i0(cursorQuery.getInt(2));
                                            }
                                            length += byteArray.length;
                                            arrayList2.add(Pair.create((com.google.android.gms.internal.measurement.F1) e2.s(), Long.valueOf(j)));
                                            cursor5 = cursorQuery;
                                            if (cursor5.moveToNext() || length > iMax) {
                                                break;
                                                break;
                                            } else {
                                                i10 = i;
                                                cursorQuery = cursor5;
                                                i11 = 0;
                                            }
                                        }
                                        cursor5.close();
                                        listSubList = arrayList2;
                                    }
                                } catch (SQLiteException e19) {
                                    e = e19;
                                    i = 1;
                                    cursor4 = null;
                                } catch (Throwable th8) {
                                    th = th8;
                                    cursor3 = null;
                                }
                                if (!listSubList.isEmpty()) {
                                    if (V(strZ).i(EnumC0754a.AD_STORAGE)) {
                                        it = listSubList.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                strF = null;
                                                break;
                                            }
                                            f2 = (com.google.android.gms.internal.measurement.F1) ((Pair) it.next()).first;
                                            if (!f2.F().isEmpty()) {
                                                strF = f2.F();
                                                break;
                                            }
                                        }
                                        if (strF != null) {
                                            while (i4 < listSubList.size()) {
                                                f1 = (com.google.android.gms.internal.measurement.F1) ((Pair) listSubList.get(i4)).first;
                                                if (f1.F().isEmpty() && !f1.F().equals(strF)) {
                                                    listSubList = listSubList.subList(0, i4);
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                    b1W = com.google.android.gms.internal.measurement.D1.w();
                                    size = listSubList.size();
                                    arrayList = new ArrayList(listSubList.size());
                                    if (U().C(strZ) || !V(strZ).i(EnumC0754a.AD_STORAGE)) {
                                        i2 = 0;
                                    } else {
                                        i2 = i;
                                    }
                                    zI = V(strZ).i(EnumC0754a.AD_STORAGE);
                                    zI2 = V(strZ).i(EnumC0754a.ANALYTICS_STORAGE);
                                    n6.b();
                                    zB = U().B(null, C1366j1.A0);
                                    while (i3 < size) {
                                        e1 = (com.google.android.gms.internal.measurement.E1) ((com.google.android.gms.internal.measurement.F1) ((Pair) listSubList.get(i3)).first).t();
                                        arrayList.add((Long) ((Pair) listSubList.get(i3)).second);
                                        U().q();
                                        e1.o0(68000L);
                                        e1.n0(jA);
                                        this.l.d();
                                        e1.j0(false);
                                        if (i2 == 0) {
                                            e1.M0();
                                        }
                                        if (!zI) {
                                            e1.T0();
                                            e1.P0();
                                        }
                                        if (!zI2) {
                                            e1.J0();
                                        }
                                        h(strZ, e1);
                                        if (!zB) {
                                            e1.U0();
                                        }
                                        if (U().B(strZ, C1366j1.V)) {
                                            byte[] bArrI9 = ((com.google.android.gms.internal.measurement.F1) e1.s()).i();
                                            o4 o4Var11 = this.g;
                                            R(o4Var11);
                                            e1.F(o4Var11.x(bArrI9));
                                        }
                                        b1W.v(e1);
                                    }
                                    if (Log.isLoggable(b().C(), 2)) {
                                        o4 o4Var12 = this.g;
                                        R(o4Var12);
                                        strD = o4Var12.D((com.google.android.gms.internal.measurement.D1) b1W.s());
                                    } else {
                                        strD = null;
                                    }
                                    R(this.g);
                                    byte[] bArrI10 = ((com.google.android.gms.internal.measurement.D1) b1W.s()).i();
                                    c1330c4 = this.j;
                                    C0919h6.b();
                                    if (c1330c4.a.z().B(strZ, C1366j1.w0)) {
                                        Q1 q9 = c1330c4.b.a;
                                        R(q9);
                                        strW = q9.w(strZ);
                                        if (TextUtils.isEmpty(strW)) {
                                            Uri uri5 = Uri.parse((String) C1366j1.r.a(null));
                                            Uri.Builder builderBuildUpon5 = uri5.buildUpon();
                                            builderBuildUpon5.authority(strW + "." + uri5.getAuthority());
                                            string2 = builderBuildUpon5.build().toString();
                                        } else {
                                            string2 = (String) C1366j1.r.a(null);
                                        }
                                    } else {
                                        string2 = (String) C1366j1.r.a(null);
                                    }
                                    URL url5 = new URL(string2);
                                    C0819m.a(!arrayList.isEmpty());
                                    if (this.x != null) {
                                        b().r().a("Set uploading progress before finishing the previous upload");
                                    } else {
                                        this.x = new ArrayList(arrayList);
                                    }
                                    this.i.h.b(jA);
                                    b().v().d("Uploading data. app, uncompressed size, data", size > 0 ? b1W.w(0).P1() : "?", Integer.valueOf(bArrI10.length), strD);
                                    this.t = i;
                                    C1440y1 c1440y6 = this.b;
                                    R(c1440y6);
                                    C1342e4 c1342e8 = new C1342e4(this, strZ);
                                    c1440y6.h();
                                    c1440y6.i();
                                    C0819m.l(url5);
                                    C0819m.l(bArrI10);
                                    C0819m.l(c1342e8);
                                    c1440y6.a.a().y(new RunnableC1430w1(c1440y6, strZ, url5, bArrI10, null, c1342e8));
                                }
                            }
                            this.u = false;
                        } else {
                            b().v().a("Network not connected, ignoring upload request");
                            M();
                            this.u = false;
                        }
                    }
                }
                K();
            } catch (Throwable th9) {
                th = th9;
                z = false;
                this.u = z;
                K();
                throw th;
            }
        } catch (Throwable th10) {
            th = th10;
            z = false;
            this.u = z;
            K();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x015b A[PHI: r27
  0x015b: PHI (r27v6 long) = (r27v1 long), (r27v1 long), (r27v7 long) binds: [B:65:0x01e4, B:67:0x01f2, B:43:0x0159] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:48:0x016b A[Catch: all -> 0x0148, TRY_ENTER, TryCatch #4 {all -> 0x0148, blocks: (B:28:0x0122, B:31:0x0132, B:33:0x013c, B:39:0x014b, B:83:0x02d3, B:92:0x0308, B:94:0x0340, B:96:0x0345, B:97:0x035c, B:101:0x036f, B:103:0x0388, B:105:0x038e, B:106:0x03a5, B:111:0x03cc, B:115:0x03ed, B:116:0x0404, B:119:0x0415, B:122:0x0432, B:123:0x0446, B:125:0x0450, B:127:0x045d, B:129:0x0463, B:130:0x046c, B:131:0x047a, B:133:0x0492, B:142:0x04c3, B:143:0x04d8, B:145:0x0505, B:148:0x051d, B:151:0x055e, B:153:0x058c, B:155:0x05c9, B:156:0x05ce, B:158:0x05d6, B:159:0x05db, B:161:0x05e3, B:162:0x05e8, B:164:0x05f8, B:166:0x0600, B:167:0x0605, B:169:0x060e, B:170:0x0612, B:172:0x061f, B:173:0x0624, B:175:0x064b, B:177:0x0653, B:178:0x0658, B:180:0x065e, B:181:0x0661, B:183:0x0679, B:186:0x0682, B:187:0x069c, B:189:0x06a2, B:191:0x06b8, B:193:0x06c4, B:195:0x06d1, B:200:0x06ef, B:201:0x06ff, B:206:0x070a, B:207:0x070d, B:209:0x072b, B:211:0x0738, B:213:0x073c, B:215:0x074e, B:217:0x0752, B:219:0x075d, B:220:0x0766, B:222:0x07a5, B:224:0x07af, B:225:0x07b2, B:227:0x07bf, B:229:0x07df, B:230:0x07ec, B:231:0x0822, B:233:0x082a, B:235:0x0834, B:236:0x0841, B:238:0x084b, B:239:0x0858, B:240:0x0865, B:242:0x086b, B:244:0x089b, B:245:0x08de, B:246:0x08e9, B:247:0x08f5, B:249:0x08fb, B:258:0x0949, B:259:0x0997, B:261:0x09a6, B:275:0x0a09, B:266:0x09c0, B:267:0x09c3, B:252:0x0907, B:254:0x0933, B:272:0x09dc, B:273:0x09f3, B:274:0x09f4, B:152:0x057c, B:139:0x04aa, B:86:0x02e9, B:87:0x02f0, B:89:0x02f6, B:91:0x0302, B:45:0x015f, B:48:0x016b, B:50:0x0182, B:56:0x01a0, B:64:0x01e0, B:66:0x01e6, B:68:0x01f4, B:70:0x0205, B:73:0x0216, B:80:0x029a, B:82:0x02a5, B:74:0x023d, B:75:0x0257, B:79:0x027f, B:78:0x026b, B:59:0x01ae, B:63:0x01d6), top: B:289:0x0122, inners: #0, #2, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0182 A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:28:0x0122, B:31:0x0132, B:33:0x013c, B:39:0x014b, B:83:0x02d3, B:92:0x0308, B:94:0x0340, B:96:0x0345, B:97:0x035c, B:101:0x036f, B:103:0x0388, B:105:0x038e, B:106:0x03a5, B:111:0x03cc, B:115:0x03ed, B:116:0x0404, B:119:0x0415, B:122:0x0432, B:123:0x0446, B:125:0x0450, B:127:0x045d, B:129:0x0463, B:130:0x046c, B:131:0x047a, B:133:0x0492, B:142:0x04c3, B:143:0x04d8, B:145:0x0505, B:148:0x051d, B:151:0x055e, B:153:0x058c, B:155:0x05c9, B:156:0x05ce, B:158:0x05d6, B:159:0x05db, B:161:0x05e3, B:162:0x05e8, B:164:0x05f8, B:166:0x0600, B:167:0x0605, B:169:0x060e, B:170:0x0612, B:172:0x061f, B:173:0x0624, B:175:0x064b, B:177:0x0653, B:178:0x0658, B:180:0x065e, B:181:0x0661, B:183:0x0679, B:186:0x0682, B:187:0x069c, B:189:0x06a2, B:191:0x06b8, B:193:0x06c4, B:195:0x06d1, B:200:0x06ef, B:201:0x06ff, B:206:0x070a, B:207:0x070d, B:209:0x072b, B:211:0x0738, B:213:0x073c, B:215:0x074e, B:217:0x0752, B:219:0x075d, B:220:0x0766, B:222:0x07a5, B:224:0x07af, B:225:0x07b2, B:227:0x07bf, B:229:0x07df, B:230:0x07ec, B:231:0x0822, B:233:0x082a, B:235:0x0834, B:236:0x0841, B:238:0x084b, B:239:0x0858, B:240:0x0865, B:242:0x086b, B:244:0x089b, B:245:0x08de, B:246:0x08e9, B:247:0x08f5, B:249:0x08fb, B:258:0x0949, B:259:0x0997, B:261:0x09a6, B:275:0x0a09, B:266:0x09c0, B:267:0x09c3, B:252:0x0907, B:254:0x0933, B:272:0x09dc, B:273:0x09f3, B:274:0x09f4, B:152:0x057c, B:139:0x04aa, B:86:0x02e9, B:87:0x02f0, B:89:0x02f6, B:91:0x0302, B:45:0x015f, B:48:0x016b, B:50:0x0182, B:56:0x01a0, B:64:0x01e0, B:66:0x01e6, B:68:0x01f4, B:70:0x0205, B:73:0x0216, B:80:0x029a, B:82:0x02a5, B:74:0x023d, B:75:0x0257, B:79:0x027f, B:78:0x026b, B:59:0x01ae, B:63:0x01d6), top: B:289:0x0122, inners: #0, #2, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0192  */
    /* JADX WARN: Code duplicated, block: B:62:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:66:0x01e6 A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:28:0x0122, B:31:0x0132, B:33:0x013c, B:39:0x014b, B:83:0x02d3, B:92:0x0308, B:94:0x0340, B:96:0x0345, B:97:0x035c, B:101:0x036f, B:103:0x0388, B:105:0x038e, B:106:0x03a5, B:111:0x03cc, B:115:0x03ed, B:116:0x0404, B:119:0x0415, B:122:0x0432, B:123:0x0446, B:125:0x0450, B:127:0x045d, B:129:0x0463, B:130:0x046c, B:131:0x047a, B:133:0x0492, B:142:0x04c3, B:143:0x04d8, B:145:0x0505, B:148:0x051d, B:151:0x055e, B:153:0x058c, B:155:0x05c9, B:156:0x05ce, B:158:0x05d6, B:159:0x05db, B:161:0x05e3, B:162:0x05e8, B:164:0x05f8, B:166:0x0600, B:167:0x0605, B:169:0x060e, B:170:0x0612, B:172:0x061f, B:173:0x0624, B:175:0x064b, B:177:0x0653, B:178:0x0658, B:180:0x065e, B:181:0x0661, B:183:0x0679, B:186:0x0682, B:187:0x069c, B:189:0x06a2, B:191:0x06b8, B:193:0x06c4, B:195:0x06d1, B:200:0x06ef, B:201:0x06ff, B:206:0x070a, B:207:0x070d, B:209:0x072b, B:211:0x0738, B:213:0x073c, B:215:0x074e, B:217:0x0752, B:219:0x075d, B:220:0x0766, B:222:0x07a5, B:224:0x07af, B:225:0x07b2, B:227:0x07bf, B:229:0x07df, B:230:0x07ec, B:231:0x0822, B:233:0x082a, B:235:0x0834, B:236:0x0841, B:238:0x084b, B:239:0x0858, B:240:0x0865, B:242:0x086b, B:244:0x089b, B:245:0x08de, B:246:0x08e9, B:247:0x08f5, B:249:0x08fb, B:258:0x0949, B:259:0x0997, B:261:0x09a6, B:275:0x0a09, B:266:0x09c0, B:267:0x09c3, B:252:0x0907, B:254:0x0933, B:272:0x09dc, B:273:0x09f3, B:274:0x09f4, B:152:0x057c, B:139:0x04aa, B:86:0x02e9, B:87:0x02f0, B:89:0x02f6, B:91:0x0302, B:45:0x015f, B:48:0x016b, B:50:0x0182, B:56:0x01a0, B:64:0x01e0, B:66:0x01e6, B:68:0x01f4, B:70:0x0205, B:73:0x0216, B:80:0x029a, B:82:0x02a5, B:74:0x023d, B:75:0x0257, B:79:0x027f, B:78:0x026b, B:59:0x01ae, B:63:0x01d6), top: B:289:0x0122, inners: #0, #2, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x01f4 A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:28:0x0122, B:31:0x0132, B:33:0x013c, B:39:0x014b, B:83:0x02d3, B:92:0x0308, B:94:0x0340, B:96:0x0345, B:97:0x035c, B:101:0x036f, B:103:0x0388, B:105:0x038e, B:106:0x03a5, B:111:0x03cc, B:115:0x03ed, B:116:0x0404, B:119:0x0415, B:122:0x0432, B:123:0x0446, B:125:0x0450, B:127:0x045d, B:129:0x0463, B:130:0x046c, B:131:0x047a, B:133:0x0492, B:142:0x04c3, B:143:0x04d8, B:145:0x0505, B:148:0x051d, B:151:0x055e, B:153:0x058c, B:155:0x05c9, B:156:0x05ce, B:158:0x05d6, B:159:0x05db, B:161:0x05e3, B:162:0x05e8, B:164:0x05f8, B:166:0x0600, B:167:0x0605, B:169:0x060e, B:170:0x0612, B:172:0x061f, B:173:0x0624, B:175:0x064b, B:177:0x0653, B:178:0x0658, B:180:0x065e, B:181:0x0661, B:183:0x0679, B:186:0x0682, B:187:0x069c, B:189:0x06a2, B:191:0x06b8, B:193:0x06c4, B:195:0x06d1, B:200:0x06ef, B:201:0x06ff, B:206:0x070a, B:207:0x070d, B:209:0x072b, B:211:0x0738, B:213:0x073c, B:215:0x074e, B:217:0x0752, B:219:0x075d, B:220:0x0766, B:222:0x07a5, B:224:0x07af, B:225:0x07b2, B:227:0x07bf, B:229:0x07df, B:230:0x07ec, B:231:0x0822, B:233:0x082a, B:235:0x0834, B:236:0x0841, B:238:0x084b, B:239:0x0858, B:240:0x0865, B:242:0x086b, B:244:0x089b, B:245:0x08de, B:246:0x08e9, B:247:0x08f5, B:249:0x08fb, B:258:0x0949, B:259:0x0997, B:261:0x09a6, B:275:0x0a09, B:266:0x09c0, B:267:0x09c3, B:252:0x0907, B:254:0x0933, B:272:0x09dc, B:273:0x09f3, B:274:0x09f4, B:152:0x057c, B:139:0x04aa, B:86:0x02e9, B:87:0x02f0, B:89:0x02f6, B:91:0x0302, B:45:0x015f, B:48:0x016b, B:50:0x0182, B:56:0x01a0, B:64:0x01e0, B:66:0x01e6, B:68:0x01f4, B:70:0x0205, B:73:0x0216, B:80:0x029a, B:82:0x02a5, B:74:0x023d, B:75:0x0257, B:79:0x027f, B:78:0x026b, B:59:0x01ae, B:63:0x01d6), top: B:289:0x0122, inners: #0, #2, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0205 A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:28:0x0122, B:31:0x0132, B:33:0x013c, B:39:0x014b, B:83:0x02d3, B:92:0x0308, B:94:0x0340, B:96:0x0345, B:97:0x035c, B:101:0x036f, B:103:0x0388, B:105:0x038e, B:106:0x03a5, B:111:0x03cc, B:115:0x03ed, B:116:0x0404, B:119:0x0415, B:122:0x0432, B:123:0x0446, B:125:0x0450, B:127:0x045d, B:129:0x0463, B:130:0x046c, B:131:0x047a, B:133:0x0492, B:142:0x04c3, B:143:0x04d8, B:145:0x0505, B:148:0x051d, B:151:0x055e, B:153:0x058c, B:155:0x05c9, B:156:0x05ce, B:158:0x05d6, B:159:0x05db, B:161:0x05e3, B:162:0x05e8, B:164:0x05f8, B:166:0x0600, B:167:0x0605, B:169:0x060e, B:170:0x0612, B:172:0x061f, B:173:0x0624, B:175:0x064b, B:177:0x0653, B:178:0x0658, B:180:0x065e, B:181:0x0661, B:183:0x0679, B:186:0x0682, B:187:0x069c, B:189:0x06a2, B:191:0x06b8, B:193:0x06c4, B:195:0x06d1, B:200:0x06ef, B:201:0x06ff, B:206:0x070a, B:207:0x070d, B:209:0x072b, B:211:0x0738, B:213:0x073c, B:215:0x074e, B:217:0x0752, B:219:0x075d, B:220:0x0766, B:222:0x07a5, B:224:0x07af, B:225:0x07b2, B:227:0x07bf, B:229:0x07df, B:230:0x07ec, B:231:0x0822, B:233:0x082a, B:235:0x0834, B:236:0x0841, B:238:0x084b, B:239:0x0858, B:240:0x0865, B:242:0x086b, B:244:0x089b, B:245:0x08de, B:246:0x08e9, B:247:0x08f5, B:249:0x08fb, B:258:0x0949, B:259:0x0997, B:261:0x09a6, B:275:0x0a09, B:266:0x09c0, B:267:0x09c3, B:252:0x0907, B:254:0x0933, B:272:0x09dc, B:273:0x09f3, B:274:0x09f4, B:152:0x057c, B:139:0x04aa, B:86:0x02e9, B:87:0x02f0, B:89:0x02f6, B:91:0x0302, B:45:0x015f, B:48:0x016b, B:50:0x0182, B:56:0x01a0, B:64:0x01e0, B:66:0x01e6, B:68:0x01f4, B:70:0x0205, B:73:0x0216, B:80:0x029a, B:82:0x02a5, B:74:0x023d, B:75:0x0257, B:79:0x027f, B:78:0x026b, B:59:0x01ae, B:63:0x01d6), top: B:289:0x0122, inners: #0, #2, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x020b  */
    /* JADX WARN: Code duplicated, block: B:73:0x0216 A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:28:0x0122, B:31:0x0132, B:33:0x013c, B:39:0x014b, B:83:0x02d3, B:92:0x0308, B:94:0x0340, B:96:0x0345, B:97:0x035c, B:101:0x036f, B:103:0x0388, B:105:0x038e, B:106:0x03a5, B:111:0x03cc, B:115:0x03ed, B:116:0x0404, B:119:0x0415, B:122:0x0432, B:123:0x0446, B:125:0x0450, B:127:0x045d, B:129:0x0463, B:130:0x046c, B:131:0x047a, B:133:0x0492, B:142:0x04c3, B:143:0x04d8, B:145:0x0505, B:148:0x051d, B:151:0x055e, B:153:0x058c, B:155:0x05c9, B:156:0x05ce, B:158:0x05d6, B:159:0x05db, B:161:0x05e3, B:162:0x05e8, B:164:0x05f8, B:166:0x0600, B:167:0x0605, B:169:0x060e, B:170:0x0612, B:172:0x061f, B:173:0x0624, B:175:0x064b, B:177:0x0653, B:178:0x0658, B:180:0x065e, B:181:0x0661, B:183:0x0679, B:186:0x0682, B:187:0x069c, B:189:0x06a2, B:191:0x06b8, B:193:0x06c4, B:195:0x06d1, B:200:0x06ef, B:201:0x06ff, B:206:0x070a, B:207:0x070d, B:209:0x072b, B:211:0x0738, B:213:0x073c, B:215:0x074e, B:217:0x0752, B:219:0x075d, B:220:0x0766, B:222:0x07a5, B:224:0x07af, B:225:0x07b2, B:227:0x07bf, B:229:0x07df, B:230:0x07ec, B:231:0x0822, B:233:0x082a, B:235:0x0834, B:236:0x0841, B:238:0x084b, B:239:0x0858, B:240:0x0865, B:242:0x086b, B:244:0x089b, B:245:0x08de, B:246:0x08e9, B:247:0x08f5, B:249:0x08fb, B:258:0x0949, B:259:0x0997, B:261:0x09a6, B:275:0x0a09, B:266:0x09c0, B:267:0x09c3, B:252:0x0907, B:254:0x0933, B:272:0x09dc, B:273:0x09f3, B:274:0x09f4, B:152:0x057c, B:139:0x04aa, B:86:0x02e9, B:87:0x02f0, B:89:0x02f6, B:91:0x0302, B:45:0x015f, B:48:0x016b, B:50:0x0182, B:56:0x01a0, B:64:0x01e0, B:66:0x01e6, B:68:0x01f4, B:70:0x0205, B:73:0x0216, B:80:0x029a, B:82:0x02a5, B:74:0x023d, B:75:0x0257, B:79:0x027f, B:78:0x026b, B:59:0x01ae, B:63:0x01d6), top: B:289:0x0122, inners: #0, #2, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x02a5 A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:28:0x0122, B:31:0x0132, B:33:0x013c, B:39:0x014b, B:83:0x02d3, B:92:0x0308, B:94:0x0340, B:96:0x0345, B:97:0x035c, B:101:0x036f, B:103:0x0388, B:105:0x038e, B:106:0x03a5, B:111:0x03cc, B:115:0x03ed, B:116:0x0404, B:119:0x0415, B:122:0x0432, B:123:0x0446, B:125:0x0450, B:127:0x045d, B:129:0x0463, B:130:0x046c, B:131:0x047a, B:133:0x0492, B:142:0x04c3, B:143:0x04d8, B:145:0x0505, B:148:0x051d, B:151:0x055e, B:153:0x058c, B:155:0x05c9, B:156:0x05ce, B:158:0x05d6, B:159:0x05db, B:161:0x05e3, B:162:0x05e8, B:164:0x05f8, B:166:0x0600, B:167:0x0605, B:169:0x060e, B:170:0x0612, B:172:0x061f, B:173:0x0624, B:175:0x064b, B:177:0x0653, B:178:0x0658, B:180:0x065e, B:181:0x0661, B:183:0x0679, B:186:0x0682, B:187:0x069c, B:189:0x06a2, B:191:0x06b8, B:193:0x06c4, B:195:0x06d1, B:200:0x06ef, B:201:0x06ff, B:206:0x070a, B:207:0x070d, B:209:0x072b, B:211:0x0738, B:213:0x073c, B:215:0x074e, B:217:0x0752, B:219:0x075d, B:220:0x0766, B:222:0x07a5, B:224:0x07af, B:225:0x07b2, B:227:0x07bf, B:229:0x07df, B:230:0x07ec, B:231:0x0822, B:233:0x082a, B:235:0x0834, B:236:0x0841, B:238:0x084b, B:239:0x0858, B:240:0x0865, B:242:0x086b, B:244:0x089b, B:245:0x08de, B:246:0x08e9, B:247:0x08f5, B:249:0x08fb, B:258:0x0949, B:259:0x0997, B:261:0x09a6, B:275:0x0a09, B:266:0x09c0, B:267:0x09c3, B:252:0x0907, B:254:0x0933, B:272:0x09dc, B:273:0x09f3, B:274:0x09f4, B:152:0x057c, B:139:0x04aa, B:86:0x02e9, B:87:0x02f0, B:89:0x02f6, B:91:0x0302, B:45:0x015f, B:48:0x016b, B:50:0x0182, B:56:0x01a0, B:64:0x01e0, B:66:0x01e6, B:68:0x01f4, B:70:0x0205, B:73:0x0216, B:80:0x029a, B:82:0x02a5, B:74:0x023d, B:75:0x0257, B:79:0x027f, B:78:0x026b, B:59:0x01ae, B:63:0x01d6), top: B:289:0x0122, inners: #0, #2, #5, #6 }] */
    final void D(C1423v c1423v, y4 y4Var) {
        String strC0;
        long jLongValue;
        String upperCase;
        String strConcat;
        r4 r4VarX;
        String str;
        C1374l c1374l;
        r4 r4Var;
        Object obj;
        C1374l c1374l2;
        Object obj2;
        double dDoubleValue;
        long length;
        int i;
        long jDelete;
        C1399q c1399q;
        r rVar;
        ArrayList arrayList;
        int i2;
        C0819m.l(y4Var);
        C0819m.f(y4Var.a);
        long jNanoTime = System.nanoTime();
        a().h();
        g();
        String str2 = y4Var.a;
        R(this.g);
        if (!o4.m(c1423v, y4Var)) {
            return;
        }
        if (!y4Var.h) {
            S(y4Var);
            return;
        }
        Q1 q1 = this.a;
        R(q1);
        if (q1.F(str2, c1423v.a)) {
            b().w().c("Dropping blocked event. appId", C1410s1.z(str2), this.l.D().d(c1423v.a));
            Q1 q2 = this.a;
            R(q2);
            if (!q2.D(str2)) {
                Q1 q3 = this.a;
                R(q3);
                if (!q3.G(str2)) {
                    if ("_err".equals(c1423v.a)) {
                        return;
                    }
                    h0().B(this.E, str2, 11, "_ev", c1423v.a, 0);
                    return;
                }
            }
            C1374l c1374l3 = this.c;
            R(c1374l3);
            C1406r2 c1406r2R = c1374l3.R(str2);
            if (c1406r2R != null) {
                long jAbs = Math.abs(c().a() - Math.max(c1406r2R.V(), c1406r2R.M()));
                U();
                if (jAbs > ((Long) C1366j1.A.a(null)).longValue()) {
                    b().q().a("Fetching config for blocked app");
                    i(c1406r2R);
                    return;
                }
                return;
            }
            return;
        }
        C1415t1 c1415t1B = C1415t1.b(c1423v);
        h0().A(c1415t1B, U().n(str2));
        C1423v c1423vA = c1415t1B.a();
        if (Log.isLoggable(b().C(), 2)) {
            b().v().b("Logging event", this.l.D().c(c1423vA));
        }
        C1374l c1374l4 = this.c;
        R(c1374l4);
        c1374l4.e0();
        try {
            S(y4Var);
            boolean z = "ecommerce_purchase".equals(c1423vA.a) || "purchase".equals(c1423vA.a) || "refund".equals(c1423vA.a);
            if ("_iap".equals(c1423vA.a)) {
                strC0 = c1423vA.b.c0("currency");
                if (z) {
                    dDoubleValue = c1423vA.b.Z("value").doubleValue() * 1000000.0d;
                    if (dDoubleValue == 0.0d) {
                        dDoubleValue = c1423vA.b.a0("value").longValue() * 1000000.0d;
                    }
                    if (dDoubleValue <= 9.223372036854776E18d || dDoubleValue < -9.223372036854776E18d) {
                        b().w().c("Data lost. Currency value is too big. appId", C1410s1.z(str2), Double.valueOf(dDoubleValue));
                        C1374l c1374l5 = this.c;
                        R(c1374l5);
                        c1374l5.o();
                        C1374l c1374l6 = this.c;
                        R(c1374l6);
                        c1374l6.f0();
                        return;
                    }
                    jLongValue = Math.round(dDoubleValue);
                    if ("refund".equals(c1423vA.a)) {
                        jLongValue = -jLongValue;
                    }
                } else {
                    jNanoTime = jNanoTime;
                    jLongValue = c1423vA.b.a0("value").longValue();
                }
                if (TextUtils.isEmpty(strC0)) {
                    str = "_err";
                    obj = null;
                } else {
                    upperCase = strC0.toUpperCase(Locale.US);
                    if (upperCase.matches("[A-Z]{3}")) {
                        strConcat = "_ltv_".concat(upperCase);
                        C1374l c1374l7 = this.c;
                        R(c1374l7);
                        r4VarX = c1374l7.X(str2, strConcat);
                        if (r4VarX != null) {
                            obj2 = r4VarX.e;
                            if (obj2 instanceof Long) {
                                long jLongValue2 = ((Long) obj2).longValue();
                                String str3 = c1423vA.c;
                                long jA = c().a();
                                Long lValueOf = Long.valueOf(jLongValue2 + jLongValue);
                                str = "_err";
                                r4Var = new r4(str2, str3, strConcat, jA, lValueOf);
                                str2 = str2;
                                obj = null;
                            } else {
                                long j = jLongValue;
                                str = "_err";
                                c1374l = this.c;
                                R(c1374l);
                                int iO = U().o(str2, C1366j1.F) - 1;
                                C0819m.f(str2);
                                c1374l.h();
                                c1374l.i();
                                try {
                                    c1374l.P().execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '_ltv_%' order by set_timestamp desc limit ?,10);", new String[]{str2, str2, String.valueOf(iO)});
                                } catch (SQLiteException e) {
                                    c1374l.a.b().r().c("Error pruning currencies. appId", C1410s1.z(str2), e);
                                }
                                obj = null;
                                r4Var = new r4(str2, c1423vA.c, strConcat, c().a(), Long.valueOf(j));
                                str2 = str2;
                            }
                            c1374l2 = this.c;
                            R(c1374l2);
                            if (!c1374l2.x(r4Var)) {
                                b().r().d("Too many unique user properties are set. Ignoring user property. appId", C1410s1.z(str2), this.l.D().f(r4Var.c), r4Var.e);
                                h0().B(this.E, str2, 9, null, null, 0);
                            }
                        } else {
                            long j2 = jLongValue;
                            str = "_err";
                            c1374l = this.c;
                            R(c1374l);
                            int iO2 = U().o(str2, C1366j1.F) - 1;
                            C0819m.f(str2);
                            c1374l.h();
                            c1374l.i();
                            c1374l.P().execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '_ltv_%' order by set_timestamp desc limit ?,10);", new String[]{str2, str2, String.valueOf(iO2)});
                            obj = null;
                            r4Var = new r4(str2, c1423vA.c, strConcat, c().a(), Long.valueOf(j2));
                            str2 = str2;
                            c1374l2 = this.c;
                            R(c1374l2);
                            if (!c1374l2.x(r4Var)) {
                                b().r().d("Too many unique user properties are set. Ignoring user property. appId", C1410s1.z(str2), this.l.D().f(r4Var.c), r4Var.e);
                                h0().B(this.E, str2, 9, null, null, 0);
                            }
                        }
                    } else {
                        str = "_err";
                        obj = null;
                    }
                }
            } else {
                if (z) {
                    z = true;
                    strC0 = c1423vA.b.c0("currency");
                    if (z) {
                        dDoubleValue = c1423vA.b.Z("value").doubleValue() * 1000000.0d;
                        if (dDoubleValue == 0.0d) {
                            dDoubleValue = c1423vA.b.a0("value").longValue() * 1000000.0d;
                        }
                        if (dDoubleValue <= 9.223372036854776E18d) {
                        }
                        b().w().c("Data lost. Currency value is too big. appId", C1410s1.z(str2), Double.valueOf(dDoubleValue));
                        C1374l c1374l8 = this.c;
                        R(c1374l8);
                        c1374l8.o();
                        C1374l c1374l9 = this.c;
                        R(c1374l9);
                        c1374l9.f0();
                        return;
                    }
                    jNanoTime = jNanoTime;
                    jLongValue = c1423vA.b.a0("value").longValue();
                    if (TextUtils.isEmpty(strC0)) {
                        upperCase = strC0.toUpperCase(Locale.US);
                        if (upperCase.matches("[A-Z]{3}")) {
                            strConcat = "_ltv_".concat(upperCase);
                            C1374l c1374l10 = this.c;
                            R(c1374l10);
                            r4VarX = c1374l10.X(str2, strConcat);
                            if (r4VarX != null) {
                                obj2 = r4VarX.e;
                                if (obj2 instanceof Long) {
                                    long j3 = jLongValue;
                                    str = "_err";
                                    c1374l = this.c;
                                    R(c1374l);
                                    int iO3 = U().o(str2, C1366j1.F) - 1;
                                    C0819m.f(str2);
                                    c1374l.h();
                                    c1374l.i();
                                    c1374l.P().execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '_ltv_%' order by set_timestamp desc limit ?,10);", new String[]{str2, str2, String.valueOf(iO3)});
                                    obj = null;
                                    r4Var = new r4(str2, c1423vA.c, strConcat, c().a(), Long.valueOf(j3));
                                    str2 = str2;
                                } else {
                                    long jLongValue3 = ((Long) obj2).longValue();
                                    String str4 = c1423vA.c;
                                    long jA2 = c().a();
                                    Long lValueOf2 = Long.valueOf(jLongValue3 + jLongValue);
                                    str = "_err";
                                    r4Var = new r4(str2, str4, strConcat, jA2, lValueOf2);
                                    str2 = str2;
                                    obj = null;
                                }
                                c1374l2 = this.c;
                                R(c1374l2);
                                if (!c1374l2.x(r4Var)) {
                                    b().r().d("Too many unique user properties are set. Ignoring user property. appId", C1410s1.z(str2), this.l.D().f(r4Var.c), r4Var.e);
                                    h0().B(this.E, str2, 9, null, null, 0);
                                }
                            } else {
                                long j4 = jLongValue;
                                str = "_err";
                                c1374l = this.c;
                                R(c1374l);
                                int iO4 = U().o(str2, C1366j1.F) - 1;
                                C0819m.f(str2);
                                c1374l.h();
                                c1374l.i();
                                c1374l.P().execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '_ltv_%' order by set_timestamp desc limit ?,10);", new String[]{str2, str2, String.valueOf(iO4)});
                                obj = null;
                                r4Var = new r4(str2, c1423vA.c, strConcat, c().a(), Long.valueOf(j4));
                                str2 = str2;
                                c1374l2 = this.c;
                                R(c1374l2);
                                if (!c1374l2.x(r4Var)) {
                                    b().r().d("Too many unique user properties are set. Ignoring user property. appId", C1410s1.z(str2), this.l.D().f(r4Var.c), r4Var.e);
                                    h0().B(this.E, str2, 9, null, null, 0);
                                }
                            }
                        }
                    }
                } else {
                    jNanoTime = jNanoTime;
                }
                str = "_err";
                obj = null;
            }
            boolean zX = t4.X(c1423vA.a);
            boolean zEquals = str.equals(c1423vA.a);
            h0();
            C1413t c1413t = c1423vA.b;
            if (c1413t == null) {
                length = 0;
            } else {
                C1408s c1408s = new C1408s(c1413t);
                length = 0;
                while (c1408s.hasNext()) {
                    Object objB0 = c1413t.b0(c1408s.next());
                    if (objB0 instanceof Parcelable[]) {
                        length += (long) ((Parcelable[]) objB0).length;
                    }
                }
            }
            long j9 = length + 1;
            C1374l c1374l11 = this.c;
            R(c1374l11);
            String str5 = str2;
            C1364j c1364jU = c1374l11.U(F(), str5, j9, true, zX, false, zEquals, false);
            long j10 = c1364jU.b;
            U();
            long jIntValue = j10 - ((long) ((Integer) C1366j1.l.a(obj)).intValue());
            if (jIntValue > 0) {
                if (jIntValue % 1000 == 1) {
                    b().r().c("Data loss. Too many events logged. appId, count", C1410s1.z(str5), Long.valueOf(c1364jU.b));
                }
                C1374l c1374l12 = this.c;
                R(c1374l12);
                c1374l12.o();
                C1374l c1374l13 = this.c;
                R(c1374l13);
                c1374l13.f0();
                return;
            }
            if (zX) {
                long j11 = c1364jU.a;
                U();
                long jIntValue2 = j11 - ((long) ((Integer) C1366j1.n.a(obj)).intValue());
                if (jIntValue2 > 0) {
                    if (jIntValue2 % 1000 == 1) {
                        b().r().c("Data loss. Too many public events logged. appId, count", C1410s1.z(str5), Long.valueOf(c1364jU.a));
                    }
                    h0().B(this.E, str5, 16, "_ev", c1423vA.a, 0);
                    C1374l c1374l14 = this.c;
                    R(c1374l14);
                    c1374l14.o();
                    C1374l c1374l15 = this.c;
                    R(c1374l15);
                    c1374l15.f0();
                    return;
                }
            }
            if (zEquals) {
                long jMax = c1364jU.d - ((long) Math.max(0, Math.min(1000000, U().o(y4Var.a, C1366j1.m))));
                if (jMax > 0) {
                    if (jMax == 1) {
                        b().r().c("Too many error events logged. appId, count", C1410s1.z(str5), Long.valueOf(c1364jU.d));
                    }
                    C1374l c1374l16 = this.c;
                    R(c1374l16);
                    c1374l16.o();
                    C1374l c1374l17 = this.c;
                    R(c1374l17);
                    c1374l17.f0();
                    return;
                }
            }
            Bundle bundleY = c1423vA.b.Y();
            h0().C(bundleY, "_o", c1423vA.c);
            if (h0().T(str5)) {
                h0().C(bundleY, "_dbg", 1L);
                h0().C(bundleY, "_r", 1L);
            }
            if ("_s".equals(c1423vA.a)) {
                C1374l c1374l18 = this.c;
                R(c1374l18);
                r4 r4VarX2 = c1374l18.X(y4Var.a, "_sno");
                if (r4VarX2 != null && (r4VarX2.e instanceof Long)) {
                    h0().C(bundleY, "_sno", r4VarX2.e);
                }
            }
            C1374l c1374l19 = this.c;
            R(c1374l19);
            C0819m.f(str5);
            c1374l19.h();
            c1374l19.i();
            try {
                SQLiteDatabase sQLiteDatabaseP = c1374l19.P();
                int iMin = Math.min(1000000, c1374l19.a.z().o(str5, C1366j1.q));
                i = 0;
                try {
                    jDelete = sQLiteDatabaseP.delete("raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str5, String.valueOf(Math.max(0, iMin))});
                } catch (SQLiteException e2) {
                    e = e2;
                    c1374l19.a.b().r().c("Error deleting over the limit events. appId", C1410s1.z(str5), e);
                    jDelete = 0;
                }
            } catch (SQLiteException e3) {
                e = e3;
                i = 0;
            }
            if (jDelete > 0) {
                b().w().c("Data lost. Too many events stored on disk, deleted. appId", C1410s1.z(str5), Long.valueOf(jDelete));
            }
            int i3 = i;
            C1399q c1399q2 = new C1399q(this.l, c1423vA.c, str5, c1423vA.a, c1423vA.d, 0L, bundleY);
            C1374l c1374l20 = this.c;
            R(c1374l20);
            r rVarV = c1374l20.V(str5, c1399q2.b);
            if (rVarV == null) {
                C1374l c1374l21 = this.c;
                R(c1374l21);
                if (c1374l21.O(str5) >= U().l(str5) && zX) {
                    b().r().d("Too many event names used, ignoring event. appId, name, supported count", C1410s1.z(str5), this.l.D().d(c1399q2.b), Integer.valueOf(U().l(str5)));
                    h0().B(this.E, str5, 8, null, null, 0);
                    C1374l c1374l22 = this.c;
                    R(c1374l22);
                    c1374l22.f0();
                    return;
                }
                rVar = new r(str5, c1399q2.b, 0L, 0L, 0L, c1399q2.d, 0L, null, null, null, null);
                c1399q = c1399q2;
            } else {
                C1399q c1399qA = c1399q2.a(this.l, rVarV.f);
                r rVarC = rVarV.c(c1399qA.d);
                c1399q = c1399qA;
                rVar = rVarC;
            }
            C1374l c1374l23 = this.c;
            R(c1374l23);
            c1374l23.q(rVar);
            a().h();
            g();
            C0819m.l(c1399q);
            C0819m.l(y4Var);
            C0819m.f(c1399q.a);
            C0819m.a(c1399q.a.equals(y4Var.a));
            com.google.android.gms.internal.measurement.E1 e1L1 = com.google.android.gms.internal.measurement.F1.L1();
            e1L1.g0(1);
            e1L1.b0("android");
            if (!TextUtils.isEmpty(y4Var.a)) {
                e1L1.y(y4Var.a);
            }
            if (!TextUtils.isEmpty(y4Var.d)) {
                e1L1.A(y4Var.d);
            }
            if (!TextUtils.isEmpty(y4Var.c)) {
                e1L1.B(y4Var.c);
            }
            n6.b();
            if (U().B(null, C1366j1.A0) && !TextUtils.isEmpty(y4Var.x)) {
                e1L1.k0(y4Var.x);
            }
            long j12 = y4Var.j;
            if (j12 != -2147483648L) {
                e1L1.C((int) j12);
            }
            e1L1.X(y4Var.e);
            if (!TextUtils.isEmpty(y4Var.b)) {
                e1L1.W(y4Var.b);
            }
            e1L1.I(V((String) C0819m.l(y4Var.a)).c(C0755b.b(y4Var.v)).h());
            if (e1L1.t0().isEmpty() && !TextUtils.isEmpty(y4Var.q)) {
                e1L1.x(y4Var.q);
            }
            long j13 = y4Var.f;
            if (j13 != 0) {
                e1L1.J(j13);
            }
            e1L1.M(y4Var.s);
            o4 o4Var = this.g;
            R(o4Var);
            Map mapC = C1366j1.c(o4Var.b.l.f());
            if (mapC != null && !mapC.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                int iIntValue = ((Integer) C1366j1.Q.a(null)).intValue();
                for (Map.Entry entry : mapC.entrySet()) {
                    if (((String) entry.getKey()).startsWith("measurement.id.")) {
                        try {
                            int i4 = Integer.parseInt((String) entry.getValue());
                            if (i4 != 0) {
                                arrayList2.add(Integer.valueOf(i4));
                                if (arrayList2.size() >= iIntValue) {
                                    o4Var.a.b().w().b("Too many experiment IDs. Number of IDs", Integer.valueOf(arrayList2.size()));
                                    break;
                                }
                                continue;
                            } else {
                                continue;
                            }
                        } catch (NumberFormatException e4) {
                            o4Var.a.b().w().b("Experiment ID NumberFormatException", e4);
                        }
                    }
                }
                arrayList = arrayList2.isEmpty() ? null : arrayList2;
            }
            if (arrayList != null) {
                e1L1.D0(arrayList);
            }
            C0755b c0755bC = V((String) C0819m.l(y4Var.a)).c(C0755b.b(y4Var.v));
            EnumC0754a enumC0754a = EnumC0754a.AD_STORAGE;
            if (c0755bC.i(enumC0754a) && (!U().B(null, C1366j1.l0) || y4Var.o)) {
                Pair pairN = this.i.n(y4Var.a, c0755bC);
                if (!TextUtils.isEmpty((CharSequence) pairN.first) && y4Var.o) {
                    e1L1.h0((String) pairN.first);
                    Object obj3 = pairN.second;
                    if (obj3 != null) {
                        e1L1.Z(((Boolean) obj3).booleanValue());
                    }
                }
            }
            this.l.A().k();
            e1L1.K(Build.MODEL);
            this.l.A().k();
            e1L1.a0(Build.VERSION.RELEASE);
            e1L1.m0((int) this.l.A().p());
            e1L1.q0(this.l.A().q());
            if (this.l.o()) {
                e1L1.s0();
                if (!TextUtils.isEmpty(null)) {
                    e1L1.L(null);
                }
            }
            C1374l c1374l24 = this.c;
            R(c1374l24);
            C1406r2 c1406r2R2 = c1374l24.R(y4Var.a);
            if (c1406r2R2 == null) {
                c1406r2R2 = new C1406r2(this.l, y4Var.a);
                c1406r2R2.h(i0(c0755bC));
                c1406r2R2.v(y4Var.k);
                c1406r2R2.w(y4Var.b);
                if (c0755bC.i(enumC0754a)) {
                    c1406r2R2.F(this.i.o(y4Var.a, y4Var.o));
                }
                c1406r2R2.B(0L);
                c1406r2R2.C(0L);
                c1406r2R2.z(0L);
                c1406r2R2.j(y4Var.c);
                c1406r2R2.k(y4Var.j);
                c1406r2R2.i(y4Var.d);
                c1406r2R2.x(y4Var.e);
                c1406r2R2.s(y4Var.f);
                c1406r2R2.D(y4Var.h);
                c1406r2R2.t(y4Var.s);
                C1374l c1374l25 = this.c;
                R(c1374l25);
                c1374l25.p(c1406r2R2);
            }
            if (c0755bC.i(EnumC0754a.ANALYTICS_STORAGE) && !TextUtils.isEmpty(c1406r2R2.e0())) {
                e1L1.z((String) C0819m.l(c1406r2R2.e0()));
            }
            if (!TextUtils.isEmpty(c1406r2R2.h0())) {
                e1L1.V((String) C0819m.l(c1406r2R2.h0()));
            }
            C1374l c1374l26 = this.c;
            R(c1374l26);
            List listC0 = c1374l26.c0(y4Var.a);
            for (int i9 = i3; i9 < listC0.size(); i9++) {
                com.google.android.gms.internal.measurement.N1 n1Z = com.google.android.gms.internal.measurement.O1.z();
                n1Z.A(((r4) listC0.get(i9)).c);
                n1Z.B(((r4) listC0.get(i9)).d);
                o4 o4Var2 = this.g;
                R(o4Var2);
                o4Var2.K(n1Z, ((r4) listC0.get(i9)).e);
                e1L1.H0(n1Z);
            }
            try {
                C1374l c1374l27 = this.c;
                R(c1374l27);
                com.google.android.gms.internal.measurement.F1 f1 = (com.google.android.gms.internal.measurement.F1) e1L1.s();
                c1374l27.h();
                c1374l27.i();
                C0819m.l(f1);
                C0819m.f(f1.P1());
                byte[] bArrI = f1.i();
                o4 o4Var3 = c1374l27.b.g;
                R(o4Var3);
                long jX = o4Var3.x(bArrI);
                ContentValues contentValues = new ContentValues();
                contentValues.put("app_id", f1.P1());
                contentValues.put("metadata_fingerprint", Long.valueOf(jX));
                contentValues.put("metadata", bArrI);
                try {
                    c1374l27.P().insertWithOnConflict("raw_events_metadata", null, contentValues, 4);
                    C1374l c1374l28 = this.c;
                    R(c1374l28);
                    C1408s c1408s2 = new C1408s(c1399q.f);
                    while (true) {
                        if (!c1408s2.hasNext()) {
                            Q1 q4 = this.a;
                            R(q4);
                            boolean zE = q4.E(c1399q.a, c1399q.b);
                            C1374l c1374l29 = this.c;
                            R(c1374l29);
                            C1364j c1364jT = c1374l29.T(F(), c1399q.a, false, false, false, false, false);
                            if (!zE || c1364jT.e >= U().o(c1399q.a, C1366j1.p)) {
                                i2 = i3;
                                break;
                            }
                        } else if ("_r".equals(c1408s2.next())) {
                        }
                        i2 = 1;
                        break;
                    }
                    c1374l28.h();
                    c1374l28.i();
                    C0819m.l(c1399q);
                    C0819m.f(c1399q.a);
                    o4 o4Var4 = c1374l28.b.g;
                    R(o4Var4);
                    byte[] bArrI2 = o4Var4.B(c1399q).i();
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("app_id", c1399q.a);
                    contentValues2.put("name", c1399q.b);
                    contentValues2.put("timestamp", Long.valueOf(c1399q.d));
                    contentValues2.put("metadata_fingerprint", Long.valueOf(jX));
                    contentValues2.put("data", bArrI2);
                    contentValues2.put("realtime", Integer.valueOf(i2));
                    try {
                        if (c1374l28.P().insert("raw_events", null, contentValues2) == -1) {
                            c1374l28.a.b().r().b("Failed to insert raw event (got -1). appId", C1410s1.z(c1399q.a));
                        } else {
                            this.o = 0L;
                        }
                    } catch (SQLiteException e9) {
                        c1374l28.a.b().r().c("Error storing raw event. appId", C1410s1.z(c1399q.a), e9);
                    }
                    C1374l c1374l30 = this.c;
                    R(c1374l30);
                    c1374l30.o();
                    C1374l c1374l31 = this.c;
                    R(c1374l31);
                    c1374l31.f0();
                    M();
                    b().v().b("Background event processing time, ms", Long.valueOf(((System.nanoTime() - jNanoTime) + 500000) / 1000000));
                } catch (SQLiteException e10) {
                    c1374l27.a.b().r().c("Error storing raw event metadata. appId", C1410s1.z(f1.P1()), e10);
                    throw e10;
                }
            } catch (IOException e11) {
                b().r().c("Data loss. Failed to insert raw event metadata. appId", C1410s1.z(e1L1.s0()), e11);
            }
        } catch (Throwable th) {
            C1374l c1374l32 = this.c;
            R(c1374l32);
            c1374l32.f0();
            throw th;
        }
    }

    @VisibleForTesting
    final boolean E() {
        a().h();
        FileLock fileLock = this.v;
        if (fileLock != null && fileLock.isValid()) {
            b().v().a("Storage concurrent access okay");
            return true;
        }
        this.c.a.z();
        try {
            FileChannel channel = new RandomAccessFile(new File(this.l.f().getFilesDir(), "google_app_measurement.db"), "rw").getChannel();
            this.w = channel;
            FileLock fileLockTryLock = channel.tryLock();
            this.v = fileLockTryLock;
            if (fileLockTryLock != null) {
                b().v().a("Storage concurrent access okay");
                return true;
            }
            b().r().a("Storage concurrent data access panic");
            return false;
        } catch (FileNotFoundException e) {
            b().r().b("Failed to acquire storage lock", e);
            return false;
        } catch (IOException e2) {
            b().r().b("Failed to access storage lock file", e2);
            return false;
        } catch (OverlappingFileLockException e3) {
            b().w().b("Storage lock already acquired", e3);
            return false;
        }
    }

    final long F() {
        long jA = c().a();
        J3 j3 = this.i;
        j3.i();
        j3.h();
        long jA2 = j3.i.a();
        if (jA2 == 0) {
            jA2 = ((long) j3.a.N().u().nextInt(86400000)) + 1;
            j3.i.b(jA2);
        }
        return ((((jA + jA2) / 1000) / 60) / 60) / 24;
    }

    final C1406r2 S(y4 y4Var) {
        a().h();
        g();
        C0819m.l(y4Var);
        C0819m.f(y4Var.a);
        C0919h6.b();
        T4.z zVar = null;
        if (U().B(y4Var.a, C1366j1.C0) && !y4Var.w.isEmpty()) {
            this.B.put(y4Var.a, new l4(this, y4Var.w));
        }
        C1374l c1374l = this.c;
        R(c1374l);
        C1406r2 c1406r2R = c1374l.R(y4Var.a);
        C0755b c0755bC = V(y4Var.a).c(C0755b.b(y4Var.v));
        EnumC0754a enumC0754a = EnumC0754a.AD_STORAGE;
        String strO = c0755bC.i(enumC0754a) ? this.i.o(y4Var.a, y4Var.o) : "";
        if (c1406r2R == null) {
            c1406r2R = new C1406r2(this.l, y4Var.a);
            if (c0755bC.i(EnumC0754a.ANALYTICS_STORAGE)) {
                c1406r2R.h(i0(c0755bC));
            }
            if (c0755bC.i(enumC0754a)) {
                c1406r2R.F(strO);
            }
        } else if (c0755bC.i(enumC0754a) && strO != null && !strO.equals(c1406r2R.a())) {
            c1406r2R.F(strO);
            if ((!U().B(null, C1366j1.l0) || y4Var.o) && !"00000000-0000-0000-0000-000000000000".equals(this.i.n(y4Var.a, c0755bC).first)) {
                c1406r2R.h(i0(c0755bC));
                C1374l c1374l2 = this.c;
                R(c1374l2);
                if (c1374l2.X(y4Var.a, "_id") != null) {
                    C1374l c1374l3 = this.c;
                    R(c1374l3);
                    if (c1374l3.X(y4Var.a, "_lair") == null) {
                        r4 r4Var = new r4(y4Var.a, "auto", "_lair", c().a(), 1L);
                        C1374l c1374l4 = this.c;
                        R(c1374l4);
                        c1374l4.x(r4Var);
                    }
                }
            }
        } else if (TextUtils.isEmpty(c1406r2R.e0()) && c0755bC.i(EnumC0754a.ANALYTICS_STORAGE)) {
            c1406r2R.h(i0(c0755bC));
        }
        c1406r2R.w(y4Var.b);
        c1406r2R.f(y4Var.q);
        if (!TextUtils.isEmpty(y4Var.k)) {
            c1406r2R.v(y4Var.k);
        }
        long j = y4Var.e;
        if (j != 0) {
            c1406r2R.x(j);
        }
        if (!TextUtils.isEmpty(y4Var.c)) {
            c1406r2R.j(y4Var.c);
        }
        c1406r2R.k(y4Var.j);
        String str = y4Var.d;
        if (str != null) {
            c1406r2R.i(str);
        }
        c1406r2R.s(y4Var.f);
        c1406r2R.D(y4Var.h);
        if (!TextUtils.isEmpty(y4Var.g)) {
            c1406r2R.y(y4Var.g);
        }
        c1406r2R.g(y4Var.o);
        c1406r2R.E(y4Var.r);
        c1406r2R.t(y4Var.s);
        n6.b();
        if (U().B(null, C1366j1.A0)) {
            c1406r2R.H(y4Var.x);
        }
        B5.b();
        if (U().B(null, C1366j1.s0)) {
            c1406r2R.G(y4Var.t);
        } else {
            B5.b();
            if (U().B(null, C1366j1.r0)) {
                c1406r2R.G(null);
            }
        }
        if (c1406r2R.K()) {
            C1374l c1374l5 = this.c;
            R(c1374l5);
            c1374l5.p(c1406r2R);
        }
        return c1406r2R;
    }

    public final C1319b T() {
        C1319b c1319b = this.f;
        R(c1319b);
        return c1319b;
    }

    public final C1354h U() {
        return ((W1) C0819m.l(this.l)).z();
    }

    final C0755b V(String str) {
        String string;
        C0755b c0755b = C0755b.b;
        a().h();
        g();
        C0755b c0755b2 = (C0755b) this.A.get(str);
        if (c0755b2 != null) {
            return c0755b2;
        }
        C1374l c1374l = this.c;
        R(c1374l);
        C0819m.l(str);
        c1374l.h();
        c1374l.i();
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = c1374l.P().rawQuery("select consent_state from consent_settings where app_id=? limit 1;", new String[]{str});
                if (cursorRawQuery.moveToFirst()) {
                    string = cursorRawQuery.getString(0);
                    cursorRawQuery.close();
                } else {
                    cursorRawQuery.close();
                    string = "G1";
                }
                C0755b c0755bB = C0755b.b(string);
                A(str, c0755bB);
                return c0755bB;
            } catch (SQLiteException e) {
                c1374l.a.b().r().c("Database error", "select consent_state from consent_settings where app_id=? limit 1;", e);
                throw e;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    public final C1374l W() {
        C1374l c1374l = this.c;
        R(c1374l);
        return c1374l;
    }

    public final C1386n1 X() {
        return this.l.D();
    }

    public final C1440y1 Y() {
        C1440y1 c1440y1 = this.b;
        R(c1440y1);
        return c1440y1;
    }

    public final A1 Z() {
        A1 a1 = this.d;
        if (a1 != null) {
            return a1;
        }
        throw new IllegalStateException("Network broadcast receiver not created");
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC1402q2
    public final U1 a() {
        return ((W1) C0819m.l(this.l)).a();
    }

    public final Q1 a0() {
        Q1 q1 = this.a;
        R(q1);
        return q1;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC1402q2
    public final C1410s1 b() {
        return ((W1) C0819m.l(this.l)).b();
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC1402q2
    public final B4.e c() {
        return ((W1) C0819m.l(this.l)).c();
    }

    final W1 c0() {
        return this.l;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC1402q2
    public final C1325c d() {
        throw null;
    }

    public final Y2 d0() {
        Y2 y2 = this.h;
        R(y2);
        return y2;
    }

    @VisibleForTesting
    final void e() {
        a().h();
        g();
        if (this.n) {
            return;
        }
        this.n = true;
        if (E()) {
            FileChannel fileChannel = this.w;
            a().h();
            int i = 0;
            if (fileChannel == null || !fileChannel.isOpen()) {
                b().r().a("Bad channel to read from");
            } else {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
                try {
                    fileChannel.position(0L);
                    int i2 = fileChannel.read(byteBufferAllocate);
                    if (i2 == 4) {
                        byteBufferAllocate.flip();
                        i = byteBufferAllocate.getInt();
                    } else if (i2 != -1) {
                        b().w().b("Unexpected data length. Bytes read", Integer.valueOf(i2));
                    }
                } catch (IOException e) {
                    b().r().b("Failed to read from channel", e);
                }
            }
            int iP = this.l.B().p();
            a().h();
            if (i > iP) {
                b().r().c("Panic: can't downgrade version. Previous, current version", Integer.valueOf(i), Integer.valueOf(iP));
                return;
            }
            if (i < iP) {
                FileChannel fileChannel2 = this.w;
                a().h();
                if (fileChannel2 == null || !fileChannel2.isOpen()) {
                    b().r().a("Bad channel to read from");
                } else {
                    ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(4);
                    byteBufferAllocate2.putInt(iP);
                    byteBufferAllocate2.flip();
                    try {
                        fileChannel2.truncate(0L);
                        fileChannel2.write(byteBufferAllocate2);
                        fileChannel2.force(true);
                        if (fileChannel2.size() != 4) {
                            b().r().b("Error writing to channel. Bytes written", Long.valueOf(fileChannel2.size()));
                        }
                        b().v().c("Storage version upgraded. Previous, current version", Integer.valueOf(i), Integer.valueOf(iP));
                        return;
                    } catch (IOException e2) {
                        b().r().b("Failed to write to channel", e2);
                    }
                }
                b().r().c("Storage version upgrade failed. Previous, current version", Integer.valueOf(i), Integer.valueOf(iP));
            }
        }
    }

    public final J3 e0() {
        return this.i;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC1402q2
    public final Context f() {
        return this.l.f();
    }

    final void g() {
        if (!this.m) {
            throw new IllegalStateException("UploadController is not initialized");
        }
    }

    public final o4 g0() {
        o4 o4Var = this.g;
        R(o4Var);
        return o4Var;
    }

    final void h(String str, com.google.android.gms.internal.measurement.E1 e1) {
        int iW;
        int iIndexOf;
        C0919h6.b();
        if (U().B(str, C1366j1.v0)) {
            Q1 q1 = this.a;
            R(q1);
            Set setY = q1.y(str);
            if (setY != null) {
                e1.E0(setY);
            }
        }
        if (U().B(str, C1366j1.x0)) {
            Q1 q2 = this.a;
            R(q2);
            if (q2.J(str)) {
                e1.L0();
            }
            Q1 q3 = this.a;
            R(q3);
            if (q3.M(str)) {
                if (U().B(str, C1366j1.H0)) {
                    String strU0 = e1.u0();
                    if (!TextUtils.isEmpty(strU0) && (iIndexOf = strU0.indexOf(".")) != -1) {
                        e1.a0(strU0.substring(0, iIndexOf));
                    }
                } else {
                    e1.Q0();
                }
            }
        }
        if (U().B(str, C1366j1.y0)) {
            Q1 q4 = this.a;
            R(q4);
            if (q4.N(str) && (iW = o4.w(e1, "_id")) != -1) {
                e1.w(iW);
            }
        }
        if (U().B(str, C1366j1.z0)) {
            Q1 q9 = this.a;
            R(q9);
            if (q9.L(str)) {
                e1.M0();
            }
        }
        if (U().B(str, C1366j1.C0)) {
            Q1 q10 = this.a;
            R(q10);
            if (q10.I(str)) {
                e1.J0();
                if (U().B(str, C1366j1.D0)) {
                    l4 l4Var = (l4) this.B.get(str);
                    if (l4Var == null || l4Var.b + U().r(str, C1366j1.T) < c().c()) {
                        l4Var = new l4(this);
                        this.B.put(str, l4Var);
                    }
                    e1.S(l4Var.a);
                }
            }
        }
        if (U().B(str, C1366j1.E0)) {
            Q1 q11 = this.a;
            R(q11);
            if (q11.K(str)) {
                e1.U0();
            }
        }
    }

    public final t4 h0() {
        return ((W1) C0819m.l(this.l)).N();
    }

    final void i(C1406r2 c1406r2) {
        S.a aVar;
        S.a aVar2;
        a().h();
        if (TextUtils.isEmpty(c1406r2.i0()) && TextUtils.isEmpty(c1406r2.b0())) {
            n((String) C0819m.l(c1406r2.d0()), 204, null, null, null);
            return;
        }
        C1330c4 c1330c4 = this.j;
        Uri.Builder builder = new Uri.Builder();
        String strI0 = c1406r2.i0();
        if (TextUtils.isEmpty(strI0)) {
            strI0 = c1406r2.b0();
        }
        S.a aVar3 = null;
        Uri.Builder builderAppendQueryParameter = builder.scheme((String) C1366j1.f.a(null)).encodedAuthority((String) C1366j1.g.a(null)).path("config/app/".concat(String.valueOf(strI0))).appendQueryParameter("platform", "android");
        c1330c4.a.z().q();
        builderAppendQueryParameter.appendQueryParameter("gmp_version", String.valueOf(68000L)).appendQueryParameter("runtime_version", "0");
        C0919h6.b();
        if (!c1330c4.a.z().B(c1406r2.d0(), C1366j1.t0)) {
            builder.appendQueryParameter("app_instance_id", c1406r2.e0());
        }
        String string = builder.build().toString();
        try {
            String str = (String) C0819m.l(c1406r2.d0());
            URL url = new URL(string);
            b().v().b("Fetching remote configuration", str);
            Q1 q1 = this.a;
            R(q1);
            C0906g1 c0906g1T = q1.t(str);
            Q1 q2 = this.a;
            R(q2);
            String strV = q2.v(str);
            if (c0906g1T == null) {
                aVar = aVar3;
            } else {
                if (TextUtils.isEmpty(strV)) {
                    aVar2 = null;
                } else {
                    aVar2 = new S.a();
                    aVar2.put("If-Modified-Since", strV);
                }
                C0919h6.b();
                if (U().B(null, C1366j1.F0)) {
                    Q1 q3 = this.a;
                    R(q3);
                    String strU = q3.u(str);
                    if (!TextUtils.isEmpty(strU)) {
                        if (aVar2 == null) {
                            aVar2 = new S.a();
                        }
                        aVar3 = aVar2;
                        aVar3.put("If-None-Match", strU);
                        aVar = aVar3;
                    }
                }
                aVar = aVar2;
            }
            this.s = true;
            C1440y1 c1440y1 = this.b;
            R(c1440y1);
            C1348f4 c1348f4 = new C1348f4(this);
            c1440y1.h();
            c1440y1.i();
            C0819m.l(url);
            C0819m.l(c1348f4);
            c1440y1.a.a().y(new RunnableC1430w1(c1440y1, str, url, null, aVar, c1348f4));
        } catch (MalformedURLException unused) {
            b().r().c("Failed to parse config URL. Not fetching. appId", C1410s1.z(c1406r2.d0()), string);
        }
    }

    final String i0(C0755b c0755b) {
        if (!c0755b.i(EnumC0754a.ANALYTICS_STORAGE)) {
            return null;
        }
        byte[] bArr = new byte[16];
        h0().u().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    final void j(C1423v c1423v, y4 y4Var) {
        List<C1331d> listB0;
        List<C1331d> listB1;
        List<C1331d> listB2;
        String str;
        C0819m.l(y4Var);
        C0819m.f(y4Var.a);
        a().h();
        g();
        String str2 = y4Var.a;
        long j = c1423v.d;
        C0943k6.b();
        Z2 z2 = null;
        if (U().B(null, C1366j1.m0)) {
            C1415t1 c1415t1B = C1415t1.b(c1423v);
            a().h();
            if (this.C != null && (str = this.D) != null && str.equals(str2)) {
                z2 = this.C;
            }
            t4.y(z2, c1415t1B.d, false);
            c1423v = c1415t1B.a();
        }
        R(this.g);
        if (o4.m(c1423v, y4Var)) {
            if (!y4Var.h) {
                S(y4Var);
                return;
            }
            List list = y4Var.t;
            if (list != null) {
                if (!list.contains(c1423v.a)) {
                    b().q().d("Dropping non-safelisted event. appId, event name, origin", str2, c1423v.a, c1423v.c);
                    return;
                } else {
                    Bundle bundleY = c1423v.b.Y();
                    bundleY.putLong("ga_safelisted", 1L);
                    c1423v = new C1423v(c1423v.a, new C1413t(bundleY), c1423v.c, c1423v.d);
                }
            }
            C1374l c1374l = this.c;
            R(c1374l);
            c1374l.e0();
            try {
                C1374l c1374l2 = this.c;
                R(c1374l2);
                C0819m.f(str2);
                c1374l2.h();
                c1374l2.i();
                if (j < 0) {
                    c1374l2.a.b().w().c("Invalid time querying timed out conditional properties", C1410s1.z(str2), Long.valueOf(j));
                    listB0 = Collections.EMPTY_LIST;
                } else {
                    listB0 = c1374l2.b0("active=0 and app_id=? and abs(? - creation_timestamp) > trigger_timeout", new String[]{str2, String.valueOf(j)});
                }
                for (C1331d c1331d : listB0) {
                    if (c1331d != null) {
                        b().v().d("User property timed out", c1331d.a, this.l.D().f(c1331d.c.b), c1331d.c.zza());
                        C1423v c1423v2 = c1331d.g;
                        if (c1423v2 != null) {
                            D(new C1423v(c1423v2, j), y4Var);
                        }
                        C1374l c1374l3 = this.c;
                        R(c1374l3);
                        c1374l3.J(str2, c1331d.c.b);
                    }
                }
                C1374l c1374l4 = this.c;
                R(c1374l4);
                C0819m.f(str2);
                c1374l4.h();
                c1374l4.i();
                if (j < 0) {
                    c1374l4.a.b().w().c("Invalid time querying expired conditional properties", C1410s1.z(str2), Long.valueOf(j));
                    listB1 = Collections.EMPTY_LIST;
                } else {
                    listB1 = c1374l4.b0("active<>0 and app_id=? and abs(? - triggered_timestamp) > time_to_live", new String[]{str2, String.valueOf(j)});
                }
                ArrayList arrayList = new ArrayList(listB1.size());
                for (C1331d c1331d2 : listB1) {
                    if (c1331d2 != null) {
                        b().v().d("User property expired", c1331d2.a, this.l.D().f(c1331d2.c.b), c1331d2.c.zza());
                        C1374l c1374l5 = this.c;
                        R(c1374l5);
                        c1374l5.m(str2, c1331d2.c.b);
                        C1423v c1423v3 = c1331d2.k;
                        if (c1423v3 != null) {
                            arrayList.add(c1423v3);
                        }
                        C1374l c1374l6 = this.c;
                        R(c1374l6);
                        c1374l6.J(str2, c1331d2.c.b);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    D(new C1423v((C1423v) it.next(), j), y4Var);
                }
                C1374l c1374l7 = this.c;
                R(c1374l7);
                String str3 = c1423v.a;
                C0819m.f(str2);
                C0819m.f(str3);
                c1374l7.h();
                c1374l7.i();
                if (j < 0) {
                    c1374l7.a.b().w().d("Invalid time querying triggered conditional properties", C1410s1.z(str2), c1374l7.a.D().d(str3), Long.valueOf(j));
                    listB2 = Collections.EMPTY_LIST;
                } else {
                    listB2 = c1374l7.b0("active=0 and app_id=? and trigger_event_name=? and abs(? - creation_timestamp) <= trigger_timeout", new String[]{str2, str3, String.valueOf(j)});
                }
                ArrayList arrayList2 = new ArrayList(listB2.size());
                for (C1331d c1331d3 : listB2) {
                    if (c1331d3 != null) {
                        p4 p4Var = c1331d3.c;
                        r4 r4Var = new r4((String) C0819m.l(c1331d3.a), c1331d3.b, p4Var.b, j, C0819m.l(p4Var.zza()));
                        C1374l c1374l8 = this.c;
                        R(c1374l8);
                        if (c1374l8.x(r4Var)) {
                            b().v().d("User property triggered", c1331d3.a, this.l.D().f(r4Var.c), r4Var.e);
                        } else {
                            b().r().d("Too many active user properties, ignoring", C1410s1.z(c1331d3.a), this.l.D().f(r4Var.c), r4Var.e);
                        }
                        C1423v c1423v4 = c1331d3.i;
                        if (c1423v4 != null) {
                            arrayList2.add(c1423v4);
                        }
                        c1331d3.c = new p4(r4Var);
                        c1331d3.e = true;
                        C1374l c1374l9 = this.c;
                        R(c1374l9);
                        c1374l9.w(c1331d3);
                    }
                }
                D(c1423v, y4Var);
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    D(new C1423v((C1423v) it2.next(), j), y4Var);
                }
                C1374l c1374l10 = this.c;
                R(c1374l10);
                c1374l10.o();
            } finally {
                C1374l c1374l11 = this.c;
                R(c1374l11);
                c1374l11.f0();
            }
        }
    }

    final String j0(y4 y4Var) {
        try {
            return (String) a().s(new g4(this, y4Var)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            b().r().c("Failed to get app instance id. appId", C1410s1.z(y4Var.a), e);
            return null;
        }
    }

    final void k(C1423v c1423v, String str) {
        C1374l c1374l = this.c;
        R(c1374l);
        C1406r2 c1406r2R = c1374l.R(str);
        if (c1406r2R == null || TextUtils.isEmpty(c1406r2R.g0())) {
            b().q().b("No app data available; dropping event", str);
            return;
        }
        Boolean boolJ = J(c1406r2R);
        if (boolJ == null) {
            if (!"_ui".equals(c1423v.a)) {
                b().w().b("Could not find package. appId", C1410s1.z(str));
            }
        } else if (!boolJ.booleanValue()) {
            b().r().b("App version does not match; dropping event. appId", C1410s1.z(str));
            return;
        }
        String strI0 = c1406r2R.i0();
        String strG0 = c1406r2R.g0();
        long jL = c1406r2R.L();
        String strF0 = c1406r2R.f0();
        long jW = c1406r2R.W();
        long jT = c1406r2R.T();
        boolean zJ = c1406r2R.J();
        String strH0 = c1406r2R.h0();
        c1406r2R.A();
        l(c1423v, new y4(str, strI0, strG0, jL, strF0, jW, jT, (String) null, zJ, false, strH0, 0L, 0L, 0, c1406r2R.I(), false, c1406r2R.b0(), c1406r2R.a0(), c1406r2R.U(), c1406r2R.c(), (String) null, V(str).h(), "", (String) null));
    }

    final void l(C1423v c1423v, y4 y4Var) {
        C0819m.f(y4Var.a);
        C1415t1 c1415t1B = C1415t1.b(c1423v);
        t4 t4VarH0 = h0();
        Bundle bundle = c1415t1B.d;
        C1374l c1374l = this.c;
        R(c1374l);
        t4VarH0.z(bundle, c1374l.Q(y4Var.a));
        h0().A(c1415t1B, U().n(y4Var.a));
        C1423v c1423vA = c1415t1B.a();
        if ("_cmp".equals(c1423vA.a) && "referrer API v2".equals(c1423vA.b.c0("_cis"))) {
            String strC0 = c1423vA.b.c0("gclid");
            if (!TextUtils.isEmpty(strC0)) {
                B(new p4("_lgclid", c1423vA.d, strC0, "auto"), y4Var);
            }
        }
        j(c1423vA, y4Var);
    }

    final void l0(Runnable runnable) {
        a().h();
        if (this.p == null) {
            this.p = new ArrayList();
        }
        this.p.add(runnable);
    }

    final void m() {
        this.r++;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0047 A[PHI: r10
  0x0047: PHI (r10v11 int) = (r10v2 int), (r10v0 int) binds: [B:15:0x0049, B:12:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:16:0x004b  */
    /* JADX WARN: Code duplicated, block: B:49:0x0109  */
    /* JADX WARN: Code duplicated, block: B:67:0x0159 A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:8:0x0030, B:18:0x004e, B:75:0x0190, B:25:0x006b, B:30:0x00bd, B:29:0x00ae, B:33:0x00c5, B:36:0x00d1, B:38:0x00d7, B:40:0x00df, B:43:0x00f0, B:46:0x00fc, B:48:0x0102, B:53:0x010f, B:65:0x0144, B:67:0x0159, B:69:0x0178, B:71:0x0183, B:73:0x0189, B:74:0x018d, B:68:0x0167, B:59:0x0128, B:61:0x0133), top: B:81:0x0030, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0167 A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:8:0x0030, B:18:0x004e, B:75:0x0190, B:25:0x006b, B:30:0x00bd, B:29:0x00ae, B:33:0x00c5, B:36:0x00d1, B:38:0x00d7, B:40:0x00df, B:43:0x00f0, B:46:0x00fc, B:48:0x0102, B:53:0x010f, B:65:0x0144, B:67:0x0159, B:69:0x0178, B:71:0x0183, B:73:0x0189, B:74:0x018d, B:68:0x0167, B:59:0x0128, B:61:0x0133), top: B:81:0x0030, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x018d A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:8:0x0030, B:18:0x004e, B:75:0x0190, B:25:0x006b, B:30:0x00bd, B:29:0x00ae, B:33:0x00c5, B:36:0x00d1, B:38:0x00d7, B:40:0x00df, B:43:0x00f0, B:46:0x00fc, B:48:0x0102, B:53:0x010f, B:65:0x0144, B:67:0x0159, B:69:0x0178, B:71:0x0183, B:73:0x0189, B:74:0x018d, B:68:0x0167, B:59:0x0128, B:61:0x0133), top: B:81:0x0030, outer: #1 }] */
    @VisibleForTesting
    final void n(String str, int i, Throwable th, byte[] bArr, Map map) {
        boolean z;
        String str2;
        C1374l c1374l;
        C1440y1 c1440y1;
        a().h();
        g();
        C0819m.f(str);
        if (bArr == null) {
            try {
                bArr = new byte[0];
            } catch (Throwable th2) {
                this.s = false;
                K();
                throw th2;
            }
        }
        C1401q1 c1401q1V = b().v();
        Integer numValueOf = Integer.valueOf(bArr.length);
        c1401q1V.b("onConfigFetched. Response size", numValueOf);
        C1374l c1374l2 = this.c;
        R(c1374l2);
        c1374l2.e0();
        try {
            C1374l c1374l3 = this.c;
            R(c1374l3);
            C1406r2 c1406r2R = c1374l3.R(str);
            if (i == 200 || i == 204) {
                if (th == null) {
                    z = true;
                } else {
                    z = false;
                }
            } else if (i == 304) {
                i = 304;
                if (th == null) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (c1406r2R == null) {
                b().w().b("App does not exist in onConfigFetched. appId", C1410s1.z(str));
            } else {
                if (z || i == 404) {
                    List list = map != null ? (List) map.get("Last-Modified") : null;
                    String str3 = (list == null || list.isEmpty()) ? null : (String) list.get(0);
                    C0919h6.b();
                    if (U().B(null, C1366j1.F0)) {
                        List list2 = map != null ? (List) map.get("ETag") : null;
                        if (list2 == null || list2.isEmpty()) {
                            str2 = null;
                        } else {
                            str2 = (String) list2.get(0);
                        }
                    } else {
                        str2 = null;
                    }
                    if (i == 404 || i == 304) {
                        Q1 q1 = this.a;
                        R(q1);
                        if (q1.t(str) == null) {
                            Q1 q2 = this.a;
                            R(q2);
                            if (!q2.H(str, null, null, null)) {
                                c1374l = this.c;
                                R(c1374l);
                            }
                        }
                        c1406r2R.l(c().a());
                        C1374l c1374l4 = this.c;
                        R(c1374l4);
                        c1374l4.p(c1406r2R);
                        if (i == 404) {
                            b().x().b("Config not found. Using empty config. appId", str);
                        } else {
                            b().v().c("Successfully fetched config. Got network response. code, size", Integer.valueOf(i), numValueOf);
                        }
                        c1440y1 = this.b;
                        R(c1440y1);
                        if (c1440y1.m() || !O()) {
                            M();
                        } else {
                            C();
                        }
                    } else {
                        Q1 q3 = this.a;
                        R(q3);
                        if (q3.H(str, bArr, str3, str2)) {
                            c1406r2R.l(c().a());
                            C1374l c1374l5 = this.c;
                            R(c1374l5);
                            c1374l5.p(c1406r2R);
                            if (i == 404) {
                                b().x().b("Config not found. Using empty config. appId", str);
                            } else {
                                b().v().c("Successfully fetched config. Got network response. code, size", Integer.valueOf(i), numValueOf);
                            }
                            c1440y1 = this.b;
                            R(c1440y1);
                            if (c1440y1.m()) {
                                M();
                            } else {
                                M();
                            }
                        } else {
                            c1374l = this.c;
                            R(c1374l);
                        }
                    }
                    c1374l.f0();
                    this.s = false;
                    K();
                }
                c1406r2R.u(c().a());
                C1374l c1374l6 = this.c;
                R(c1374l6);
                c1374l6.p(c1406r2R);
                b().v().c("Fetching config failed. code, error", Integer.valueOf(i), th);
                Q1 q4 = this.a;
                R(q4);
                q4.z(str);
                this.i.h.b(c().a());
                if (i == 503 || i == 429) {
                    this.i.f.b(c().a());
                }
                M();
            }
            C1374l c1374l7 = this.c;
            R(c1374l7);
            c1374l7.o();
            c1374l = this.c;
            R(c1374l);
            c1374l.f0();
            this.s = false;
            K();
        } catch (Throwable th3) {
            C1374l c1374l8 = this.c;
            R(c1374l8);
            c1374l8.f0();
            throw th3;
        }
    }

    final void o(boolean z) {
        M();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x006c A[Catch: all -> 0x00a1, TRY_LEAVE, TryCatch #2 {all -> 0x00a1, blocks: (B:15:0x0062, B:16:0x0066, B:18:0x006c, B:19:0x0072, B:20:0x008d, B:23:0x0099, B:24:0x00a0, B:28:0x00a4, B:29:0x00b3, B:31:0x00b5, B:33:0x00b9, B:36:0x00c0, B:37:0x00c1), top: B:62:0x0062, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00ea A[Catch: all -> 0x0010, SQLiteException -> 0x00e8, TryCatch #0 {SQLiteException -> 0x00e8, blocks: (B:14:0x0029, B:38:0x00c9, B:40:0x00de, B:42:0x00e4, B:46:0x00f1, B:45:0x00ea, B:47:0x00f4, B:48:0x00fc), top: B:60:0x0029, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0128 A[Catch: all -> 0x0010, PHI: r8
  0x0128: PHI (r8v18 int) = (r8v2 int), (r8v0 int) binds: [B:13:0x0027, B:11:0x0024] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0010, blocks: (B:4:0x000d, B:7:0x0013, B:50:0x0128, B:55:0x015f, B:54:0x0150, B:14:0x0029, B:38:0x00c9, B:40:0x00de, B:42:0x00e4, B:46:0x00f1, B:45:0x00ea, B:47:0x00f4, B:48:0x00fc, B:49:0x00fd), top: B:61:0x000d, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x014c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0150 A[Catch: all -> 0x0010, TryCatch #1 {all -> 0x0010, blocks: (B:4:0x000d, B:7:0x0013, B:50:0x0128, B:55:0x015f, B:54:0x0150, B:14:0x0029, B:38:0x00c9, B:40:0x00de, B:42:0x00e4, B:46:0x00f1, B:45:0x00ea, B:47:0x00f4, B:48:0x00fc, B:49:0x00fd), top: B:61:0x000d, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0029 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x0099 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0098 A[SYNTHETIC] */
    @VisibleForTesting
    final void p(int i, Throwable th, byte[] bArr, String str) {
        C1440y1 c1440y1;
        C1374l c1374l;
        long jLongValue;
        a().h();
        g();
        if (bArr == null) {
            try {
                bArr = new byte[0];
            } catch (Throwable th2) {
                this.t = false;
                K();
                throw th2;
            }
        }
        List<Long> list = (List) C0819m.l(this.x);
        this.x = null;
        if (i == 200) {
            if (th == null) {
                try {
                    this.i.g.b(c().a());
                    this.i.h.b(0L);
                    M();
                    b().v().c("Successful upload. Got network response. code, size", Integer.valueOf(i), Integer.valueOf(bArr.length));
                    C1374l c1374l2 = this.c;
                    R(c1374l2);
                    c1374l2.e0();
                    try {
                        for (Long l : list) {
                            try {
                                c1374l = this.c;
                                R(c1374l);
                                jLongValue = l.longValue();
                                c1374l.h();
                                c1374l.i();
                                try {
                                    if (c1374l.P().delete("queue", "rowid=?", new String[]{String.valueOf(jLongValue)}) == 1) {
                                        throw new SQLiteException("Deleted fewer rows from queue than expected");
                                    }
                                } catch (SQLiteException e) {
                                    c1374l.a.b().r().b("Failed to delete a bundle in a queue table", e);
                                    throw e;
                                }
                            } catch (SQLiteException e2) {
                                List list2 = this.y;
                                if (list2 == null || !list2.contains(l)) {
                                    throw e2;
                                }
                            }
                        }
                        C1374l c1374l3 = this.c;
                        R(c1374l3);
                        c1374l3.o();
                        C1374l c1374l4 = this.c;
                        R(c1374l4);
                        c1374l4.f0();
                        this.y = null;
                        c1440y1 = this.b;
                        R(c1440y1);
                        if (c1440y1.m() || !O()) {
                            this.z = -1L;
                            M();
                        } else {
                            C();
                        }
                        this.o = 0L;
                    } catch (Throwable th3) {
                        C1374l c1374l5 = this.c;
                        R(c1374l5);
                        c1374l5.f0();
                        throw th3;
                    }
                } catch (SQLiteException e3) {
                    b().r().b("Database error while trying to delete uploaded bundles", e3);
                    this.o = c().c();
                    b().v().b("Disable upload, time", Long.valueOf(this.o));
                }
            } else {
                b().v().c("Network upload failed. Will retry later. code, error", Integer.valueOf(i), th);
                this.i.h.b(c().a());
                if (i != 503 || i == 429) {
                    this.i.f.b(c().a());
                }
                C1374l c1374l6 = this.c;
                R(c1374l6);
                c1374l6.g0(list);
                M();
            }
        } else if (i == 204) {
            i = 204;
            if (th == null) {
                this.i.g.b(c().a());
                this.i.h.b(0L);
                M();
                b().v().c("Successful upload. Got network response. code, size", Integer.valueOf(i), Integer.valueOf(bArr.length));
                C1374l c1374l7 = this.c;
                R(c1374l7);
                c1374l7.e0();
                while (r8.hasNext()) {
                    c1374l = this.c;
                    R(c1374l);
                    jLongValue = l.longValue();
                    c1374l.h();
                    c1374l.i();
                    if (c1374l.P().delete("queue", "rowid=?", new String[]{String.valueOf(jLongValue)}) == 1) {
                        throw new SQLiteException("Deleted fewer rows from queue than expected");
                    }
                }
                C1374l c1374l8 = this.c;
                R(c1374l8);
                c1374l8.o();
                C1374l c1374l9 = this.c;
                R(c1374l9);
                c1374l9.f0();
                this.y = null;
                c1440y1 = this.b;
                R(c1440y1);
                if (c1440y1.m()) {
                    this.z = -1L;
                    M();
                } else {
                    this.z = -1L;
                    M();
                }
                this.o = 0L;
            } else {
                b().v().c("Network upload failed. Will retry later. code, error", Integer.valueOf(i), th);
                this.i.h.b(c().a());
                if (i != 503) {
                    this.i.f.b(c().a());
                } else {
                    this.i.f.b(c().a());
                }
                C1374l c1374l10 = this.c;
                R(c1374l10);
                c1374l10.g0(list);
                M();
            }
        } else {
            b().v().c("Network upload failed. Will retry later. code, error", Integer.valueOf(i), th);
            this.i.h.b(c().a());
            if (i != 503) {
                this.i.f.b(c().a());
            } else {
                this.i.f.b(c().a());
            }
            C1374l c1374l11 = this.c;
            R(c1374l11);
            c1374l11.g0(list);
            M();
        }
        this.t = false;
        K();
    }

    /* JADX WARN: Code duplicated, block: B:151:0x0484  */
    /* JADX WARN: Code duplicated, block: B:71:0x0210  */
    /* JADX WARN: Code duplicated, block: B:74:0x0214 A[Catch: all -> 0x00c2, TryCatch #2 {all -> 0x00c2, blocks: (B:23:0x00a5, B:25:0x00b4, B:45:0x010b, B:47:0x011e, B:49:0x0136, B:50:0x015d, B:52:0x01ac, B:55:0x01c2, B:58:0x01da, B:60:0x01e5, B:65:0x01f8, B:68:0x0206, B:72:0x0211, B:74:0x0214, B:75:0x0233, B:77:0x0238, B:80:0x0257, B:84:0x026a, B:86:0x0294, B:89:0x029e, B:91:0x02ad, B:121:0x039c, B:123:0x03c8, B:124:0x03cb, B:126:0x03f4, B:166:0x04c8, B:167:0x04cb, B:175:0x0540, B:128:0x0409, B:133:0x042e, B:135:0x0436, B:137:0x043c, B:141:0x044f, B:145:0x0464, B:149:0x0470, B:152:0x0485, B:157:0x04a9, B:159:0x04b1, B:161:0x04b9, B:163:0x04bf, B:155:0x0496, B:143:0x045b, B:131:0x041a, B:92:0x02c0, B:94:0x02ed, B:95:0x02fe, B:97:0x0305, B:99:0x030b, B:101:0x0315, B:103:0x031b, B:105:0x0321, B:107:0x0327, B:108:0x032c, B:114:0x0354, B:117:0x0359, B:118:0x036d, B:119:0x037d, B:120:0x038d, B:168:0x04dd, B:170:0x050d, B:171:0x0510, B:172:0x0524, B:174:0x0528, B:78:0x0247, B:31:0x00c5, B:33:0x00c9, B:37:0x00da, B:39:0x00eb, B:41:0x00f5, B:44:0x00fd), top: B:185:0x00a5, inners: #0, #1, #3, #4 }] */
    final void q(y4 y4Var) {
        long j;
        long j2;
        r rVarV;
        boolean z;
        long j3;
        PackageInfo packageInfoE;
        ApplicationInfo applicationInfoC;
        long j4;
        long j9;
        boolean z2;
        long j10;
        boolean z3;
        String strG0;
        boolean z8;
        a().h();
        g();
        C0819m.l(y4Var);
        C0819m.f(y4Var.a);
        if (Q(y4Var)) {
            C1374l c1374l = this.c;
            R(c1374l);
            C1406r2 c1406r2R = c1374l.R(y4Var.a);
            if (c1406r2R != null && TextUtils.isEmpty(c1406r2R.i0()) && !TextUtils.isEmpty(y4Var.b)) {
                c1406r2R.l(0L);
                C1374l c1374l2 = this.c;
                R(c1374l2);
                c1374l2.p(c1406r2R);
                Q1 q1 = this.a;
                R(q1);
                q1.A(y4Var.a);
            }
            if (!y4Var.h) {
                S(y4Var);
                return;
            }
            long jA = y4Var.m;
            if (jA == 0) {
                jA = c().a();
            }
            long j11 = jA;
            this.l.A().r();
            int i = y4Var.n;
            if (i != 0 && i != 1) {
                b().w().c("Incorrect app type, assuming installed app. appId, appType", C1410s1.z(y4Var.a), Integer.valueOf(i));
                i = 0;
            }
            C1374l c1374l3 = this.c;
            R(c1374l3);
            c1374l3.e0();
            try {
                C1374l c1374l4 = this.c;
                R(c1374l4);
                r4 r4VarX = c1374l4.X(y4Var.a, "_npa");
                if (r4VarX != null && !"auto".equals(r4VarX.b)) {
                    j = 1;
                } else if (y4Var.r != null) {
                    j = 1;
                    p4 p4Var = new p4("_npa", j11, Long.valueOf(true != y4Var.r.booleanValue() ? 0L : 1L), "auto");
                    if (r4VarX == null || !r4VarX.e.equals(p4Var.d)) {
                        B(p4Var, y4Var);
                    }
                } else {
                    j = 1;
                    if (r4VarX != null) {
                        u(new p4("_npa", j11, null, "auto"), y4Var);
                    }
                }
                C1374l c1374l5 = this.c;
                R(c1374l5);
                C1406r2 c1406r2R2 = c1374l5.R((String) C0819m.l(y4Var.a));
                if (c1406r2R2 != null) {
                    j2 = j;
                    if (h0().b0(y4Var.b, c1406r2R2.i0(), y4Var.q, c1406r2R2.b0())) {
                        b().w().b("New GMP App Id passed in. Removing cached database data. appId", C1410s1.z(c1406r2R2.d0()));
                        C1374l c1374l6 = this.c;
                        R(c1374l6);
                        String strD0 = c1406r2R2.d0();
                        c1374l6.i();
                        c1374l6.h();
                        C0819m.f(strD0);
                        try {
                            SQLiteDatabase sQLiteDatabaseP = c1374l6.P();
                            String[] strArr = {strD0};
                            int iDelete = sQLiteDatabaseP.delete("events", "app_id=?", strArr) + sQLiteDatabaseP.delete("user_attributes", "app_id=?", strArr) + sQLiteDatabaseP.delete("conditional_properties", "app_id=?", strArr) + sQLiteDatabaseP.delete("apps", "app_id=?", strArr) + sQLiteDatabaseP.delete("raw_events", "app_id=?", strArr) + sQLiteDatabaseP.delete("raw_events_metadata", "app_id=?", strArr) + sQLiteDatabaseP.delete("event_filters", "app_id=?", strArr) + sQLiteDatabaseP.delete("property_filters", "app_id=?", strArr) + sQLiteDatabaseP.delete("audience_filter_values", "app_id=?", strArr) + sQLiteDatabaseP.delete("consent_settings", "app_id=?", strArr);
                            if (iDelete > 0) {
                                c1374l6.a.b().v().c("Deleted application data. app, records", strD0, Integer.valueOf(iDelete));
                            }
                        } catch (SQLiteException e) {
                            c1374l6.a.b().r().c("Error deleting application data. appId, error", C1410s1.z(strD0), e);
                        }
                        c1406r2R2 = null;
                    }
                } else {
                    j2 = j;
                }
                if (c1406r2R2 != null) {
                    if (c1406r2R2.L() != -2147483648L) {
                        j10 = -2147483648L;
                        z3 = c1406r2R2.L() != y4Var.j;
                        strG0 = c1406r2R2.g0();
                        if (c1406r2R2.L() == j10 || strG0 == null || strG0.equals(y4Var.c)) {
                            z8 = false;
                        } else {
                            z8 = true;
                        }
                        if (z3 | z8) {
                            Bundle bundle = new Bundle();
                            bundle.putString("_pv", strG0);
                            C1423v c1423v = new C1423v("_au", new C1413t(bundle), "auto", j11);
                            j11 = j11;
                            j(c1423v, y4Var);
                        }
                    } else {
                        j10 = -2147483648L;
                    }
                    strG0 = c1406r2R2.g0();
                    if (c1406r2R2.L() == j10) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    if (z3 | z8) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("_pv", strG0);
                        C1423v c1423v2 = new C1423v("_au", new C1413t(bundle2), "auto", j11);
                        j11 = j11;
                        j(c1423v2, y4Var);
                    }
                }
                S(y4Var);
                if (i == 0) {
                    C1374l c1374l7 = this.c;
                    R(c1374l7);
                    rVarV = c1374l7.V(y4Var.a, "_f");
                    z = false;
                } else {
                    C1374l c1374l8 = this.c;
                    R(c1374l8);
                    rVarV = c1374l8.V(y4Var.a, "_v");
                    z = true;
                }
                if (rVarV == null) {
                    long j12 = ((j11 / 3600000) + j2) * 3600000;
                    if (z) {
                        B(new p4("_fvt", j11, Long.valueOf(j12), "auto"), y4Var);
                        a().h();
                        g();
                        Bundle bundle3 = new Bundle();
                        bundle3.putLong("_c", 1L);
                        bundle3.putLong("_r", 1L);
                        bundle3.putLong("_et", 1L);
                        if (y4Var.p) {
                            bundle3.putLong("_dac", 1L);
                        }
                        l(new C1423v("_v", new C1413t(bundle3), "auto", j11), y4Var);
                    } else {
                        B(new p4("_fot", j11, Long.valueOf(j12), "auto"), y4Var);
                        a().h();
                        J1 j1 = (J1) C0819m.l(this.k);
                        String str = y4Var.a;
                        if (str == null || str.isEmpty()) {
                            j3 = j11;
                            j1.a.b().y().a("Install Referrer Reporter was called with invalid app package name");
                        } else {
                            j1.a.a().h();
                            if (j1.a()) {
                                I1 i1 = new I1(j1, str);
                                j1.a.a().h();
                                Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
                                j3 = j11;
                                intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
                                PackageManager packageManager = j1.a.f().getPackageManager();
                                if (packageManager == null) {
                                    j1.a.b().y().a("Failed to obtain Package Manager to verify binding conditions for Install Referrer");
                                } else {
                                    List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
                                    if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                                        j1.a.b().u().a("Play Service for fetching Install Referrer is unavailable on device");
                                    } else {
                                        ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                                        if (serviceInfo != null) {
                                            String str2 = serviceInfo.packageName;
                                            if (serviceInfo.name != null && "com.android.vending".equals(str2) && j1.a()) {
                                                try {
                                                    j1.a.b().v().b("Install Referrer Service is", true != A4.a.b().a(j1.a.f(), new Intent(intent), i1, 1) ? "not available" : "available");
                                                } catch (RuntimeException e2) {
                                                    j1.a.b().r().b("Exception occurred while binding to Install Referrer Service", e2.getMessage());
                                                }
                                            } else {
                                                j1.a.b().w().a("Play Store version 8.3.73 or higher required for Install Referrer");
                                            }
                                        }
                                    }
                                }
                            } else {
                                j1.a.b().u().a("Install Referrer Reporter is not available");
                                j3 = j11;
                            }
                        }
                        a().h();
                        g();
                        Bundle bundle4 = new Bundle();
                        long j13 = j2;
                        bundle4.putLong("_c", j13);
                        bundle4.putLong("_r", j13);
                        bundle4.putLong("_uwa", 0L);
                        bundle4.putLong("_pfo", 0L);
                        bundle4.putLong("_sys", 0L);
                        bundle4.putLong("_sysu", 0L);
                        bundle4.putLong("_et", j13);
                        if (y4Var.p) {
                            bundle4.putLong("_dac", j13);
                        }
                        String str3 = (String) C0819m.l(y4Var.a);
                        C1374l c1374l9 = this.c;
                        R(c1374l9);
                        C0819m.f(str3);
                        c1374l9.h();
                        c1374l9.i();
                        long jL = c1374l9.L(str3, "first_open_count");
                        if (this.l.f().getPackageManager() == null) {
                            b().r().b("PackageManager is null, first open report might be inaccurate. appId", C1410s1.z(str3));
                        } else {
                            try {
                                packageInfoE = D4.c.a(this.l.f()).e(str3, 0);
                            } catch (PackageManager.NameNotFoundException e3) {
                                b().r().c("Package info is null, first open report might be inaccurate. appId", C1410s1.z(str3), e3);
                                packageInfoE = null;
                            }
                            if (packageInfoE != null) {
                                long j14 = packageInfoE.firstInstallTime;
                                if (j14 != 0) {
                                    if (j14 != packageInfoE.lastUpdateTime) {
                                        applicationInfoC = null;
                                        if (!U().B(null, C1366j1.d0)) {
                                            bundle4.putLong("_uwa", 1L);
                                        } else if (jL == 0) {
                                            bundle4.putLong("_uwa", 1L);
                                            z2 = false;
                                            j9 = 0;
                                        }
                                        j9 = jL;
                                        z2 = false;
                                    } else {
                                        applicationInfoC = null;
                                        j9 = jL;
                                        z2 = true;
                                    }
                                    long j15 = j3;
                                    j3 = j15;
                                    B(new p4("_fi", j15, Long.valueOf(true != z2 ? 0L : 1L), "auto"), y4Var);
                                    jL = j9;
                                } else {
                                    applicationInfoC = null;
                                }
                            } else {
                                applicationInfoC = null;
                            }
                            try {
                                applicationInfoC = D4.c.a(this.l.f()).c(str3, 0);
                            } catch (PackageManager.NameNotFoundException e4) {
                                b().r().c("Application info is null, first open report might be inaccurate. appId", C1410s1.z(str3), e4);
                            }
                            if (applicationInfoC != null) {
                                if ((applicationInfoC.flags & 1) != 0) {
                                    j4 = 1;
                                    bundle4.putLong("_sys", 1L);
                                } else {
                                    j4 = 1;
                                }
                                if ((applicationInfoC.flags & 128) != 0) {
                                    bundle4.putLong("_sysu", j4);
                                }
                            }
                        }
                        if (jL >= 0) {
                            bundle4.putLong("_pfo", jL);
                        }
                        l(new C1423v("_f", new C1413t(bundle4), "auto", j3), y4Var);
                    }
                } else if (y4Var.i) {
                    l(new C1423v("_cd", new C1413t(new Bundle()), "auto", j11), y4Var);
                }
                C1374l c1374l10 = this.c;
                R(c1374l10);
                c1374l10.o();
                C1374l c1374l11 = this.c;
                R(c1374l11);
                c1374l11.f0();
            } catch (Throwable th) {
                C1374l c1374l12 = this.c;
                R(c1374l12);
                c1374l12.f0();
                throw th;
            }
        }
    }

    final void r() {
        this.q++;
    }

    final void s(C1331d c1331d) {
        y4 y4VarI = I((String) C0819m.l(c1331d.a));
        if (y4VarI != null) {
            t(c1331d, y4VarI);
        }
    }

    final void t(C1331d c1331d, y4 y4Var) {
        C0819m.l(c1331d);
        C0819m.f(c1331d.a);
        C0819m.l(c1331d.c);
        C0819m.f(c1331d.c.b);
        a().h();
        g();
        if (Q(y4Var)) {
            if (!y4Var.h) {
                S(y4Var);
                return;
            }
            C1374l c1374l = this.c;
            R(c1374l);
            c1374l.e0();
            try {
                S(y4Var);
                String str = (String) C0819m.l(c1331d.a);
                C1374l c1374l2 = this.c;
                R(c1374l2);
                C1331d c1331dS = c1374l2.S(str, c1331d.c.b);
                if (c1331dS != null) {
                    b().q().c("Removing conditional user property", c1331d.a, this.l.D().f(c1331d.c.b));
                    C1374l c1374l3 = this.c;
                    R(c1374l3);
                    c1374l3.J(str, c1331d.c.b);
                    if (c1331dS.e) {
                        C1374l c1374l4 = this.c;
                        R(c1374l4);
                        c1374l4.m(str, c1331d.c.b);
                    }
                    C1423v c1423v = c1331d.k;
                    if (c1423v != null) {
                        C1413t c1413t = c1423v.b;
                        D((C1423v) C0819m.l(h0().w0(str, ((C1423v) C0819m.l(c1331d.k)).a, c1413t != null ? c1413t.Y() : null, c1331dS.b, c1331d.k.d, true, true)), y4Var);
                    }
                } else {
                    b().w().c("Conditional user property doesn't exist", C1410s1.z(c1331d.a), this.l.D().f(c1331d.c.b));
                }
                C1374l c1374l5 = this.c;
                R(c1374l5);
                c1374l5.o();
            } finally {
                C1374l c1374l6 = this.c;
                R(c1374l6);
                c1374l6.f0();
            }
        }
    }

    final void u(p4 p4Var, y4 y4Var) {
        a().h();
        g();
        if (Q(y4Var)) {
            if (!y4Var.h) {
                S(y4Var);
                return;
            }
            if ("_npa".equals(p4Var.b) && y4Var.r != null) {
                b().q().a("Falling back to manifest metadata value for ad personalization");
                B(new p4("_npa", c().a(), Long.valueOf(true != y4Var.r.booleanValue() ? 0L : 1L), "auto"), y4Var);
                return;
            }
            b().q().b("Removing user property", this.l.D().f(p4Var.b));
            C1374l c1374l = this.c;
            R(c1374l);
            c1374l.e0();
            try {
                S(y4Var);
                if ("_id".equals(p4Var.b)) {
                    C1374l c1374l2 = this.c;
                    R(c1374l2);
                    c1374l2.m((String) C0819m.l(y4Var.a), "_lair");
                }
                C1374l c1374l3 = this.c;
                R(c1374l3);
                c1374l3.m((String) C0819m.l(y4Var.a), p4Var.b);
                C1374l c1374l4 = this.c;
                R(c1374l4);
                c1374l4.o();
                b().q().b("User property removed", this.l.D().f(p4Var.b));
            } finally {
                C1374l c1374l5 = this.c;
                R(c1374l5);
                c1374l5.f0();
            }
        }
    }

    @VisibleForTesting
    final void v(y4 y4Var) {
        if (this.x != null) {
            ArrayList arrayList = new ArrayList();
            this.y = arrayList;
            arrayList.addAll(this.x);
        }
        C1374l c1374l = this.c;
        R(c1374l);
        String str = (String) C0819m.l(y4Var.a);
        C0819m.f(str);
        c1374l.h();
        c1374l.i();
        try {
            SQLiteDatabase sQLiteDatabaseP = c1374l.P();
            String[] strArr = {str};
            int iDelete = sQLiteDatabaseP.delete("apps", "app_id=?", strArr) + sQLiteDatabaseP.delete("events", "app_id=?", strArr) + sQLiteDatabaseP.delete("user_attributes", "app_id=?", strArr) + sQLiteDatabaseP.delete("conditional_properties", "app_id=?", strArr) + sQLiteDatabaseP.delete("raw_events", "app_id=?", strArr) + sQLiteDatabaseP.delete("raw_events_metadata", "app_id=?", strArr) + sQLiteDatabaseP.delete("queue", "app_id=?", strArr) + sQLiteDatabaseP.delete("audience_filter_values", "app_id=?", strArr) + sQLiteDatabaseP.delete("main_event_params", "app_id=?", strArr) + sQLiteDatabaseP.delete("default_event_params", "app_id=?", strArr);
            if (iDelete > 0) {
                c1374l.a.b().v().c("Reset analytics data. app, records", str, Integer.valueOf(iDelete));
            }
        } catch (SQLiteException e) {
            c1374l.a.b().r().c("Error resetting analytics data. appId, error", C1410s1.z(str), e);
        }
        if (y4Var.h) {
            q(y4Var);
        }
    }

    public final void w(String str, Z2 z2) {
        a().h();
        String str2 = this.D;
        if (str2 == null || str2.equals(str) || z2 != null) {
            this.D = str;
            this.C = z2;
        }
    }

    protected final void x() {
        a().h();
        C1374l c1374l = this.c;
        R(c1374l);
        c1374l.h0();
        if (this.i.g.a() == 0) {
            this.i.g.b(c().a());
        }
        M();
    }

    final void y(C1331d c1331d) {
        y4 y4VarI = I((String) C0819m.l(c1331d.a));
        if (y4VarI != null) {
            z(c1331d, y4VarI);
        }
    }

    final void z(C1331d c1331d, y4 y4Var) {
        C0819m.l(c1331d);
        C0819m.f(c1331d.a);
        C0819m.l(c1331d.b);
        C0819m.l(c1331d.c);
        C0819m.f(c1331d.c.b);
        a().h();
        g();
        if (Q(y4Var)) {
            if (!y4Var.h) {
                S(y4Var);
                return;
            }
            C1331d c1331d2 = new C1331d(c1331d);
            boolean z = false;
            c1331d2.e = false;
            C1374l c1374l = this.c;
            R(c1374l);
            c1374l.e0();
            try {
                C1374l c1374l2 = this.c;
                R(c1374l2);
                C1331d c1331dS = c1374l2.S((String) C0819m.l(c1331d2.a), c1331d2.c.b);
                if (c1331dS != null && !c1331dS.b.equals(c1331d2.b)) {
                    b().w().d("Updating a conditional user property with different origin. name, origin, origin (from DB)", this.l.D().f(c1331d2.c.b), c1331d2.b, c1331dS.b);
                }
                if (c1331dS != null && c1331dS.e) {
                    c1331d2.b = c1331dS.b;
                    c1331d2.d = c1331dS.d;
                    c1331d2.h = c1331dS.h;
                    c1331d2.f = c1331dS.f;
                    c1331d2.i = c1331dS.i;
                    c1331d2.e = true;
                    p4 p4Var = c1331d2.c;
                    c1331d2.c = new p4(p4Var.b, c1331dS.c.c, p4Var.zza(), c1331dS.c.f);
                } else if (TextUtils.isEmpty(c1331d2.f)) {
                    p4 p4Var2 = c1331d2.c;
                    c1331d2.c = new p4(p4Var2.b, c1331d2.d, p4Var2.zza(), c1331d2.c.f);
                    c1331d2.e = true;
                    z = true;
                }
                if (c1331d2.e) {
                    p4 p4Var3 = c1331d2.c;
                    r4 r4Var = new r4((String) C0819m.l(c1331d2.a), c1331d2.b, p4Var3.b, p4Var3.c, C0819m.l(p4Var3.zza()));
                    C1374l c1374l3 = this.c;
                    R(c1374l3);
                    if (c1374l3.x(r4Var)) {
                        b().q().d("User property updated immediately", c1331d2.a, this.l.D().f(r4Var.c), r4Var.e);
                    } else {
                        b().r().d("(2)Too many active user properties, ignoring", C1410s1.z(c1331d2.a), this.l.D().f(r4Var.c), r4Var.e);
                    }
                    if (z && c1331d2.i != null) {
                        D(new C1423v(c1331d2.i, c1331d2.d), y4Var);
                    }
                }
                C1374l c1374l4 = this.c;
                R(c1374l4);
                if (c1374l4.w(c1331d2)) {
                    b().q().d("Conditional property added", c1331d2.a, this.l.D().f(c1331d2.c.b), c1331d2.c.zza());
                } else {
                    b().r().d("Too many conditional properties, ignoring", C1410s1.z(c1331d2.a), this.l.D().f(c1331d2.c.b), c1331d2.c.zza());
                }
                C1374l c1374l5 = this.c;
                R(c1374l5);
                c1374l5.o();
            } finally {
                C1374l c1374l6 = this.c;
                R(c1374l6);
                c1374l6.f0();
            }
        }
    }
}
