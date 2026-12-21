package com.google.android.gms.measurement.internal;

import S4.C1796b;
import S4.EnumC1795a;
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
import com.disney.id.android.Guest;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.B5;
import com.google.android.gms.internal.measurement.C2695g1;
import com.google.android.gms.internal.measurement.C2708h6;
import com.google.android.gms.internal.measurement.C2732k6;
import com.google.android.gms.internal.measurement.C2791t1;
import com.google.android.gms.internal.measurement.C2798u1;
import com.google.android.gms.internal.measurement.C2819x1;
import com.google.android.gms.internal.measurement.C2826y1;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class m4 implements InterfaceC3191q2 {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static volatile m4 f30141F;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final Map f30142A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final Map f30143B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private Z2 f30144C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private String f30145D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Q1 f30147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C3229y1 f30148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private C3163l f30149c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private A1 f30150d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Z3 f30151e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private C3108b f30152f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final o4 f30153g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Y2 f30154h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private J3 f30155i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final C3119c4 f30156j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private J1 f30157k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final W1 f30158l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f30160n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @VisibleForTesting
    long f30161o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List f30162p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f30163q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f30164r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f30165s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f30166t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f30167u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private FileLock f30168v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private FileChannel f30169w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private List f30170x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private List f30171y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f30172z;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f30159m = false;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final s4 f30146E = new j4(this);

    m4(n4 n4Var, W1 w10) {
        C2608m.l(n4Var);
        this.f30158l = W1.H(n4Var.f30187a, null, null);
        this.f30172z = -1L;
        this.f30156j = new C3119c4(this);
        o4 o4Var = new o4(this);
        o4Var.j();
        this.f30153g = o4Var;
        C3229y1 c3229y1 = new C3229y1(this);
        c3229y1.j();
        this.f30148b = c3229y1;
        Q1 q10 = new Q1(this);
        q10.j();
        this.f30147a = q10;
        this.f30142A = new HashMap();
        this.f30143B = new HashMap();
        a().z(new RunnableC3125d4(this, n4Var));
    }

    @VisibleForTesting
    static final void G(C2791t1 c2791t1, int i10, String str) {
        List listO = c2791t1.O();
        for (int i11 = 0; i11 < listO.size(); i11++) {
            if ("_err".equals(((C2826y1) listO.get(i11)).C())) {
                return;
            }
        }
        C2819x1 c2819x1A = C2826y1.A();
        c2819x1A.F("_err");
        c2819x1A.E(i10);
        C2826y1 c2826y1 = (C2826y1) c2819x1A.s();
        C2819x1 c2819x1A2 = C2826y1.A();
        c2819x1A2.F("_ev");
        c2819x1A2.G(str);
        C2826y1 c2826y2 = (C2826y1) c2819x1A2.s();
        c2791t1.A(c2826y1);
        c2791t1.A(c2826y2);
    }

    @VisibleForTesting
    static final void H(C2791t1 c2791t1, String str) {
        List listO = c2791t1.O();
        for (int i10 = 0; i10 < listO.size(); i10++) {
            if (str.equals(((C2826y1) listO.get(i10)).C())) {
                c2791t1.C(i10);
                return;
            }
        }
    }

    private final y4 I(String str) {
        C3163l c3163l = this.f30149c;
        R(c3163l);
        C3195r2 c3195r2R = c3163l.R(str);
        if (c3195r2R == null || TextUtils.isEmpty(c3195r2R.g0())) {
            b().q().b("No app data available; dropping", str);
            return null;
        }
        Boolean boolJ = J(c3195r2R);
        if (boolJ != null && !boolJ.booleanValue()) {
            b().r().b("App version does not match; dropping. appId", C3199s1.z(str));
            return null;
        }
        String strI0 = c3195r2R.i0();
        String strG0 = c3195r2R.g0();
        long jL = c3195r2R.L();
        String strF0 = c3195r2R.f0();
        long jW = c3195r2R.W();
        long jT = c3195r2R.T();
        boolean zJ = c3195r2R.J();
        String strH0 = c3195r2R.h0();
        c3195r2R.A();
        return new y4(str, strI0, strG0, jL, strF0, jW, jT, (String) null, zJ, false, strH0, 0L, 0L, 0, c3195r2R.I(), false, c3195r2R.b0(), c3195r2R.a0(), c3195r2R.U(), c3195r2R.c(), (String) null, V(str).h(), "", (String) null);
    }

    private final Boolean J(C3195r2 c3195r2) {
        try {
            if (c3195r2.L() != -2147483648L) {
                if (c3195r2.L() == C4.c.a(this.f30158l.f()).e(c3195r2.d0(), 0).versionCode) {
                    return Boolean.TRUE;
                }
            } else {
                String str = C4.c.a(this.f30158l.f()).e(c3195r2.d0(), 0).versionName;
                String strG0 = c3195r2.g0();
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
        if (this.f30165s || this.f30166t || this.f30167u) {
            b().v().d("Not stopping services. fetch, network, upload", Boolean.valueOf(this.f30165s), Boolean.valueOf(this.f30166t), Boolean.valueOf(this.f30167u));
            return;
        }
        b().v().a("Stopping uploading service(s)");
        List list = this.f30162p;
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        ((List) C2608m.l(this.f30162p)).clear();
    }

    @VisibleForTesting
    private final void L(com.google.android.gms.internal.measurement.E1 e10, long j10, boolean z10) {
        String str = true != z10 ? "_lte" : "_se";
        C3163l c3163l = this.f30149c;
        R(c3163l);
        r4 r4VarX = c3163l.X(e10.s0(), str);
        r4 r4Var = (r4VarX == null || r4VarX.f30283e == null) ? new r4(e10.s0(), "auto", str, c().a(), Long.valueOf(j10)) : new r4(e10.s0(), "auto", str, c().a(), Long.valueOf(((Long) r4VarX.f30283e).longValue() + j10));
        com.google.android.gms.internal.measurement.N1 n1Z = com.google.android.gms.internal.measurement.O1.z();
        n1Z.A(str);
        n1Z.B(c().a());
        n1Z.z(((Long) r4Var.f30283e).longValue());
        com.google.android.gms.internal.measurement.O1 o10 = (com.google.android.gms.internal.measurement.O1) n1Z.s();
        int iW = o4.w(e10, str);
        if (iW >= 0) {
            e10.p0(iW, o10);
        } else {
            e10.I0(o10);
        }
        if (j10 > 0) {
            C3163l c3163l2 = this.f30149c;
            R(c3163l2);
            c3163l2.x(r4Var);
            b().v().c("Updated engagement user property. scope, value", true != z10 ? "lifetime" : "session-scoped", r4Var.f30283e);
        }
    }

    private final void M() {
        long jMax;
        long jMax2;
        a().h();
        g();
        if (this.f30161o > 0) {
            long jAbs = 3600000 - Math.abs(c().c() - this.f30161o);
            if (jAbs > 0) {
                b().v().b("Upload has been suspended. Will update scheduling later in approximately ms", Long.valueOf(jAbs));
                Z().c();
                Z3 z10 = this.f30151e;
                R(z10);
                z10.m();
                return;
            }
            this.f30161o = 0L;
        }
        if (!this.f30158l.r() || !O()) {
            b().v().a("Nothing to upload or uploading impossible");
            Z().c();
            Z3 z11 = this.f30151e;
            R(z11);
            z11.m();
            return;
        }
        long jA = c().a();
        U();
        long jMax3 = Math.max(0L, ((Long) C3155j1.f29993B.a(null)).longValue());
        C3163l c3163l = this.f30149c;
        R(c3163l);
        boolean z12 = true;
        if (!c3163l.t()) {
            C3163l c3163l2 = this.f30149c;
            R(c3163l2);
            if (!c3163l2.s()) {
                z12 = false;
            }
        }
        if (z12) {
            String strU = U().u();
            if (TextUtils.isEmpty(strU) || ".none.".equals(strU)) {
                U();
                jMax = Math.max(0L, ((Long) C3155j1.f30069v.a(null)).longValue());
            } else {
                U();
                jMax = Math.max(0L, ((Long) C3155j1.f30071w.a(null)).longValue());
            }
        } else {
            U();
            jMax = Math.max(0L, ((Long) C3155j1.f30067u.a(null)).longValue());
        }
        long jA2 = this.f30155i.f29639g.a();
        long jA3 = this.f30155i.f29640h.a();
        C3163l c3163l3 = this.f30149c;
        R(c3163l3);
        long j10 = 0;
        long jM = c3163l3.M();
        C3163l c3163l4 = this.f30149c;
        R(c3163l4);
        boolean z13 = z12;
        long jMax4 = Math.max(jM, c3163l4.N());
        if (jMax4 == 0) {
            jMax2 = 0;
        } else {
            long jAbs2 = jA - Math.abs(jMax4 - jA);
            long jAbs3 = Math.abs(jA2 - jA);
            long jAbs4 = jA - Math.abs(jA3 - jA);
            long jMax5 = Math.max(jA - jAbs3, jAbs4);
            long jMin = jMax3 + jAbs2;
            if (z13 && jMax5 > 0) {
                jMin = Math.min(jAbs2, jMax5) + jMax;
            }
            o4 o4Var = this.f30153g;
            R(o4Var);
            jMax2 = !o4Var.M(jMax5, jMax) ? jMax5 + jMax : jMin;
            if (jAbs4 != 0 && jAbs4 >= jAbs2) {
                int i10 = 0;
                while (true) {
                    U();
                    if (i10 >= Math.min(20, Math.max(0, ((Integer) C3155j1.f29997D.a(null)).intValue()))) {
                        jMax2 = 0;
                        break;
                    }
                    U();
                    jMax2 += Math.max(j10, ((Long) C3155j1.f29995C.a(null)).longValue()) * (1 << i10);
                    if (jMax2 > jAbs4) {
                        break;
                    }
                    i10++;
                    j10 = 0;
                }
            }
            j10 = 0;
        }
        if (jMax2 == j10) {
            b().v().a("Next upload time is 0");
            Z().c();
            Z3 z14 = this.f30151e;
            R(z14);
            z14.m();
            return;
        }
        C3229y1 c3229y1 = this.f30148b;
        R(c3229y1);
        if (!c3229y1.m()) {
            b().v().a("No network");
            Z().b();
            Z3 z15 = this.f30151e;
            R(z15);
            z15.m();
            return;
        }
        long jA4 = this.f30155i.f29638f.a();
        U();
        long jMax6 = Math.max(0L, ((Long) C3155j1.f30063s.a(null)).longValue());
        o4 o4Var2 = this.f30153g;
        R(o4Var2);
        if (!o4Var2.M(jA4, jMax6)) {
            jMax2 = Math.max(jMax2, jA4 + jMax6);
        }
        Z().c();
        long jA5 = jMax2 - c().a();
        if (jA5 <= 0) {
            U();
            jA5 = Math.max(0L, ((Long) C3155j1.f30073x.a(null)).longValue());
            this.f30155i.f29639g.b(c().a());
        }
        b().v().b("Upload scheduled in approximately ms", Long.valueOf(jA5));
        Z3 z16 = this.f30151e;
        R(z16);
        z16.n(jA5);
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
    private final boolean N(String str, long j10) {
        int i10;
        long j11;
        long j12;
        long j13;
        long j14;
        int iR;
        C2826y1 c2826y1N;
        Long lValueOf;
        String str2;
        boolean z10;
        int i11;
        int i12;
        boolean z11;
        int i13;
        int i14;
        int i15;
        k4 k4Var;
        int i16;
        int i17;
        int i18;
        C2791t1 c2791t1;
        ArrayList arrayList;
        int i19;
        int i20;
        int i21;
        String strD;
        int iCharCount;
        int iCodePointAt;
        byte b10;
        String str3 = "_ai";
        C3163l c3163l = this.f30149c;
        R(c3163l);
        c3163l.e0();
        try {
            k4 k4Var2 = new k4(this, null);
            C3163l c3163l2 = this.f30149c;
            R(c3163l2);
            c3163l2.G(null, j10, this.f30172z, k4Var2);
            List list = k4Var2.f30111c;
            if (list != null && !list.isEmpty()) {
                com.google.android.gms.internal.measurement.E1 e10 = (com.google.android.gms.internal.measurement.E1) k4Var2.f30109a.t();
                e10.N0();
                C2791t1 c2791t2 = null;
                C2791t1 c2791t3 = null;
                int i22 = 0;
                int i23 = 0;
                int i24 = -1;
                int i25 = -1;
                int i26 = 0;
                while (true) {
                    i10 = i23;
                    C2791t1 c2791t4 = c2791t2;
                    if (i22 >= k4Var2.f30111c.size()) {
                        break;
                    }
                    C2791t1 c2791t5 = (C2791t1) ((C2798u1) k4Var2.f30111c.get(i22)).t();
                    Q1 q10 = this.f30147a;
                    R(q10);
                    C2791t1 c2791t6 = c2791t3;
                    if (q10.F(k4Var2.f30109a.P1(), c2791t5.N())) {
                        b().w().c("Dropping blocked raw event. appId", C3199s1.z(k4Var2.f30109a.P1()), this.f30158l.D().d(c2791t5.N()));
                        Q1 q11 = this.f30147a;
                        R(q11);
                        if (!q11.D(k4Var2.f30109a.P1())) {
                            Q1 q12 = this.f30147a;
                            R(q12);
                            if (!q12.G(k4Var2.f30109a.P1()) && !"_err".equals(c2791t5.N())) {
                                h0().B(this.f30146E, k4Var2.f30109a.P1(), 11, "_ev", c2791t5.N(), 0);
                            }
                        }
                        str2 = str3;
                        i18 = i22;
                        i23 = i10;
                        c2791t3 = c2791t6;
                    } else {
                        if (c2791t5.N().equals(S4.o.a(str3))) {
                            c2791t5.E(str3);
                            b().v().a("Renaming ad_impression to _ai");
                            if (Log.isLoggable(b().C(), 5)) {
                                int i27 = 0;
                                while (i27 < c2791t5.v()) {
                                    String str4 = str3;
                                    if ("ad_platform".equals(c2791t5.M(i27).C()) && !c2791t5.M(i27).D().isEmpty() && "admob".equalsIgnoreCase(c2791t5.M(i27).D())) {
                                        b().x().a("AdMob ad impression logged from app. Potentially duplicative.");
                                    }
                                    i27++;
                                    str3 = str4;
                                }
                            }
                        }
                        str2 = str3;
                        Q1 q13 = this.f30147a;
                        R(q13);
                        boolean zE = q13.E(k4Var2.f30109a.P1(), c2791t5.N());
                        if (zE) {
                            z10 = zE;
                            i11 = i22;
                            i12 = i26;
                        } else {
                            R(this.f30153g);
                            String strN = c2791t5.N();
                            C2608m.f(strN);
                            z10 = zE;
                            int iHashCode = strN.hashCode();
                            i12 = i26;
                            i11 = i22;
                            if (iHashCode != 94660) {
                                if (iHashCode != 95025) {
                                    if (iHashCode == 95027 && strN.equals("_ui")) {
                                        b10 = 1;
                                    } else {
                                        b10 = -1;
                                    }
                                } else if (strN.equals("_ug")) {
                                    b10 = 2;
                                } else {
                                    b10 = -1;
                                }
                            } else if (strN.equals("_in")) {
                                b10 = 0;
                            } else {
                                b10 = -1;
                            }
                            if (b10 != 0 && b10 != 1 && b10 != 2) {
                                i24 = i24;
                                i15 = i12;
                                z10 = false;
                            }
                            if (z10) {
                                arrayList = new ArrayList(c2791t5.O());
                                i19 = 0;
                                i20 = -1;
                                i21 = -1;
                                while (true) {
                                    i16 = i15;
                                    k4Var = k4Var2;
                                    if (i19 < arrayList.size()) {
                                        break;
                                    }
                                    if ("value".equals(((C2826y1) arrayList.get(i19)).C())) {
                                        i20 = i19;
                                    } else if ("currency".equals(((C2826y1) arrayList.get(i19)).C())) {
                                        i21 = i19;
                                    }
                                    i19++;
                                    i15 = i16;
                                    k4Var2 = k4Var;
                                }
                                if (i20 != -1) {
                                    if (!((C2826y1) arrayList.get(i20)).V() || ((C2826y1) arrayList.get(i20)).Q()) {
                                        if (i21 == -1) {
                                            strD = ((C2826y1) arrayList.get(i21)).D();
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
                                        c2791t5.C(i20);
                                        H(c2791t5, "_c");
                                        G(c2791t5, 19, "currency");
                                        break;
                                    }
                                    b().x().a("Value must be specified with a numeric type.");
                                    c2791t5.C(i20);
                                    H(c2791t5, "_c");
                                    G(c2791t5, 18, "value");
                                }
                                if ("_e".equals(c2791t5.N())) {
                                    R(this.f30153g);
                                    if (o4.n((C2798u1) c2791t5.s(), "_fr") != null) {
                                        i24 = i24;
                                    } else if (c2791t6 != null || Math.abs(c2791t6.x() - c2791t5.x()) > 1000) {
                                        c2791t4 = c2791t5;
                                        i24 = i10;
                                    } else {
                                        C2791t1 c2791t7 = (C2791t1) c2791t6.clone();
                                        if (P(c2791t5, c2791t7)) {
                                            e10.U(i25, c2791t7);
                                            i24 = i24;
                                            c2791t1 = null;
                                            c2791t3 = null;
                                        } else {
                                            c2791t1 = c2791t5;
                                            i24 = i10;
                                            c2791t3 = c2791t6;
                                        }
                                        c2791t4 = c2791t1;
                                    }
                                    c2791t3 = c2791t6;
                                } else {
                                    if ("_vs".equals(c2791t5.N())) {
                                        R(this.f30153g);
                                        if (o4.n((C2798u1) c2791t5.s(), "_et") == null) {
                                            if (c2791t4 != null || Math.abs(c2791t4.x() - c2791t5.x()) > 1000) {
                                                i24 = i24;
                                                c2791t3 = c2791t5;
                                                i25 = i10;
                                            } else {
                                                C2791t1 c2791t8 = (C2791t1) c2791t4.clone();
                                                if (P(c2791t8, c2791t5)) {
                                                    i17 = i24;
                                                    e10.U(i17, c2791t8);
                                                    c2791t3 = null;
                                                    c2791t4 = null;
                                                } else {
                                                    i17 = i24;
                                                    c2791t3 = c2791t5;
                                                    i25 = i10;
                                                }
                                                i24 = i17;
                                            }
                                        }
                                    }
                                    i24 = i24;
                                    c2791t3 = c2791t6;
                                }
                                k4Var2 = k4Var;
                                i18 = i11;
                                k4Var2.f30111c.set(i18, (C2798u1) c2791t5.s());
                                i23 = i10 + 1;
                                e10.G0(c2791t5);
                                i26 = i16;
                            } else {
                                k4Var = k4Var2;
                                i16 = i15;
                            }
                            if ("_e".equals(c2791t5.N())) {
                                R(this.f30153g);
                                if (o4.n((C2798u1) c2791t5.s(), "_fr") != null) {
                                    if (c2791t6 != null) {
                                    }
                                    c2791t4 = c2791t5;
                                    i24 = i10;
                                } else {
                                    i24 = i24;
                                }
                                c2791t3 = c2791t6;
                            } else {
                                if ("_vs".equals(c2791t5.N())) {
                                    R(this.f30153g);
                                    if (o4.n((C2798u1) c2791t5.s(), "_et") == null) {
                                        if (c2791t4 != null) {
                                            i24 = i24;
                                            c2791t3 = c2791t5;
                                            i25 = i10;
                                        } else {
                                            i24 = i24;
                                            c2791t3 = c2791t5;
                                            i25 = i10;
                                        }
                                    }
                                }
                                i24 = i24;
                                c2791t3 = c2791t6;
                            }
                            k4Var2 = k4Var;
                            i18 = i11;
                            k4Var2.f30111c.set(i18, (C2798u1) c2791t5.s());
                            i23 = i10 + 1;
                            e10.G0(c2791t5);
                            i26 = i16;
                        }
                        int i28 = 0;
                        boolean z12 = false;
                        boolean z13 = false;
                        while (true) {
                            z11 = z12;
                            if (i28 >= c2791t5.v()) {
                                break;
                            }
                            if ("_c".equals(c2791t5.M(i28).C())) {
                                C2819x1 c2819x1 = (C2819x1) c2791t5.M(i28).t();
                                c2819x1.E(1L);
                                c2791t5.G(i28, (C2826y1) c2819x1.s());
                                z13 = z13;
                                z12 = true;
                            } else {
                                boolean z14 = z13;
                                if ("_r".equals(c2791t5.M(i28).C())) {
                                    C2819x1 c2819x2 = (C2819x1) c2791t5.M(i28).t();
                                    c2819x2.E(1L);
                                    c2791t5.G(i28, (C2826y1) c2819x2.s());
                                    z12 = z11;
                                    z13 = true;
                                } else {
                                    z12 = z11;
                                    z13 = z14;
                                }
                            }
                            i28++;
                        }
                        boolean z15 = z13;
                        if (!z11 && z10) {
                            b().v().b("Marking event as conversion", this.f30158l.D().d(c2791t5.N()));
                            C2819x1 c2819x1A = C2826y1.A();
                            c2819x1A.F("_c");
                            c2819x1A.E(1L);
                            c2791t5.z(c2819x1A);
                        }
                        if (!z15) {
                            b().v().b("Marking event as real-time", this.f30158l.D().d(c2791t5.N()));
                            C2819x1 c2819x1A2 = C2826y1.A();
                            c2819x1A2.F("_r");
                            c2819x1A2.E(1L);
                            c2791t5.z(c2819x1A2);
                        }
                        C3163l c3163l3 = this.f30149c;
                        R(c3163l3);
                        if (c3163l3.T(F(), k4Var2.f30109a.P1(), false, false, false, false, true).f29989e > U().o(k4Var2.f30109a.P1(), C3155j1.f30057p)) {
                            H(c2791t5, "_r");
                            i13 = i12;
                        } else {
                            i13 = 1;
                        }
                        if (t4.X(c2791t5.N()) && z10) {
                            C3163l c3163l4 = this.f30149c;
                            R(c3163l4);
                            i14 = i13;
                            if (c3163l4.T(F(), k4Var2.f30109a.P1(), false, false, true, false, false).f29987c > U().o(k4Var2.f30109a.P1(), C3155j1.f30055o)) {
                                b().w().b("Too many conversions. Not logging as conversion. appId", C3199s1.z(k4Var2.f30109a.P1()));
                                C2819x1 c2819x3 = null;
                                boolean z16 = false;
                                int i29 = -1;
                                for (int i30 = 0; i30 < c2791t5.v(); i30++) {
                                    C2826y1 c2826y1M = c2791t5.M(i30);
                                    C2819x1 c2819x4 = c2819x3;
                                    if ("_c".equals(c2826y1M.C())) {
                                        c2819x3 = (C2819x1) c2826y1M.t();
                                        i29 = i30;
                                    } else if ("_err".equals(c2826y1M.C())) {
                                        c2819x3 = c2819x4;
                                        z16 = true;
                                    } else {
                                        c2819x3 = c2819x4;
                                    }
                                }
                                C2819x1 c2819x5 = c2819x3;
                                if (z16) {
                                    if (c2819x5 != null) {
                                        c2791t5.C(i29);
                                    } else {
                                        c2819x5 = null;
                                        if (c2819x5 != null) {
                                            C2819x1 c2819x6 = (C2819x1) c2819x5.clone();
                                            c2819x6.F("_err");
                                            c2819x6.E(10L);
                                            c2791t5.G(i29, (C2826y1) c2819x6.s());
                                        } else {
                                            b().r().b("Did not find conversion parameter. appId", C3199s1.z(k4Var2.f30109a.P1()));
                                        }
                                    }
                                } else if (c2819x5 != null) {
                                    C2819x1 c2819x7 = (C2819x1) c2819x5.clone();
                                    c2819x7.F("_err");
                                    c2819x7.E(10L);
                                    c2791t5.G(i29, (C2826y1) c2819x7.s());
                                } else {
                                    b().r().b("Did not find conversion parameter. appId", C3199s1.z(k4Var2.f30109a.P1()));
                                }
                            }
                        } else {
                            i14 = i13;
                        }
                        i15 = i14;
                        if (z10) {
                            arrayList = new ArrayList(c2791t5.O());
                            i19 = 0;
                            i20 = -1;
                            i21 = -1;
                            while (true) {
                                i16 = i15;
                                k4Var = k4Var2;
                                if (i19 < arrayList.size()) {
                                    break;
                                    break;
                                }
                                if ("value".equals(((C2826y1) arrayList.get(i19)).C())) {
                                    i20 = i19;
                                } else if ("currency".equals(((C2826y1) arrayList.get(i19)).C())) {
                                    i21 = i19;
                                }
                                i19++;
                                i15 = i16;
                                k4Var2 = k4Var;
                            }
                            if (i20 != -1) {
                                if (((C2826y1) arrayList.get(i20)).V()) {
                                }
                                if (i21 == -1) {
                                    strD = ((C2826y1) arrayList.get(i21)).D();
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
                                c2791t5.C(i20);
                                H(c2791t5, "_c");
                                G(c2791t5, 19, "currency");
                                break;
                            }
                            if ("_e".equals(c2791t5.N())) {
                                R(this.f30153g);
                                if (o4.n((C2798u1) c2791t5.s(), "_fr") != null) {
                                    if (c2791t6 != null) {
                                    }
                                    c2791t4 = c2791t5;
                                    i24 = i10;
                                } else {
                                    i24 = i24;
                                }
                                c2791t3 = c2791t6;
                            } else {
                                if ("_vs".equals(c2791t5.N())) {
                                    R(this.f30153g);
                                    if (o4.n((C2798u1) c2791t5.s(), "_et") == null) {
                                        if (c2791t4 != null) {
                                            i24 = i24;
                                            c2791t3 = c2791t5;
                                            i25 = i10;
                                        } else {
                                            i24 = i24;
                                            c2791t3 = c2791t5;
                                            i25 = i10;
                                        }
                                    }
                                }
                                i24 = i24;
                                c2791t3 = c2791t6;
                            }
                            k4Var2 = k4Var;
                            i18 = i11;
                            k4Var2.f30111c.set(i18, (C2798u1) c2791t5.s());
                            i23 = i10 + 1;
                            e10.G0(c2791t5);
                            i26 = i16;
                        } else {
                            k4Var = k4Var2;
                            i16 = i15;
                        }
                        if ("_e".equals(c2791t5.N())) {
                            R(this.f30153g);
                            if (o4.n((C2798u1) c2791t5.s(), "_fr") != null) {
                                if (c2791t6 != null) {
                                }
                                c2791t4 = c2791t5;
                                i24 = i10;
                            } else {
                                i24 = i24;
                            }
                            c2791t3 = c2791t6;
                        } else {
                            if ("_vs".equals(c2791t5.N())) {
                                R(this.f30153g);
                                if (o4.n((C2798u1) c2791t5.s(), "_et") == null) {
                                    if (c2791t4 != null) {
                                        i24 = i24;
                                        c2791t3 = c2791t5;
                                        i25 = i10;
                                    } else {
                                        i24 = i24;
                                        c2791t3 = c2791t5;
                                        i25 = i10;
                                    }
                                }
                            }
                            i24 = i24;
                            c2791t3 = c2791t6;
                        }
                        k4Var2 = k4Var;
                        i18 = i11;
                        k4Var2.f30111c.set(i18, (C2798u1) c2791t5.s());
                        i23 = i10 + 1;
                        e10.G0(c2791t5);
                        i26 = i16;
                    }
                    c2791t2 = c2791t4;
                    i22 = i18 + 1;
                    str3 = str2;
                }
                int i31 = i26;
                long j15 = 0;
                long jLongValue = 0;
                int i32 = i10;
                int i33 = 0;
                while (i33 < i32) {
                    C2798u1 c2798u1A0 = e10.A0(i33);
                    if ("_e".equals(c2798u1A0.D())) {
                        R(this.f30153g);
                        if (o4.n(c2798u1A0, "_fr") != null) {
                            e10.v(i33);
                            i32--;
                            i33--;
                        } else {
                            R(this.f30153g);
                            c2826y1N = o4.n(c2798u1A0, "_et");
                            if (c2826y1N != null) {
                                if (c2826y1N.V()) {
                                    lValueOf = Long.valueOf(c2826y1N.z());
                                } else {
                                    lValueOf = null;
                                }
                                if (lValueOf != null && lValueOf.longValue() > 0) {
                                    jLongValue += lValueOf.longValue();
                                }
                            }
                        }
                    } else {
                        R(this.f30153g);
                        c2826y1N = o4.n(c2798u1A0, "_et");
                        if (c2826y1N != null) {
                            if (c2826y1N.V()) {
                                lValueOf = Long.valueOf(c2826y1N.z());
                            } else {
                                lValueOf = null;
                            }
                            if (lValueOf != null) {
                                jLongValue += lValueOf.longValue();
                            }
                        }
                    }
                    i33++;
                }
                L(e10, jLongValue, false);
                Iterator it = e10.v0().iterator();
                while (it.hasNext()) {
                    if ("_s".equals(((C2798u1) it.next()).D())) {
                        C3163l c3163l5 = this.f30149c;
                        R(c3163l5);
                        c3163l5.m(e10.s0(), "_se");
                        break;
                    }
                }
                if (o4.w(e10, "_sid") >= 0) {
                    L(e10, jLongValue, true);
                } else {
                    int iW = o4.w(e10, "_se");
                    if (iW >= 0) {
                        e10.w(iW);
                        b().r().b("Session engagement user property is in the bundle without session ID. appId", C3199s1.z(k4Var2.f30109a.P1()));
                    }
                }
                o4 o4Var = this.f30153g;
                R(o4Var);
                o4Var.f30193a.b().v().a("Checking account type status for ad personalization signals");
                Q1 q14 = o4Var.f29868b.f30147a;
                R(q14);
                if (q14.B(e10.s0())) {
                    C3163l c3163l6 = o4Var.f29868b.f30149c;
                    R(c3163l6);
                    C3195r2 c3195r2R = c3163l6.R(e10.s0());
                    if (c3195r2R != null && c3195r2R.I() && o4Var.f30193a.A().s()) {
                        o4Var.f30193a.b().q().a("Turning off ad personalization due to account type");
                        com.google.android.gms.internal.measurement.N1 n1Z = com.google.android.gms.internal.measurement.O1.z();
                        n1Z.A("_npa");
                        n1Z.B(o4Var.f30193a.A().o());
                        n1Z.z(1L);
                        com.google.android.gms.internal.measurement.O1 o10 = (com.google.android.gms.internal.measurement.O1) n1Z.s();
                        int i34 = 0;
                        while (true) {
                            if (i34 >= e10.x0()) {
                                e10.I0(o10);
                                break;
                            }
                            if ("_npa".equals(e10.r0(i34).B())) {
                                e10.p0(i34, o10);
                                break;
                            }
                            i34++;
                        }
                    }
                }
                e10.l0(Long.MAX_VALUE);
                e10.P(Long.MIN_VALUE);
                for (int i35 = 0; i35 < e10.c0(); i35++) {
                    C2798u1 c2798u1A1 = e10.A0(i35);
                    if (c2798u1A1.z() < e10.z0()) {
                        e10.l0(c2798u1A1.z());
                    }
                    if (c2798u1A1.z() > e10.y0()) {
                        e10.P(c2798u1A1.z());
                    }
                }
                e10.V0();
                e10.K0();
                C3108b c3108b = this.f30152f;
                R(c3108b);
                e10.B0(c3108b.m(e10.s0(), e10.v0(), e10.w0(), Long.valueOf(e10.z0()), Long.valueOf(e10.y0())));
                if (U().F(k4Var2.f30109a.P1())) {
                    HashMap map = new HashMap();
                    ArrayList arrayList2 = new ArrayList();
                    SecureRandom secureRandomU = h0().u();
                    int i36 = 0;
                    while (i36 < e10.c0()) {
                        C2791t1 c2791t9 = (C2791t1) e10.A0(i36).t();
                        if (c2791t9.N().equals("_ep")) {
                            R(this.f30153g);
                            String str5 = (String) o4.o((C2798u1) c2791t9.s(), "_en");
                            r rVarV = (r) map.get(str5);
                            if (rVarV == null) {
                                C3163l c3163l7 = this.f30149c;
                                R(c3163l7);
                                rVarV = c3163l7.V(k4Var2.f30109a.P1(), (String) C2608m.l(str5));
                                if (rVarV != null) {
                                    map.put(str5, rVarV);
                                }
                            }
                            if (rVarV != null && rVarV.f30239i == null) {
                                Long l10 = rVarV.f30240j;
                                if (l10 != null && l10.longValue() > 1) {
                                    R(this.f30153g);
                                    o4.P(c2791t9, "_sr", rVarV.f30240j);
                                }
                                Boolean bool = rVarV.f30241k;
                                if (bool != null && bool.booleanValue()) {
                                    R(this.f30153g);
                                    o4.P(c2791t9, "_efs", 1L);
                                }
                                arrayList2.add((C2798u1) c2791t9.s());
                            }
                            e10.U(i36, c2791t9);
                            j13 = j15;
                        } else {
                            Q1 q15 = this.f30147a;
                            R(q15);
                            String strP1 = k4Var2.f30109a.P1();
                            String strE = q15.e(strP1, "measurement.account.time_zone_offset_minutes");
                            if (TextUtils.isEmpty(strE)) {
                                j12 = j15;
                            } else {
                                try {
                                    j12 = Long.parseLong(strE);
                                } catch (NumberFormatException e11) {
                                    q15.f30193a.b().w().c("Unable to parse timezone offset. appId", C3199s1.z(strP1), e11);
                                    j12 = j15;
                                }
                            }
                            long j16 = j15;
                            long jS0 = h0().s0(c2791t9.x(), j12);
                            C2798u1 c2798u1 = (C2798u1) c2791t9.s();
                            j13 = j16;
                            Long l11 = 1L;
                            if (TextUtils.isEmpty("_dbg")) {
                                j14 = j12;
                                Q1 q16 = this.f30147a;
                                R(q16);
                                iR = q16.r(k4Var2.f30109a.P1(), c2791t9.N());
                            } else {
                                Iterator it2 = c2798u1.E().iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        C2826y1 c2826y1 = (C2826y1) it2.next();
                                        j14 = j12;
                                        if (!"_dbg".equals(c2826y1.C())) {
                                            j12 = j14;
                                        } else if (l11.equals(Long.valueOf(c2826y1.z()))) {
                                            iR = 1;
                                        } else {
                                            Q1 q17 = this.f30147a;
                                            R(q17);
                                            iR = q17.r(k4Var2.f30109a.P1(), c2791t9.N());
                                        }
                                    } else {
                                        j14 = j12;
                                        Q1 q18 = this.f30147a;
                                        R(q18);
                                        iR = q18.r(k4Var2.f30109a.P1(), c2791t9.N());
                                    }
                                }
                            }
                            if (iR <= 0) {
                                b().w().c("Sample rate must be positive. event, rate", c2791t9.N(), Integer.valueOf(iR));
                                arrayList2.add((C2798u1) c2791t9.s());
                                e10.U(i36, c2791t9);
                            } else {
                                r rVarA = (r) map.get(c2791t9.N());
                                if (rVarA == null) {
                                    C3163l c3163l8 = this.f30149c;
                                    R(c3163l8);
                                    rVarA = c3163l8.V(k4Var2.f30109a.P1(), c2791t9.N());
                                    if (rVarA == null) {
                                        b().w().c("Event being bundled has no eventAggregate. appId, eventName", k4Var2.f30109a.P1(), c2791t9.N());
                                        rVarA = new r(k4Var2.f30109a.P1(), c2791t9.N(), 1L, 1L, 1L, c2791t9.x(), 0L, null, null, null, null);
                                    }
                                }
                                R(this.f30153g);
                                Long l12 = (Long) o4.o((C2798u1) c2791t9.s(), "_eid");
                                boolean z17 = l12 != null;
                                if (iR == 1) {
                                    arrayList2.add((C2798u1) c2791t9.s());
                                    if (z17 && (rVarA.f30239i != null || rVarA.f30240j != null || rVarA.f30241k != null)) {
                                        map.put(c2791t9.N(), rVarA.a(null, null, null));
                                    }
                                    e10.U(i36, c2791t9);
                                } else {
                                    if (secureRandomU.nextInt(iR) == 0) {
                                        R(this.f30153g);
                                        Long lValueOf2 = Long.valueOf(iR);
                                        o4.P(c2791t9, "_sr", lValueOf2);
                                        arrayList2.add((C2798u1) c2791t9.s());
                                        if (z17) {
                                            rVarA = rVarA.a(null, lValueOf2, null);
                                        }
                                        map.put(c2791t9.N(), rVarA.b(c2791t9.x(), jS0));
                                        secureRandomU = secureRandomU;
                                        k4Var2 = k4Var2;
                                    } else {
                                        Long l13 = rVarA.f30238h;
                                        if ((l13 != null ? l13.longValue() : h0().s0(c2791t9.w(), j14)) != jS0) {
                                            R(this.f30153g);
                                            o4.P(c2791t9, "_efs", 1L);
                                            R(this.f30153g);
                                            Long lValueOf3 = Long.valueOf(iR);
                                            o4.P(c2791t9, "_sr", lValueOf3);
                                            arrayList2.add((C2798u1) c2791t9.s());
                                            if (z17) {
                                                rVarA = rVarA.a(null, lValueOf3, Boolean.TRUE);
                                            }
                                            map.put(c2791t9.N(), rVarA.b(c2791t9.x(), jS0));
                                        } else if (z17) {
                                            map.put(c2791t9.N(), rVarA.a(l12, null, null));
                                        }
                                        e10 = e10;
                                    }
                                    e10.U(i36, c2791t9);
                                }
                                i36++;
                                secureRandomU = secureRandomU;
                                j15 = j13;
                                k4Var2 = k4Var2;
                            }
                        }
                        k4Var2 = k4Var2;
                        i36++;
                        secureRandomU = secureRandomU;
                        j15 = j13;
                        k4Var2 = k4Var2;
                    }
                    j11 = j15;
                    k4 k4Var3 = k4Var2;
                    if (arrayList2.size() < e10.c0()) {
                        e10.N0();
                        e10.C0(arrayList2);
                    }
                    for (Map.Entry entry : map.entrySet()) {
                        C3163l c3163l9 = this.f30149c;
                        R(c3163l9);
                        c3163l9.q((r) entry.getValue());
                    }
                    k4Var2 = k4Var3;
                } else {
                    j11 = 0;
                }
                String strP2 = k4Var2.f30109a.P1();
                C3163l c3163l10 = this.f30149c;
                R(c3163l10);
                C3195r2 c3195r2R2 = c3163l10.R(strP2);
                if (c3195r2R2 == null) {
                    b().r().b("Bundling raw events w/o app info. appId", C3199s1.z(k4Var2.f30109a.P1()));
                } else if (e10.c0() > 0) {
                    long jX = c3195r2R2.X();
                    if (jX != j11) {
                        e10.e0(jX);
                    } else {
                        e10.R0();
                    }
                    long jZ = c3195r2R2.Z();
                    if (jZ != j11) {
                        jX = jZ;
                    }
                    if (jX != j11) {
                        e10.f0(jX);
                    } else {
                        e10.S0();
                    }
                    c3195r2R2.e();
                    e10.E((int) c3195r2R2.Y());
                    c3195r2R2.C(e10.z0());
                    c3195r2R2.z(e10.y0());
                    String strC0 = c3195r2R2.c0();
                    if (strC0 != null) {
                        e10.Y(strC0);
                    } else {
                        e10.O0();
                    }
                    C3163l c3163l11 = this.f30149c;
                    R(c3163l11);
                    c3163l11.p(c3195r2R2);
                }
                if (e10.c0() > 0) {
                    this.f30158l.d();
                    Q1 q19 = this.f30147a;
                    R(q19);
                    C2695g1 c2695g1T = q19.t(k4Var2.f30109a.P1());
                    if (c2695g1T != null && c2695g1T.O()) {
                        e10.G(c2695g1T.y());
                    } else if (k4Var2.f30109a.B().isEmpty()) {
                        e10.G(-1L);
                    } else {
                        b().w().b("Did not find measurement config or missing version info. appId", C3199s1.z(k4Var2.f30109a.P1()));
                    }
                    C3163l c3163l12 = this.f30149c;
                    R(c3163l12);
                    com.google.android.gms.internal.measurement.F1 f10 = (com.google.android.gms.internal.measurement.F1) e10.s();
                    c3163l12.h();
                    c3163l12.i();
                    C2608m.l(f10);
                    C2608m.f(f10.P1());
                    C2608m.p(f10.i1());
                    c3163l12.h0();
                    long jA = c3163l12.f30193a.c().a();
                    long jD1 = f10.D1();
                    c3163l12.f30193a.z();
                    if (jD1 >= jA - C3143h.i()) {
                        long jD2 = f10.D1();
                        c3163l12.f30193a.z();
                        if (jD2 > C3143h.i() + jA) {
                            c3163l12.f30193a.b().w().d("Storing bundle outside of the max uploading time span. appId, now, timestamp", C3199s1.z(f10.P1()), Long.valueOf(jA), Long.valueOf(f10.D1()));
                        }
                    } else {
                        c3163l12.f30193a.b().w().d("Storing bundle outside of the max uploading time span. appId, now, timestamp", C3199s1.z(f10.P1()), Long.valueOf(jA), Long.valueOf(f10.D1()));
                    }
                    byte[] bArrI = f10.i();
                    try {
                        o4 o4Var2 = c3163l12.f29868b.f30153g;
                        R(o4Var2);
                        byte[] bArrO = o4Var2.O(bArrI);
                        c3163l12.f30193a.b().v().b("Saving bundle, size", Integer.valueOf(bArrO.length));
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("app_id", f10.P1());
                        contentValues.put("bundle_end_timestamp", Long.valueOf(f10.D1()));
                        contentValues.put(Guest.DATA, bArrO);
                        contentValues.put("has_realtime", Integer.valueOf(i31));
                        if (f10.o1()) {
                            contentValues.put("retry_count", Integer.valueOf(f10.x1()));
                        }
                        try {
                            if (c3163l12.P().insert("queue", null, contentValues) == -1) {
                                c3163l12.f30193a.b().r().b("Failed to insert bundle (got -1). appId", C3199s1.z(f10.P1()));
                            }
                        } catch (SQLiteException e12) {
                            c3163l12.f30193a.b().r().c("Error storing bundle. appId", C3199s1.z(f10.P1()), e12);
                        }
                    } catch (IOException e13) {
                        c3163l12.f30193a.b().r().c("Data loss. Failed to serialize bundle. appId", C3199s1.z(f10.P1()), e13);
                    }
                }
                C3163l c3163l13 = this.f30149c;
                R(c3163l13);
                List list2 = k4Var2.f30110b;
                C2608m.l(list2);
                c3163l13.h();
                c3163l13.i();
                StringBuilder sb2 = new StringBuilder("rowid in (");
                for (int i37 = 0; i37 < list2.size(); i37++) {
                    if (i37 != 0) {
                        sb2.append(",");
                    }
                    sb2.append(((Long) list2.get(i37)).longValue());
                }
                sb2.append(")");
                int iDelete = c3163l13.P().delete("raw_events", sb2.toString(), null);
                if (iDelete != list2.size()) {
                    c3163l13.f30193a.b().r().c("Deleted fewer rows from raw events table than expected", Integer.valueOf(iDelete), Integer.valueOf(list2.size()));
                }
                C3163l c3163l14 = this.f30149c;
                R(c3163l14);
                try {
                    c3163l14.P().execSQL("delete from raw_events_metadata where app_id=? and metadata_fingerprint not in (select distinct metadata_fingerprint from raw_events where app_id=?)", new String[]{strP2, strP2});
                } catch (SQLiteException e14) {
                    c3163l14.f30193a.b().r().c("Failed to remove unused event metadata. appId", C3199s1.z(strP2), e14);
                }
                C3163l c3163l15 = this.f30149c;
                R(c3163l15);
                c3163l15.o();
                C3163l c3163l16 = this.f30149c;
                R(c3163l16);
                c3163l16.f0();
                return true;
            }
            C3163l c3163l17 = this.f30149c;
            R(c3163l17);
            c3163l17.o();
            C3163l c3163l18 = this.f30149c;
            R(c3163l18);
            c3163l18.f0();
            return false;
        } catch (Throwable th) {
            C3163l c3163l19 = this.f30149c;
            R(c3163l19);
            c3163l19.f0();
            throw th;
        }
    }

    private final boolean O() {
        a().h();
        g();
        C3163l c3163l = this.f30149c;
        R(c3163l);
        if (c3163l.r()) {
            return true;
        }
        C3163l c3163l2 = this.f30149c;
        R(c3163l2);
        return !TextUtils.isEmpty(c3163l2.Z());
    }

    private final boolean P(C2791t1 c2791t1, C2791t1 c2791t2) {
        C2608m.a("_e".equals(c2791t1.N()));
        R(this.f30153g);
        C2826y1 c2826y1N = o4.n((C2798u1) c2791t1.s(), "_sc");
        String strD = c2826y1N == null ? null : c2826y1N.D();
        R(this.f30153g);
        C2826y1 c2826y1N2 = o4.n((C2798u1) c2791t2.s(), "_pc");
        String strD2 = c2826y1N2 != null ? c2826y1N2.D() : null;
        if (strD2 == null || !strD2.equals(strD)) {
            return false;
        }
        C2608m.a("_e".equals(c2791t1.N()));
        R(this.f30153g);
        C2826y1 c2826y1N3 = o4.n((C2798u1) c2791t1.s(), "_et");
        if (c2826y1N3 == null || !c2826y1N3.V() || c2826y1N3.z() <= 0) {
            return true;
        }
        long jZ = c2826y1N3.z();
        R(this.f30153g);
        C2826y1 c2826y1N4 = o4.n((C2798u1) c2791t2.s(), "_et");
        if (c2826y1N4 != null && c2826y1N4.z() > 0) {
            jZ += c2826y1N4.z();
        }
        R(this.f30153g);
        o4.P(c2791t2, "_et", Long.valueOf(jZ));
        R(this.f30153g);
        o4.P(c2791t1, "_fr", 1L);
        return true;
    }

    private static final boolean Q(y4 y4Var) {
        return (TextUtils.isEmpty(y4Var.f30393b) && TextUtils.isEmpty(y4Var.f30408q)) ? false : true;
    }

    private static final AbstractC3113b4 R(AbstractC3113b4 abstractC3113b4) {
        if (abstractC3113b4 == null) {
            throw new IllegalStateException("Upload Component not created");
        }
        if (abstractC3113b4.k()) {
            return abstractC3113b4;
        }
        throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(abstractC3113b4.getClass())));
    }

    public static m4 f0(Context context) {
        C2608m.l(context);
        C2608m.l(context.getApplicationContext());
        if (f30141F == null) {
            synchronized (m4.class) {
                try {
                    if (f30141F == null) {
                        f30141F = new m4((n4) C2608m.l(new n4(context)), null);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f30141F;
    }

    static /* bridge */ /* synthetic */ void k0(m4 m4Var, n4 n4Var) {
        m4Var.a().h();
        m4Var.f30157k = new J1(m4Var);
        C3163l c3163l = new C3163l(m4Var);
        c3163l.j();
        m4Var.f30149c = c3163l;
        m4Var.U().z((InterfaceC3138g) C2608m.l(m4Var.f30147a));
        J3 j10 = new J3(m4Var);
        j10.j();
        m4Var.f30155i = j10;
        C3108b c3108b = new C3108b(m4Var);
        c3108b.j();
        m4Var.f30152f = c3108b;
        Y2 y10 = new Y2(m4Var);
        y10.j();
        m4Var.f30154h = y10;
        Z3 z10 = new Z3(m4Var);
        z10.j();
        m4Var.f30151e = z10;
        m4Var.f30150d = new A1(m4Var);
        if (m4Var.f30163q != m4Var.f30164r) {
            m4Var.b().r().c("Not all upload components initialized", Integer.valueOf(m4Var.f30163q), Integer.valueOf(m4Var.f30164r));
        }
        m4Var.f30159m = true;
    }

    final void A(String str, C1796b c1796b) {
        a().h();
        g();
        this.f30142A.put(str, c1796b);
        C3163l c3163l = this.f30149c;
        R(c3163l);
        C2608m.l(str);
        C2608m.l(c1796b);
        c3163l.h();
        c3163l.i();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("consent_state", c1796b.h());
        try {
            if (c3163l.P().insertWithOnConflict("consent_settings", null, contentValues, 5) == -1) {
                c3163l.f30193a.b().r().b("Failed to insert/update consent setting (got -1). appId", C3199s1.z(str));
            }
        } catch (SQLiteException e10) {
            c3163l.f30193a.b().r().c("Error storing consent setting. appId, error", C3199s1.z(str), e10);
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
            if (!y4Var.f30399h) {
                S(y4Var);
                return;
            }
            int iN0 = h0().n0(p4Var.f30213b);
            int length = 0;
            if (iN0 != 0) {
                t4 t4VarH0 = h0();
                String str = p4Var.f30213b;
                U();
                String strR = t4VarH0.r(str, 24, true);
                String str2 = p4Var.f30213b;
                h0().B(this.f30146E, y4Var.f30392a, iN0, "_ev", strR, str2 != null ? str2.length() : 0);
                return;
            }
            int iJ0 = h0().j0(p4Var.f30213b, p4Var.zza());
            if (iJ0 != 0) {
                t4 t4VarH1 = h0();
                String str3 = p4Var.f30213b;
                U();
                String strR2 = t4VarH1.r(str3, 24, true);
                Object objZza = p4Var.zza();
                if (objZza != null && ((objZza instanceof String) || (objZza instanceof CharSequence))) {
                    length = objZza.toString().length();
                }
                h0().B(this.f30146E, y4Var.f30392a, iJ0, "_ev", strR2, length);
                return;
            }
            Object objP = h0().p(p4Var.f30213b, p4Var.zza());
            if (objP == null) {
                return;
            }
            if ("_sid".equals(p4Var.f30213b)) {
                long j10 = p4Var.f30214c;
                String str4 = p4Var.f30217f;
                String str5 = (String) C2608m.l(y4Var.f30392a);
                C3163l c3163l = this.f30149c;
                R(c3163l);
                r4 r4VarX = c3163l.X(str5, "_sno");
                if (r4VarX != null) {
                    Object obj = r4VarX.f30283e;
                    if (obj instanceof Long) {
                        jLongValue = ((Long) obj).longValue();
                    } else {
                        if (r4VarX != null) {
                            b().w().b("Retrieved last session number from database does not contain a valid (long) value", r4VarX.f30283e);
                        }
                        C3163l c3163l2 = this.f30149c;
                        R(c3163l2);
                        rVarV = c3163l2.V(str5, "_s");
                        if (rVarV != null) {
                            jLongValue = rVarV.f30233c;
                            b().v().b("Backfill the session number. Last used session number", Long.valueOf(jLongValue));
                        } else {
                            jLongValue = 0;
                        }
                    }
                } else {
                    if (r4VarX != null) {
                        b().w().b("Retrieved last session number from database does not contain a valid (long) value", r4VarX.f30283e);
                    }
                    C3163l c3163l3 = this.f30149c;
                    R(c3163l3);
                    rVarV = c3163l3.V(str5, "_s");
                    if (rVarV != null) {
                        jLongValue = rVarV.f30233c;
                        b().v().b("Backfill the session number. Last used session number", Long.valueOf(jLongValue));
                    } else {
                        jLongValue = 0;
                    }
                }
                B(new p4("_sno", j10, Long.valueOf(jLongValue + 1), str4), y4Var);
            }
            r4 r4Var = new r4((String) C2608m.l(y4Var.f30392a), (String) C2608m.l(p4Var.f30217f), p4Var.f30213b, p4Var.f30214c, objP);
            b().v().c("Setting user property", this.f30158l.D().f(r4Var.f30281c), objP);
            C3163l c3163l4 = this.f30149c;
            R(c3163l4);
            c3163l4.e0();
            try {
                if ("_id".equals(r4Var.f30281c)) {
                    C3163l c3163l5 = this.f30149c;
                    R(c3163l5);
                    r4 r4VarX2 = c3163l5.X(y4Var.f30392a, "_id");
                    if (r4VarX2 != null && !r4Var.f30283e.equals(r4VarX2.f30283e)) {
                        C3163l c3163l6 = this.f30149c;
                        R(c3163l6);
                        c3163l6.m(y4Var.f30392a, "_lair");
                    }
                }
                S(y4Var);
                C3163l c3163l7 = this.f30149c;
                R(c3163l7);
                boolean zX = c3163l7.x(r4Var);
                C3163l c3163l8 = this.f30149c;
                R(c3163l8);
                c3163l8.o();
                if (!zX) {
                    b().r().c("Too many unique user properties are set. Ignoring user property", this.f30158l.D().f(r4Var.f30281c), r4Var.f30283e);
                    h0().B(this.f30146E, y4Var.f30392a, 9, null, null, 0);
                }
            } finally {
                C3163l c3163l9 = this.f30149c;
                R(c3163l9);
                c3163l9.f0();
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
        boolean z10;
        Cursor cursor;
        Cursor cursor2;
        Cursor cursorRawQuery;
        String string;
        C3195r2 c3195r2R;
        int iO;
        int iMax;
        C3163l c3163l;
        boolean z11;
        boolean z12;
        Cursor cursor3;
        int i10;
        Cursor cursor4;
        List listSubList;
        com.google.android.gms.internal.measurement.B1 b1W;
        int size;
        ArrayList arrayList;
        int i11;
        boolean zI;
        boolean zI2;
        boolean zB;
        int i12;
        String strD;
        C3119c4 c3119c4;
        String string2;
        String strW;
        com.google.android.gms.internal.measurement.E1 e10;
        Iterator it;
        String strF;
        int i13;
        com.google.android.gms.internal.measurement.F1 f10;
        com.google.android.gms.internal.measurement.F1 f11;
        Cursor cursorQuery;
        Cursor cursor5;
        ArrayList arrayList2;
        int length;
        long j10;
        GZIPInputStream gZIPInputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] bArr;
        int i14;
        byte[] byteArray;
        com.google.android.gms.internal.measurement.E1 e11;
        Cursor cursorRawQuery2;
        a().h();
        g();
        int i15 = 1;
        this.f30167u = true;
        int i16 = 0;
        try {
            this.f30158l.d();
            Boolean boolJ = this.f30158l.L().J();
            try {
                if (boolJ == null) {
                    b().w().a("Upload data called on the client side before use of service was decided");
                    this.f30167u = false;
                } else if (boolJ.booleanValue()) {
                    b().r().a("Upload called in the client side when service should be used");
                    this.f30167u = false;
                } else if (this.f30161o > 0) {
                    M();
                    this.f30167u = false;
                } else {
                    a().h();
                    if (this.f30170x != null) {
                        b().v().a("Uploading requested multiple times");
                        this.f30167u = false;
                    } else {
                        C3229y1 c3229y1 = this.f30148b;
                        R(c3229y1);
                        if (c3229y1.m()) {
                            long jA = c().a();
                            Cursor cursor6 = null;
                            int iO2 = U().o(null, C3155j1.f30018R);
                            U();
                            long jI = jA - C3143h.I();
                            for (int i17 = 0; i17 < iO2 && N(null, jI); i17++) {
                            }
                            long jA2 = this.f30155i.f29639g.a();
                            if (jA2 != 0) {
                                b().q().b("Uploading events. Elapsed time since last upload attempt (ms)", Long.valueOf(Math.abs(jA - jA2)));
                            }
                            C3163l c3163l2 = this.f30149c;
                            R(c3163l2);
                            String strZ = c3163l2.Z();
                            long j11 = -1;
                            if (TextUtils.isEmpty(strZ)) {
                                try {
                                    this.f30172z = -1L;
                                    C3163l c3163l3 = this.f30149c;
                                    R(c3163l3);
                                    U();
                                    long jI2 = jA - C3143h.I();
                                    c3163l3.h();
                                    c3163l3.i();
                                    try {
                                        cursorRawQuery = c3163l3.P().rawQuery("select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;", new String[]{String.valueOf(jI2)});
                                        try {
                                            if (cursorRawQuery.moveToFirst()) {
                                                string = cursorRawQuery.getString(0);
                                                cursorRawQuery.close();
                                            } else {
                                                c3163l3.f30193a.b().v().a("No expired configs for apps with pending events");
                                                cursorRawQuery.close();
                                                string = null;
                                            }
                                        } catch (SQLiteException e12) {
                                            e = e12;
                                            c3163l3.f30193a.b().r().b("Error selecting expired configs", e);
                                            if (cursorRawQuery != null) {
                                            }
                                            string = null;
                                            if (!TextUtils.isEmpty(string)) {
                                                C3163l c3163l4 = this.f30149c;
                                                R(c3163l4);
                                                c3195r2R = c3163l4.R(string);
                                                if (c3195r2R != null) {
                                                    i(c3195r2R);
                                                }
                                            }
                                            this.f30167u = false;
                                            K();
                                        }
                                    } catch (SQLiteException e13) {
                                        e = e13;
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
                                        C3163l c3163l5 = this.f30149c;
                                        R(c3163l5);
                                        c3195r2R = c3163l5.R(string);
                                        if (c3195r2R != null) {
                                            i(c3195r2R);
                                        }
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    cursor2 = cursor;
                                }
                            } else {
                                if (this.f30172z == -1) {
                                    C3163l c3163l6 = this.f30149c;
                                    R(c3163l6);
                                    try {
                                        cursorRawQuery2 = c3163l6.P().rawQuery("select rowid from raw_events order by rowid desc limit 1;", null);
                                        try {
                                            try {
                                                if (cursorRawQuery2.moveToFirst()) {
                                                    j11 = cursorRawQuery2.getLong(0);
                                                }
                                            } catch (SQLiteException e14) {
                                                e = e14;
                                                c3163l6.f30193a.b().r().b("Error querying raw events", e);
                                                if (cursorRawQuery2 != null) {
                                                }
                                                this.f30172z = j11;
                                                iO = U().o(strZ, C3155j1.f30041h);
                                                iMax = Math.max(0, U().o(strZ, C3155j1.f30043i));
                                                c3163l = this.f30149c;
                                                R(c3163l);
                                                c3163l.h();
                                                c3163l.i();
                                                if (iO > 0) {
                                                    z11 = true;
                                                } else {
                                                    z11 = false;
                                                }
                                                C2608m.a(z11);
                                                if (iMax > 0) {
                                                    z12 = true;
                                                } else {
                                                    z12 = false;
                                                }
                                                C2608m.a(z12);
                                                C2608m.f(strZ);
                                                cursorQuery = c3163l.P().query("queue", new String[]{"rowid", Guest.DATA, "retry_count"}, "app_id=?", new String[]{strZ}, null, null, "rowid", String.valueOf(iO));
                                                try {
                                                    try {
                                                        if (cursorQuery.moveToFirst()) {
                                                            arrayList2 = new ArrayList();
                                                            length = 0;
                                                            while (true) {
                                                                j10 = cursorQuery.getLong(i16);
                                                                try {
                                                                    byte[] blob = cursorQuery.getBlob(i15);
                                                                    i10 = i15;
                                                                    try {
                                                                        try {
                                                                            o4 o4Var = c3163l.f29868b.f30153g;
                                                                            R(o4Var);
                                                                            try {
                                                                                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(blob);
                                                                                gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                                                                                byteArrayOutputStream = new ByteArrayOutputStream();
                                                                                bArr = new byte[1024];
                                                                                while (true) {
                                                                                    i14 = gZIPInputStream.read(bArr);
                                                                                    if (i14 <= 0) {
                                                                                        break;
                                                                                    }
                                                                                    cursor5 = cursorQuery;
                                                                                    try {
                                                                                        byteArrayOutputStream.write(bArr, 0, i14);
                                                                                        cursorQuery = cursor5;
                                                                                    } catch (IOException e15) {
                                                                                        e = e15;
                                                                                    }
                                                                                }
                                                                                gZIPInputStream.close();
                                                                                byteArrayInputStream.close();
                                                                                byteArray = byteArrayOutputStream.toByteArray();
                                                                                if (arrayList2.isEmpty()) {
                                                                                }
                                                                                try {
                                                                                    e11 = (com.google.android.gms.internal.measurement.E1) o4.C(com.google.android.gms.internal.measurement.F1.L1(), byteArray);
                                                                                    if (!cursorQuery.isNull(2)) {
                                                                                        e11.i0(cursorQuery.getInt(2));
                                                                                    }
                                                                                    length += byteArray.length;
                                                                                    arrayList2.add(Pair.create((com.google.android.gms.internal.measurement.F1) e11.s(), Long.valueOf(j10)));
                                                                                } catch (IOException e16) {
                                                                                    c3163l.f30193a.b().r().c("Failed to merge queued bundle. appId", C3199s1.z(strZ), e16);
                                                                                }
                                                                                cursor5 = cursorQuery;
                                                                            } catch (IOException e17) {
                                                                                e = e17;
                                                                                cursor5 = cursorQuery;
                                                                            }
                                                                        } catch (SQLiteException e18) {
                                                                            e = e18;
                                                                            cursor5 = cursorQuery;
                                                                            cursor4 = cursor5;
                                                                            try {
                                                                                c3163l.f30193a.b().r().c("Error querying bundles. appId", C3199s1.z(strZ), e);
                                                                                listSubList = Collections.EMPTY_LIST;
                                                                                if (cursor4 != null) {
                                                                                    cursor4.close();
                                                                                }
                                                                                if (!listSubList.isEmpty()) {
                                                                                    if (V(strZ).i(EnumC1795a.AD_STORAGE)) {
                                                                                        it = listSubList.iterator();
                                                                                        while (true) {
                                                                                            if (!it.hasNext()) {
                                                                                                strF = null;
                                                                                                break;
                                                                                            }
                                                                                            f11 = (com.google.android.gms.internal.measurement.F1) ((Pair) it.next()).first;
                                                                                            if (!f11.F().isEmpty()) {
                                                                                                strF = f11.F();
                                                                                                break;
                                                                                            }
                                                                                        }
                                                                                        if (strF != null) {
                                                                                            for (i13 = 0; i13 < listSubList.size(); i13++) {
                                                                                                f10 = (com.google.android.gms.internal.measurement.F1) ((Pair) listSubList.get(i13)).first;
                                                                                                if (f10.F().isEmpty()) {
                                                                                                    listSubList = listSubList.subList(0, i13);
                                                                                                    break;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    b1W = com.google.android.gms.internal.measurement.D1.w();
                                                                                    size = listSubList.size();
                                                                                    arrayList = new ArrayList(listSubList.size());
                                                                                    if (U().C(strZ)) {
                                                                                        i11 = 0;
                                                                                    } else {
                                                                                        i11 = 0;
                                                                                    }
                                                                                    zI = V(strZ).i(EnumC1795a.AD_STORAGE);
                                                                                    zI2 = V(strZ).i(EnumC1795a.ANALYTICS_STORAGE);
                                                                                    n6.b();
                                                                                    zB = U().B(null, C3155j1.f29992A0);
                                                                                    for (i12 = 0; i12 < size; i12++) {
                                                                                        e10 = (com.google.android.gms.internal.measurement.E1) ((com.google.android.gms.internal.measurement.F1) ((Pair) listSubList.get(i12)).first).t();
                                                                                        arrayList.add((Long) ((Pair) listSubList.get(i12)).second);
                                                                                        U().q();
                                                                                        e10.o0(68000L);
                                                                                        e10.n0(jA);
                                                                                        this.f30158l.d();
                                                                                        e10.j0(false);
                                                                                        if (i11 == 0) {
                                                                                            e10.M0();
                                                                                        }
                                                                                        if (!zI) {
                                                                                            e10.T0();
                                                                                            e10.P0();
                                                                                        }
                                                                                        if (!zI2) {
                                                                                            e10.J0();
                                                                                        }
                                                                                        h(strZ, e10);
                                                                                        if (!zB) {
                                                                                            e10.U0();
                                                                                        }
                                                                                        if (U().B(strZ, C3155j1.f30022V)) {
                                                                                            byte[] bArrI = ((com.google.android.gms.internal.measurement.F1) e10.s()).i();
                                                                                            o4 o4Var2 = this.f30153g;
                                                                                            R(o4Var2);
                                                                                            e10.F(o4Var2.x(bArrI));
                                                                                        }
                                                                                        b1W.v(e10);
                                                                                    }
                                                                                    if (Log.isLoggable(b().C(), 2)) {
                                                                                        o4 o4Var3 = this.f30153g;
                                                                                        R(o4Var3);
                                                                                        strD = o4Var3.D((com.google.android.gms.internal.measurement.D1) b1W.s());
                                                                                    } else {
                                                                                        strD = null;
                                                                                    }
                                                                                    R(this.f30153g);
                                                                                    byte[] bArrI2 = ((com.google.android.gms.internal.measurement.D1) b1W.s()).i();
                                                                                    c3119c4 = this.f30156j;
                                                                                    C2708h6.b();
                                                                                    if (c3119c4.f30193a.z().B(strZ, C3155j1.f30072w0)) {
                                                                                        Q1 q10 = c3119c4.f29868b.f30147a;
                                                                                        R(q10);
                                                                                        strW = q10.w(strZ);
                                                                                        if (TextUtils.isEmpty(strW)) {
                                                                                            string2 = (String) C3155j1.f30061r.a(null);
                                                                                        } else {
                                                                                            Uri uri = Uri.parse((String) C3155j1.f30061r.a(null));
                                                                                            Uri.Builder builderBuildUpon = uri.buildUpon();
                                                                                            builderBuildUpon.authority(strW + "." + uri.getAuthority());
                                                                                            string2 = builderBuildUpon.build().toString();
                                                                                        }
                                                                                    } else {
                                                                                        string2 = (String) C3155j1.f30061r.a(null);
                                                                                    }
                                                                                    try {
                                                                                        URL url = new URL(string2);
                                                                                        C2608m.a(!arrayList.isEmpty());
                                                                                        if (this.f30170x != null) {
                                                                                            b().r().a("Set uploading progress before finishing the previous upload");
                                                                                        } else {
                                                                                            this.f30170x = new ArrayList(arrayList);
                                                                                        }
                                                                                        this.f30155i.f29640h.b(jA);
                                                                                        b().v().d("Uploading data. app, uncompressed size, data", size > 0 ? b1W.w(0).P1() : "?", Integer.valueOf(bArrI2.length), strD);
                                                                                        this.f30166t = i10;
                                                                                        C3229y1 c3229y2 = this.f30148b;
                                                                                        R(c3229y2);
                                                                                        C3131e4 c3131e4 = new C3131e4(this, strZ);
                                                                                        c3229y2.h();
                                                                                        c3229y2.i();
                                                                                        C2608m.l(url);
                                                                                        C2608m.l(bArrI2);
                                                                                        C2608m.l(c3131e4);
                                                                                        c3229y2.f30193a.a().y(new RunnableC3219w1(c3229y2, strZ, url, bArrI2, null, c3131e4));
                                                                                    } catch (MalformedURLException unused) {
                                                                                        b().r().c("Failed to parse upload URL. Not uploading. appId", C3199s1.z(strZ), string2);
                                                                                    }
                                                                                }
                                                                                this.f30167u = false;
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
                                                                    } catch (IOException e19) {
                                                                        e = e19;
                                                                        cursor5 = cursorQuery;
                                                                        c3163l.f30193a.b().r().c("Failed to unzip queued bundle. appId", C3199s1.z(strZ), e);
                                                                        if (cursor5.moveToNext()) {
                                                                            break;
                                                                        } else {
                                                                            break;
                                                                        }
                                                                        cursor5.close();
                                                                        listSubList = arrayList2;
                                                                        if (!listSubList.isEmpty()) {
                                                                            if (V(strZ).i(EnumC1795a.AD_STORAGE)) {
                                                                                it = listSubList.iterator();
                                                                                while (true) {
                                                                                    if (!it.hasNext()) {
                                                                                        strF = null;
                                                                                        break;
                                                                                    }
                                                                                    f11 = (com.google.android.gms.internal.measurement.F1) ((Pair) it.next()).first;
                                                                                    if (!f11.F().isEmpty()) {
                                                                                        strF = f11.F();
                                                                                        break;
                                                                                    }
                                                                                }
                                                                                if (strF != null) {
                                                                                    while (i13 < listSubList.size()) {
                                                                                        f10 = (com.google.android.gms.internal.measurement.F1) ((Pair) listSubList.get(i13)).first;
                                                                                        if (f10.F().isEmpty()) {
                                                                                            listSubList = listSubList.subList(0, i13);
                                                                                            break;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            b1W = com.google.android.gms.internal.measurement.D1.w();
                                                                            size = listSubList.size();
                                                                            arrayList = new ArrayList(listSubList.size());
                                                                            if (U().C(strZ)) {
                                                                                i11 = 0;
                                                                            } else {
                                                                                i11 = 0;
                                                                            }
                                                                            zI = V(strZ).i(EnumC1795a.AD_STORAGE);
                                                                            zI2 = V(strZ).i(EnumC1795a.ANALYTICS_STORAGE);
                                                                            n6.b();
                                                                            zB = U().B(null, C3155j1.f29992A0);
                                                                            while (i12 < size) {
                                                                                e10 = (com.google.android.gms.internal.measurement.E1) ((com.google.android.gms.internal.measurement.F1) ((Pair) listSubList.get(i12)).first).t();
                                                                                arrayList.add((Long) ((Pair) listSubList.get(i12)).second);
                                                                                U().q();
                                                                                e10.o0(68000L);
                                                                                e10.n0(jA);
                                                                                this.f30158l.d();
                                                                                e10.j0(false);
                                                                                if (i11 == 0) {
                                                                                    e10.M0();
                                                                                }
                                                                                if (!zI) {
                                                                                    e10.T0();
                                                                                    e10.P0();
                                                                                }
                                                                                if (!zI2) {
                                                                                    e10.J0();
                                                                                }
                                                                                h(strZ, e10);
                                                                                if (!zB) {
                                                                                    e10.U0();
                                                                                }
                                                                                if (U().B(strZ, C3155j1.f30022V)) {
                                                                                    byte[] bArrI3 = ((com.google.android.gms.internal.measurement.F1) e10.s()).i();
                                                                                    o4 o4Var4 = this.f30153g;
                                                                                    R(o4Var4);
                                                                                    e10.F(o4Var4.x(bArrI3));
                                                                                }
                                                                                b1W.v(e10);
                                                                            }
                                                                            if (Log.isLoggable(b().C(), 2)) {
                                                                                o4 o4Var5 = this.f30153g;
                                                                                R(o4Var5);
                                                                                strD = o4Var5.D((com.google.android.gms.internal.measurement.D1) b1W.s());
                                                                            } else {
                                                                                strD = null;
                                                                            }
                                                                            R(this.f30153g);
                                                                            byte[] bArrI4 = ((com.google.android.gms.internal.measurement.D1) b1W.s()).i();
                                                                            c3119c4 = this.f30156j;
                                                                            C2708h6.b();
                                                                            if (c3119c4.f30193a.z().B(strZ, C3155j1.f30072w0)) {
                                                                                Q1 q11 = c3119c4.f29868b.f30147a;
                                                                                R(q11);
                                                                                strW = q11.w(strZ);
                                                                                if (TextUtils.isEmpty(strW)) {
                                                                                    Uri uri2 = Uri.parse((String) C3155j1.f30061r.a(null));
                                                                                    Uri.Builder builderBuildUpon2 = uri2.buildUpon();
                                                                                    builderBuildUpon2.authority(strW + "." + uri2.getAuthority());
                                                                                    string2 = builderBuildUpon2.build().toString();
                                                                                } else {
                                                                                    string2 = (String) C3155j1.f30061r.a(null);
                                                                                }
                                                                            } else {
                                                                                string2 = (String) C3155j1.f30061r.a(null);
                                                                            }
                                                                            URL url2 = new URL(string2);
                                                                            C2608m.a(!arrayList.isEmpty());
                                                                            if (this.f30170x != null) {
                                                                                b().r().a("Set uploading progress before finishing the previous upload");
                                                                            } else {
                                                                                this.f30170x = new ArrayList(arrayList);
                                                                            }
                                                                            this.f30155i.f29640h.b(jA);
                                                                            b().v().d("Uploading data. app, uncompressed size, data", size > 0 ? b1W.w(0).P1() : "?", Integer.valueOf(bArrI4.length), strD);
                                                                            this.f30166t = i10;
                                                                            C3229y1 c3229y3 = this.f30148b;
                                                                            R(c3229y3);
                                                                            C3131e4 c3131e5 = new C3131e4(this, strZ);
                                                                            c3229y3.h();
                                                                            c3229y3.i();
                                                                            C2608m.l(url2);
                                                                            C2608m.l(bArrI4);
                                                                            C2608m.l(c3131e5);
                                                                            c3229y3.f30193a.a().y(new RunnableC3219w1(c3229y3, strZ, url2, bArrI4, null, c3131e5));
                                                                        }
                                                                        this.f30167u = false;
                                                                        K();
                                                                    }
                                                                } catch (IOException e20) {
                                                                    e = e20;
                                                                    i10 = i15;
                                                                }
                                                                try {
                                                                    if (cursor5.moveToNext()) {
                                                                        break;
                                                                        break;
                                                                    } else {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    i15 = i10;
                                                                    cursorQuery = cursor5;
                                                                    i16 = 0;
                                                                } catch (SQLiteException e21) {
                                                                    e = e21;
                                                                    cursor4 = cursor5;
                                                                    c3163l.f30193a.b().r().c("Error querying bundles. appId", C3199s1.z(strZ), e);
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
                                                            i10 = 1;
                                                        }
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                        cursor5 = cursorQuery;
                                                    }
                                                } catch (SQLiteException e22) {
                                                    e = e22;
                                                    i10 = 1;
                                                }
                                                if (!listSubList.isEmpty()) {
                                                    if (V(strZ).i(EnumC1795a.AD_STORAGE)) {
                                                        it = listSubList.iterator();
                                                        while (true) {
                                                            if (!it.hasNext()) {
                                                                strF = null;
                                                                break;
                                                            }
                                                            f11 = (com.google.android.gms.internal.measurement.F1) ((Pair) it.next()).first;
                                                            if (!f11.F().isEmpty()) {
                                                                strF = f11.F();
                                                                break;
                                                            }
                                                        }
                                                        if (strF != null) {
                                                            while (i13 < listSubList.size()) {
                                                                f10 = (com.google.android.gms.internal.measurement.F1) ((Pair) listSubList.get(i13)).first;
                                                                if (f10.F().isEmpty()) {
                                                                    listSubList = listSubList.subList(0, i13);
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                    }
                                                    b1W = com.google.android.gms.internal.measurement.D1.w();
                                                    size = listSubList.size();
                                                    arrayList = new ArrayList(listSubList.size());
                                                    if (U().C(strZ)) {
                                                        i11 = 0;
                                                    } else {
                                                        i11 = 0;
                                                    }
                                                    zI = V(strZ).i(EnumC1795a.AD_STORAGE);
                                                    zI2 = V(strZ).i(EnumC1795a.ANALYTICS_STORAGE);
                                                    n6.b();
                                                    zB = U().B(null, C3155j1.f29992A0);
                                                    while (i12 < size) {
                                                        e10 = (com.google.android.gms.internal.measurement.E1) ((com.google.android.gms.internal.measurement.F1) ((Pair) listSubList.get(i12)).first).t();
                                                        arrayList.add((Long) ((Pair) listSubList.get(i12)).second);
                                                        U().q();
                                                        e10.o0(68000L);
                                                        e10.n0(jA);
                                                        this.f30158l.d();
                                                        e10.j0(false);
                                                        if (i11 == 0) {
                                                            e10.M0();
                                                        }
                                                        if (!zI) {
                                                            e10.T0();
                                                            e10.P0();
                                                        }
                                                        if (!zI2) {
                                                            e10.J0();
                                                        }
                                                        h(strZ, e10);
                                                        if (!zB) {
                                                            e10.U0();
                                                        }
                                                        if (U().B(strZ, C3155j1.f30022V)) {
                                                            byte[] bArrI5 = ((com.google.android.gms.internal.measurement.F1) e10.s()).i();
                                                            o4 o4Var6 = this.f30153g;
                                                            R(o4Var6);
                                                            e10.F(o4Var6.x(bArrI5));
                                                        }
                                                        b1W.v(e10);
                                                    }
                                                    if (Log.isLoggable(b().C(), 2)) {
                                                        o4 o4Var7 = this.f30153g;
                                                        R(o4Var7);
                                                        strD = o4Var7.D((com.google.android.gms.internal.measurement.D1) b1W.s());
                                                    } else {
                                                        strD = null;
                                                    }
                                                    R(this.f30153g);
                                                    byte[] bArrI6 = ((com.google.android.gms.internal.measurement.D1) b1W.s()).i();
                                                    c3119c4 = this.f30156j;
                                                    C2708h6.b();
                                                    if (c3119c4.f30193a.z().B(strZ, C3155j1.f30072w0)) {
                                                        Q1 q12 = c3119c4.f29868b.f30147a;
                                                        R(q12);
                                                        strW = q12.w(strZ);
                                                        if (TextUtils.isEmpty(strW)) {
                                                            Uri uri3 = Uri.parse((String) C3155j1.f30061r.a(null));
                                                            Uri.Builder builderBuildUpon3 = uri3.buildUpon();
                                                            builderBuildUpon3.authority(strW + "." + uri3.getAuthority());
                                                            string2 = builderBuildUpon3.build().toString();
                                                        } else {
                                                            string2 = (String) C3155j1.f30061r.a(null);
                                                        }
                                                    } else {
                                                        string2 = (String) C3155j1.f30061r.a(null);
                                                    }
                                                    URL url3 = new URL(string2);
                                                    C2608m.a(!arrayList.isEmpty());
                                                    if (this.f30170x != null) {
                                                        b().r().a("Set uploading progress before finishing the previous upload");
                                                    } else {
                                                        this.f30170x = new ArrayList(arrayList);
                                                    }
                                                    this.f30155i.f29640h.b(jA);
                                                    b().v().d("Uploading data. app, uncompressed size, data", size > 0 ? b1W.w(0).P1() : "?", Integer.valueOf(bArrI6.length), strD);
                                                    this.f30166t = i10;
                                                    C3229y1 c3229y4 = this.f30148b;
                                                    R(c3229y4);
                                                    C3131e4 c3131e6 = new C3131e4(this, strZ);
                                                    c3229y4.h();
                                                    c3229y4.i();
                                                    C2608m.l(url3);
                                                    C2608m.l(bArrI6);
                                                    C2608m.l(c3131e6);
                                                    c3229y4.f30193a.a().y(new RunnableC3219w1(c3229y4, strZ, url3, bArrI6, null, c3131e6));
                                                }
                                                this.f30167u = false;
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
                                    } catch (SQLiteException e23) {
                                        e = e23;
                                        cursorRawQuery2 = null;
                                    } catch (Throwable th7) {
                                        th = th7;
                                        if (cursor6 != null) {
                                            cursor6.close();
                                        }
                                        throw th;
                                    }
                                    cursorRawQuery2.close();
                                    this.f30172z = j11;
                                }
                                iO = U().o(strZ, C3155j1.f30041h);
                                iMax = Math.max(0, U().o(strZ, C3155j1.f30043i));
                                c3163l = this.f30149c;
                                R(c3163l);
                                c3163l.h();
                                c3163l.i();
                                if (iO > 0) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                C2608m.a(z11);
                                if (iMax > 0) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                C2608m.a(z12);
                                C2608m.f(strZ);
                                try {
                                    cursorQuery = c3163l.P().query("queue", new String[]{"rowid", Guest.DATA, "retry_count"}, "app_id=?", new String[]{strZ}, null, null, "rowid", String.valueOf(iO));
                                    if (cursorQuery.moveToFirst()) {
                                        listSubList = Collections.EMPTY_LIST;
                                        cursorQuery.close();
                                        i10 = 1;
                                    } else {
                                        arrayList2 = new ArrayList();
                                        length = 0;
                                        while (true) {
                                            j10 = cursorQuery.getLong(i16);
                                            byte[] blob2 = cursorQuery.getBlob(i15);
                                            i10 = i15;
                                            o4 o4Var8 = c3163l.f29868b.f30153g;
                                            R(o4Var8);
                                            ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(blob2);
                                            gZIPInputStream = new GZIPInputStream(byteArrayInputStream2);
                                            byteArrayOutputStream = new ByteArrayOutputStream();
                                            bArr = new byte[1024];
                                            while (true) {
                                                i14 = gZIPInputStream.read(bArr);
                                                if (i14 <= 0) {
                                                    break;
                                                    break;
                                                } else {
                                                    cursor5 = cursorQuery;
                                                    byteArrayOutputStream.write(bArr, 0, i14);
                                                    cursorQuery = cursor5;
                                                }
                                                try {
                                                    o4Var8.f30193a.b().r().b("Failed to ungzip content", e);
                                                    throw e;
                                                } catch (IOException e24) {
                                                    e = e24;
                                                    c3163l.f30193a.b().r().c("Failed to unzip queued bundle. appId", C3199s1.z(strZ), e);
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
                                                        if (V(strZ).i(EnumC1795a.AD_STORAGE)) {
                                                            it = listSubList.iterator();
                                                            while (true) {
                                                                if (!it.hasNext()) {
                                                                    strF = null;
                                                                    break;
                                                                }
                                                                f11 = (com.google.android.gms.internal.measurement.F1) ((Pair) it.next()).first;
                                                                if (!f11.F().isEmpty()) {
                                                                    strF = f11.F();
                                                                    break;
                                                                }
                                                            }
                                                            if (strF != null) {
                                                                while (i13 < listSubList.size()) {
                                                                    f10 = (com.google.android.gms.internal.measurement.F1) ((Pair) listSubList.get(i13)).first;
                                                                    if (f10.F().isEmpty()) {
                                                                        listSubList = listSubList.subList(0, i13);
                                                                        break;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        b1W = com.google.android.gms.internal.measurement.D1.w();
                                                        size = listSubList.size();
                                                        arrayList = new ArrayList(listSubList.size());
                                                        if (U().C(strZ)) {
                                                            i11 = 0;
                                                        } else {
                                                            i11 = 0;
                                                        }
                                                        zI = V(strZ).i(EnumC1795a.AD_STORAGE);
                                                        zI2 = V(strZ).i(EnumC1795a.ANALYTICS_STORAGE);
                                                        n6.b();
                                                        zB = U().B(null, C3155j1.f29992A0);
                                                        while (i12 < size) {
                                                            e10 = (com.google.android.gms.internal.measurement.E1) ((com.google.android.gms.internal.measurement.F1) ((Pair) listSubList.get(i12)).first).t();
                                                            arrayList.add((Long) ((Pair) listSubList.get(i12)).second);
                                                            U().q();
                                                            e10.o0(68000L);
                                                            e10.n0(jA);
                                                            this.f30158l.d();
                                                            e10.j0(false);
                                                            if (i11 == 0) {
                                                                e10.M0();
                                                            }
                                                            if (!zI) {
                                                                e10.T0();
                                                                e10.P0();
                                                            }
                                                            if (!zI2) {
                                                                e10.J0();
                                                            }
                                                            h(strZ, e10);
                                                            if (!zB) {
                                                                e10.U0();
                                                            }
                                                            if (U().B(strZ, C3155j1.f30022V)) {
                                                                byte[] bArrI7 = ((com.google.android.gms.internal.measurement.F1) e10.s()).i();
                                                                o4 o4Var9 = this.f30153g;
                                                                R(o4Var9);
                                                                e10.F(o4Var9.x(bArrI7));
                                                            }
                                                            b1W.v(e10);
                                                        }
                                                        if (Log.isLoggable(b().C(), 2)) {
                                                            o4 o4Var10 = this.f30153g;
                                                            R(o4Var10);
                                                            strD = o4Var10.D((com.google.android.gms.internal.measurement.D1) b1W.s());
                                                        } else {
                                                            strD = null;
                                                        }
                                                        R(this.f30153g);
                                                        byte[] bArrI8 = ((com.google.android.gms.internal.measurement.D1) b1W.s()).i();
                                                        c3119c4 = this.f30156j;
                                                        C2708h6.b();
                                                        if (c3119c4.f30193a.z().B(strZ, C3155j1.f30072w0)) {
                                                            Q1 q13 = c3119c4.f29868b.f30147a;
                                                            R(q13);
                                                            strW = q13.w(strZ);
                                                            if (TextUtils.isEmpty(strW)) {
                                                                Uri uri4 = Uri.parse((String) C3155j1.f30061r.a(null));
                                                                Uri.Builder builderBuildUpon4 = uri4.buildUpon();
                                                                builderBuildUpon4.authority(strW + "." + uri4.getAuthority());
                                                                string2 = builderBuildUpon4.build().toString();
                                                            } else {
                                                                string2 = (String) C3155j1.f30061r.a(null);
                                                            }
                                                        } else {
                                                            string2 = (String) C3155j1.f30061r.a(null);
                                                        }
                                                        URL url4 = new URL(string2);
                                                        C2608m.a(!arrayList.isEmpty());
                                                        if (this.f30170x != null) {
                                                            b().r().a("Set uploading progress before finishing the previous upload");
                                                        } else {
                                                            this.f30170x = new ArrayList(arrayList);
                                                        }
                                                        this.f30155i.f29640h.b(jA);
                                                        b().v().d("Uploading data. app, uncompressed size, data", size > 0 ? b1W.w(0).P1() : "?", Integer.valueOf(bArrI8.length), strD);
                                                        this.f30166t = i10;
                                                        C3229y1 c3229y5 = this.f30148b;
                                                        R(c3229y5);
                                                        C3131e4 c3131e7 = new C3131e4(this, strZ);
                                                        c3229y5.h();
                                                        c3229y5.i();
                                                        C2608m.l(url4);
                                                        C2608m.l(bArrI8);
                                                        C2608m.l(c3131e7);
                                                        c3229y5.f30193a.a().y(new RunnableC3219w1(c3229y5, strZ, url4, bArrI8, null, c3131e7));
                                                    }
                                                    this.f30167u = false;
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
                                            e11 = (com.google.android.gms.internal.measurement.E1) o4.C(com.google.android.gms.internal.measurement.F1.L1(), byteArray);
                                            if (!cursorQuery.isNull(2)) {
                                                e11.i0(cursorQuery.getInt(2));
                                            }
                                            length += byteArray.length;
                                            arrayList2.add(Pair.create((com.google.android.gms.internal.measurement.F1) e11.s(), Long.valueOf(j10)));
                                            cursor5 = cursorQuery;
                                            if (cursor5.moveToNext() || length > iMax) {
                                                break;
                                                break;
                                            } else {
                                                i15 = i10;
                                                cursorQuery = cursor5;
                                                i16 = 0;
                                            }
                                        }
                                        cursor5.close();
                                        listSubList = arrayList2;
                                    }
                                } catch (SQLiteException e25) {
                                    e = e25;
                                    i10 = 1;
                                    cursor4 = null;
                                } catch (Throwable th8) {
                                    th = th8;
                                    cursor3 = null;
                                }
                                if (!listSubList.isEmpty()) {
                                    if (V(strZ).i(EnumC1795a.AD_STORAGE)) {
                                        it = listSubList.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                strF = null;
                                                break;
                                            }
                                            f11 = (com.google.android.gms.internal.measurement.F1) ((Pair) it.next()).first;
                                            if (!f11.F().isEmpty()) {
                                                strF = f11.F();
                                                break;
                                            }
                                        }
                                        if (strF != null) {
                                            while (i13 < listSubList.size()) {
                                                f10 = (com.google.android.gms.internal.measurement.F1) ((Pair) listSubList.get(i13)).first;
                                                if (f10.F().isEmpty() && !f10.F().equals(strF)) {
                                                    listSubList = listSubList.subList(0, i13);
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                    b1W = com.google.android.gms.internal.measurement.D1.w();
                                    size = listSubList.size();
                                    arrayList = new ArrayList(listSubList.size());
                                    if (U().C(strZ) || !V(strZ).i(EnumC1795a.AD_STORAGE)) {
                                        i11 = 0;
                                    } else {
                                        i11 = i10;
                                    }
                                    zI = V(strZ).i(EnumC1795a.AD_STORAGE);
                                    zI2 = V(strZ).i(EnumC1795a.ANALYTICS_STORAGE);
                                    n6.b();
                                    zB = U().B(null, C3155j1.f29992A0);
                                    while (i12 < size) {
                                        e10 = (com.google.android.gms.internal.measurement.E1) ((com.google.android.gms.internal.measurement.F1) ((Pair) listSubList.get(i12)).first).t();
                                        arrayList.add((Long) ((Pair) listSubList.get(i12)).second);
                                        U().q();
                                        e10.o0(68000L);
                                        e10.n0(jA);
                                        this.f30158l.d();
                                        e10.j0(false);
                                        if (i11 == 0) {
                                            e10.M0();
                                        }
                                        if (!zI) {
                                            e10.T0();
                                            e10.P0();
                                        }
                                        if (!zI2) {
                                            e10.J0();
                                        }
                                        h(strZ, e10);
                                        if (!zB) {
                                            e10.U0();
                                        }
                                        if (U().B(strZ, C3155j1.f30022V)) {
                                            byte[] bArrI9 = ((com.google.android.gms.internal.measurement.F1) e10.s()).i();
                                            o4 o4Var11 = this.f30153g;
                                            R(o4Var11);
                                            e10.F(o4Var11.x(bArrI9));
                                        }
                                        b1W.v(e10);
                                    }
                                    if (Log.isLoggable(b().C(), 2)) {
                                        o4 o4Var12 = this.f30153g;
                                        R(o4Var12);
                                        strD = o4Var12.D((com.google.android.gms.internal.measurement.D1) b1W.s());
                                    } else {
                                        strD = null;
                                    }
                                    R(this.f30153g);
                                    byte[] bArrI10 = ((com.google.android.gms.internal.measurement.D1) b1W.s()).i();
                                    c3119c4 = this.f30156j;
                                    C2708h6.b();
                                    if (c3119c4.f30193a.z().B(strZ, C3155j1.f30072w0)) {
                                        Q1 q14 = c3119c4.f29868b.f30147a;
                                        R(q14);
                                        strW = q14.w(strZ);
                                        if (TextUtils.isEmpty(strW)) {
                                            Uri uri5 = Uri.parse((String) C3155j1.f30061r.a(null));
                                            Uri.Builder builderBuildUpon5 = uri5.buildUpon();
                                            builderBuildUpon5.authority(strW + "." + uri5.getAuthority());
                                            string2 = builderBuildUpon5.build().toString();
                                        } else {
                                            string2 = (String) C3155j1.f30061r.a(null);
                                        }
                                    } else {
                                        string2 = (String) C3155j1.f30061r.a(null);
                                    }
                                    URL url5 = new URL(string2);
                                    C2608m.a(!arrayList.isEmpty());
                                    if (this.f30170x != null) {
                                        b().r().a("Set uploading progress before finishing the previous upload");
                                    } else {
                                        this.f30170x = new ArrayList(arrayList);
                                    }
                                    this.f30155i.f29640h.b(jA);
                                    b().v().d("Uploading data. app, uncompressed size, data", size > 0 ? b1W.w(0).P1() : "?", Integer.valueOf(bArrI10.length), strD);
                                    this.f30166t = i10;
                                    C3229y1 c3229y6 = this.f30148b;
                                    R(c3229y6);
                                    C3131e4 c3131e8 = new C3131e4(this, strZ);
                                    c3229y6.h();
                                    c3229y6.i();
                                    C2608m.l(url5);
                                    C2608m.l(bArrI10);
                                    C2608m.l(c3131e8);
                                    c3229y6.f30193a.a().y(new RunnableC3219w1(c3229y6, strZ, url5, bArrI10, null, c3131e8));
                                }
                            }
                            this.f30167u = false;
                        } else {
                            b().v().a("Network not connected, ignoring upload request");
                            M();
                            this.f30167u = false;
                        }
                    }
                }
                K();
            } catch (Throwable th9) {
                th = th9;
                z10 = false;
                this.f30167u = z10;
                K();
                throw th;
            }
        } catch (Throwable th10) {
            th = th10;
            z10 = false;
            this.f30167u = z10;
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
    final void D(C3212v c3212v, y4 y4Var) {
        String strC0;
        long jLongValue;
        String upperCase;
        String strConcat;
        r4 r4VarX;
        String str;
        C3163l c3163l;
        r4 r4Var;
        Object obj;
        C3163l c3163l2;
        Object obj2;
        double dDoubleValue;
        long length;
        int i10;
        long jDelete;
        C3188q c3188q;
        r rVar;
        ArrayList arrayList;
        int i11;
        C2608m.l(y4Var);
        C2608m.f(y4Var.f30392a);
        long jNanoTime = System.nanoTime();
        a().h();
        g();
        String str2 = y4Var.f30392a;
        R(this.f30153g);
        if (!o4.m(c3212v, y4Var)) {
            return;
        }
        if (!y4Var.f30399h) {
            S(y4Var);
            return;
        }
        Q1 q10 = this.f30147a;
        R(q10);
        if (q10.F(str2, c3212v.f30335a)) {
            b().w().c("Dropping blocked event. appId", C3199s1.z(str2), this.f30158l.D().d(c3212v.f30335a));
            Q1 q11 = this.f30147a;
            R(q11);
            if (!q11.D(str2)) {
                Q1 q12 = this.f30147a;
                R(q12);
                if (!q12.G(str2)) {
                    if ("_err".equals(c3212v.f30335a)) {
                        return;
                    }
                    h0().B(this.f30146E, str2, 11, "_ev", c3212v.f30335a, 0);
                    return;
                }
            }
            C3163l c3163l3 = this.f30149c;
            R(c3163l3);
            C3195r2 c3195r2R = c3163l3.R(str2);
            if (c3195r2R != null) {
                long jAbs = Math.abs(c().a() - Math.max(c3195r2R.V(), c3195r2R.M()));
                U();
                if (jAbs > ((Long) C3155j1.f29991A.a(null)).longValue()) {
                    b().q().a("Fetching config for blocked app");
                    i(c3195r2R);
                    return;
                }
                return;
            }
            return;
        }
        C3204t1 c3204t1B = C3204t1.b(c3212v);
        h0().A(c3204t1B, U().n(str2));
        C3212v c3212vA = c3204t1B.a();
        if (Log.isLoggable(b().C(), 2)) {
            b().v().b("Logging event", this.f30158l.D().c(c3212vA));
        }
        C3163l c3163l4 = this.f30149c;
        R(c3163l4);
        c3163l4.e0();
        try {
            S(y4Var);
            boolean z10 = "ecommerce_purchase".equals(c3212vA.f30335a) || "purchase".equals(c3212vA.f30335a) || "refund".equals(c3212vA.f30335a);
            if ("_iap".equals(c3212vA.f30335a)) {
                strC0 = c3212vA.f30336b.c0("currency");
                if (z10) {
                    dDoubleValue = c3212vA.f30336b.Z("value").doubleValue() * 1000000.0d;
                    if (dDoubleValue == 0.0d) {
                        dDoubleValue = c3212vA.f30336b.a0("value").longValue() * 1000000.0d;
                    }
                    if (dDoubleValue <= 9.223372036854776E18d || dDoubleValue < -9.223372036854776E18d) {
                        b().w().c("Data lost. Currency value is too big. appId", C3199s1.z(str2), Double.valueOf(dDoubleValue));
                        C3163l c3163l5 = this.f30149c;
                        R(c3163l5);
                        c3163l5.o();
                        C3163l c3163l6 = this.f30149c;
                        R(c3163l6);
                        c3163l6.f0();
                        return;
                    }
                    jLongValue = Math.round(dDoubleValue);
                    if ("refund".equals(c3212vA.f30335a)) {
                        jLongValue = -jLongValue;
                    }
                } else {
                    jNanoTime = jNanoTime;
                    jLongValue = c3212vA.f30336b.a0("value").longValue();
                }
                if (TextUtils.isEmpty(strC0)) {
                    str = "_err";
                    obj = null;
                } else {
                    upperCase = strC0.toUpperCase(Locale.US);
                    if (upperCase.matches("[A-Z]{3}")) {
                        strConcat = "_ltv_".concat(upperCase);
                        C3163l c3163l7 = this.f30149c;
                        R(c3163l7);
                        r4VarX = c3163l7.X(str2, strConcat);
                        if (r4VarX != null) {
                            obj2 = r4VarX.f30283e;
                            if (obj2 instanceof Long) {
                                long jLongValue2 = ((Long) obj2).longValue();
                                String str3 = c3212vA.f30337c;
                                long jA = c().a();
                                Long lValueOf = Long.valueOf(jLongValue2 + jLongValue);
                                str = "_err";
                                r4Var = new r4(str2, str3, strConcat, jA, lValueOf);
                                str2 = str2;
                                obj = null;
                            } else {
                                long j10 = jLongValue;
                                str = "_err";
                                c3163l = this.f30149c;
                                R(c3163l);
                                int iO = U().o(str2, C3155j1.f30001F) - 1;
                                C2608m.f(str2);
                                c3163l.h();
                                c3163l.i();
                                try {
                                    c3163l.P().execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '_ltv_%' order by set_timestamp desc limit ?,10);", new String[]{str2, str2, String.valueOf(iO)});
                                } catch (SQLiteException e10) {
                                    c3163l.f30193a.b().r().c("Error pruning currencies. appId", C3199s1.z(str2), e10);
                                }
                                obj = null;
                                r4Var = new r4(str2, c3212vA.f30337c, strConcat, c().a(), Long.valueOf(j10));
                                str2 = str2;
                            }
                            c3163l2 = this.f30149c;
                            R(c3163l2);
                            if (!c3163l2.x(r4Var)) {
                                b().r().d("Too many unique user properties are set. Ignoring user property. appId", C3199s1.z(str2), this.f30158l.D().f(r4Var.f30281c), r4Var.f30283e);
                                h0().B(this.f30146E, str2, 9, null, null, 0);
                            }
                        } else {
                            long j11 = jLongValue;
                            str = "_err";
                            c3163l = this.f30149c;
                            R(c3163l);
                            int iO2 = U().o(str2, C3155j1.f30001F) - 1;
                            C2608m.f(str2);
                            c3163l.h();
                            c3163l.i();
                            c3163l.P().execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '_ltv_%' order by set_timestamp desc limit ?,10);", new String[]{str2, str2, String.valueOf(iO2)});
                            obj = null;
                            r4Var = new r4(str2, c3212vA.f30337c, strConcat, c().a(), Long.valueOf(j11));
                            str2 = str2;
                            c3163l2 = this.f30149c;
                            R(c3163l2);
                            if (!c3163l2.x(r4Var)) {
                                b().r().d("Too many unique user properties are set. Ignoring user property. appId", C3199s1.z(str2), this.f30158l.D().f(r4Var.f30281c), r4Var.f30283e);
                                h0().B(this.f30146E, str2, 9, null, null, 0);
                            }
                        }
                    } else {
                        str = "_err";
                        obj = null;
                    }
                }
            } else {
                if (z10) {
                    z10 = true;
                    strC0 = c3212vA.f30336b.c0("currency");
                    if (z10) {
                        dDoubleValue = c3212vA.f30336b.Z("value").doubleValue() * 1000000.0d;
                        if (dDoubleValue == 0.0d) {
                            dDoubleValue = c3212vA.f30336b.a0("value").longValue() * 1000000.0d;
                        }
                        if (dDoubleValue <= 9.223372036854776E18d) {
                        }
                        b().w().c("Data lost. Currency value is too big. appId", C3199s1.z(str2), Double.valueOf(dDoubleValue));
                        C3163l c3163l8 = this.f30149c;
                        R(c3163l8);
                        c3163l8.o();
                        C3163l c3163l9 = this.f30149c;
                        R(c3163l9);
                        c3163l9.f0();
                        return;
                    }
                    jNanoTime = jNanoTime;
                    jLongValue = c3212vA.f30336b.a0("value").longValue();
                    if (TextUtils.isEmpty(strC0)) {
                        upperCase = strC0.toUpperCase(Locale.US);
                        if (upperCase.matches("[A-Z]{3}")) {
                            strConcat = "_ltv_".concat(upperCase);
                            C3163l c3163l10 = this.f30149c;
                            R(c3163l10);
                            r4VarX = c3163l10.X(str2, strConcat);
                            if (r4VarX != null) {
                                obj2 = r4VarX.f30283e;
                                if (obj2 instanceof Long) {
                                    long j12 = jLongValue;
                                    str = "_err";
                                    c3163l = this.f30149c;
                                    R(c3163l);
                                    int iO3 = U().o(str2, C3155j1.f30001F) - 1;
                                    C2608m.f(str2);
                                    c3163l.h();
                                    c3163l.i();
                                    c3163l.P().execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '_ltv_%' order by set_timestamp desc limit ?,10);", new String[]{str2, str2, String.valueOf(iO3)});
                                    obj = null;
                                    r4Var = new r4(str2, c3212vA.f30337c, strConcat, c().a(), Long.valueOf(j12));
                                    str2 = str2;
                                } else {
                                    long jLongValue3 = ((Long) obj2).longValue();
                                    String str4 = c3212vA.f30337c;
                                    long jA2 = c().a();
                                    Long lValueOf2 = Long.valueOf(jLongValue3 + jLongValue);
                                    str = "_err";
                                    r4Var = new r4(str2, str4, strConcat, jA2, lValueOf2);
                                    str2 = str2;
                                    obj = null;
                                }
                                c3163l2 = this.f30149c;
                                R(c3163l2);
                                if (!c3163l2.x(r4Var)) {
                                    b().r().d("Too many unique user properties are set. Ignoring user property. appId", C3199s1.z(str2), this.f30158l.D().f(r4Var.f30281c), r4Var.f30283e);
                                    h0().B(this.f30146E, str2, 9, null, null, 0);
                                }
                            } else {
                                long j13 = jLongValue;
                                str = "_err";
                                c3163l = this.f30149c;
                                R(c3163l);
                                int iO4 = U().o(str2, C3155j1.f30001F) - 1;
                                C2608m.f(str2);
                                c3163l.h();
                                c3163l.i();
                                c3163l.P().execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '_ltv_%' order by set_timestamp desc limit ?,10);", new String[]{str2, str2, String.valueOf(iO4)});
                                obj = null;
                                r4Var = new r4(str2, c3212vA.f30337c, strConcat, c().a(), Long.valueOf(j13));
                                str2 = str2;
                                c3163l2 = this.f30149c;
                                R(c3163l2);
                                if (!c3163l2.x(r4Var)) {
                                    b().r().d("Too many unique user properties are set. Ignoring user property. appId", C3199s1.z(str2), this.f30158l.D().f(r4Var.f30281c), r4Var.f30283e);
                                    h0().B(this.f30146E, str2, 9, null, null, 0);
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
            boolean zX = t4.X(c3212vA.f30335a);
            boolean zEquals = str.equals(c3212vA.f30335a);
            h0();
            C3202t c3202t = c3212vA.f30336b;
            if (c3202t == null) {
                length = 0;
            } else {
                C3197s c3197s = new C3197s(c3202t);
                length = 0;
                while (c3197s.hasNext()) {
                    Object objB0 = c3202t.b0(c3197s.next());
                    if (objB0 instanceof Parcelable[]) {
                        length += (long) ((Parcelable[]) objB0).length;
                    }
                }
            }
            long j14 = length + 1;
            C3163l c3163l11 = this.f30149c;
            R(c3163l11);
            String str5 = str2;
            C3153j c3153jU = c3163l11.U(F(), str5, j14, true, zX, false, zEquals, false);
            long j15 = c3153jU.f29986b;
            U();
            long jIntValue = j15 - ((long) ((Integer) C3155j1.f30049l.a(obj)).intValue());
            if (jIntValue > 0) {
                if (jIntValue % 1000 == 1) {
                    b().r().c("Data loss. Too many events logged. appId, count", C3199s1.z(str5), Long.valueOf(c3153jU.f29986b));
                }
                C3163l c3163l12 = this.f30149c;
                R(c3163l12);
                c3163l12.o();
                C3163l c3163l13 = this.f30149c;
                R(c3163l13);
                c3163l13.f0();
                return;
            }
            if (zX) {
                long j16 = c3153jU.f29985a;
                U();
                long jIntValue2 = j16 - ((long) ((Integer) C3155j1.f30053n.a(obj)).intValue());
                if (jIntValue2 > 0) {
                    if (jIntValue2 % 1000 == 1) {
                        b().r().c("Data loss. Too many public events logged. appId, count", C3199s1.z(str5), Long.valueOf(c3153jU.f29985a));
                    }
                    h0().B(this.f30146E, str5, 16, "_ev", c3212vA.f30335a, 0);
                    C3163l c3163l14 = this.f30149c;
                    R(c3163l14);
                    c3163l14.o();
                    C3163l c3163l15 = this.f30149c;
                    R(c3163l15);
                    c3163l15.f0();
                    return;
                }
            }
            if (zEquals) {
                long jMax = c3153jU.f29988d - ((long) Math.max(0, Math.min(1000000, U().o(y4Var.f30392a, C3155j1.f30051m))));
                if (jMax > 0) {
                    if (jMax == 1) {
                        b().r().c("Too many error events logged. appId, count", C3199s1.z(str5), Long.valueOf(c3153jU.f29988d));
                    }
                    C3163l c3163l16 = this.f30149c;
                    R(c3163l16);
                    c3163l16.o();
                    C3163l c3163l17 = this.f30149c;
                    R(c3163l17);
                    c3163l17.f0();
                    return;
                }
            }
            Bundle bundleY = c3212vA.f30336b.Y();
            h0().C(bundleY, "_o", c3212vA.f30337c);
            if (h0().T(str5)) {
                h0().C(bundleY, "_dbg", 1L);
                h0().C(bundleY, "_r", 1L);
            }
            if ("_s".equals(c3212vA.f30335a)) {
                C3163l c3163l18 = this.f30149c;
                R(c3163l18);
                r4 r4VarX2 = c3163l18.X(y4Var.f30392a, "_sno");
                if (r4VarX2 != null && (r4VarX2.f30283e instanceof Long)) {
                    h0().C(bundleY, "_sno", r4VarX2.f30283e);
                }
            }
            C3163l c3163l19 = this.f30149c;
            R(c3163l19);
            C2608m.f(str5);
            c3163l19.h();
            c3163l19.i();
            try {
                SQLiteDatabase sQLiteDatabaseP = c3163l19.P();
                int iMin = Math.min(1000000, c3163l19.f30193a.z().o(str5, C3155j1.f30059q));
                i10 = 0;
                try {
                    jDelete = sQLiteDatabaseP.delete("raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str5, String.valueOf(Math.max(0, iMin))});
                } catch (SQLiteException e11) {
                    e = e11;
                    c3163l19.f30193a.b().r().c("Error deleting over the limit events. appId", C3199s1.z(str5), e);
                    jDelete = 0;
                }
            } catch (SQLiteException e12) {
                e = e12;
                i10 = 0;
            }
            if (jDelete > 0) {
                b().w().c("Data lost. Too many events stored on disk, deleted. appId", C3199s1.z(str5), Long.valueOf(jDelete));
            }
            int i12 = i10;
            C3188q c3188q2 = new C3188q(this.f30158l, c3212vA.f30337c, str5, c3212vA.f30335a, c3212vA.f30338d, 0L, bundleY);
            C3163l c3163l20 = this.f30149c;
            R(c3163l20);
            r rVarV = c3163l20.V(str5, c3188q2.f30220b);
            if (rVarV == null) {
                C3163l c3163l21 = this.f30149c;
                R(c3163l21);
                if (c3163l21.O(str5) >= U().l(str5) && zX) {
                    b().r().d("Too many event names used, ignoring event. appId, name, supported count", C3199s1.z(str5), this.f30158l.D().d(c3188q2.f30220b), Integer.valueOf(U().l(str5)));
                    h0().B(this.f30146E, str5, 8, null, null, 0);
                    C3163l c3163l22 = this.f30149c;
                    R(c3163l22);
                    c3163l22.f0();
                    return;
                }
                rVar = new r(str5, c3188q2.f30220b, 0L, 0L, 0L, c3188q2.f30222d, 0L, null, null, null, null);
                c3188q = c3188q2;
            } else {
                C3188q c3188qA = c3188q2.a(this.f30158l, rVarV.f30236f);
                r rVarC = rVarV.c(c3188qA.f30222d);
                c3188q = c3188qA;
                rVar = rVarC;
            }
            C3163l c3163l23 = this.f30149c;
            R(c3163l23);
            c3163l23.q(rVar);
            a().h();
            g();
            C2608m.l(c3188q);
            C2608m.l(y4Var);
            C2608m.f(c3188q.f30219a);
            C2608m.a(c3188q.f30219a.equals(y4Var.f30392a));
            com.google.android.gms.internal.measurement.E1 e1L1 = com.google.android.gms.internal.measurement.F1.L1();
            e1L1.g0(1);
            e1L1.b0("android");
            if (!TextUtils.isEmpty(y4Var.f30392a)) {
                e1L1.y(y4Var.f30392a);
            }
            if (!TextUtils.isEmpty(y4Var.f30395d)) {
                e1L1.A(y4Var.f30395d);
            }
            if (!TextUtils.isEmpty(y4Var.f30394c)) {
                e1L1.B(y4Var.f30394c);
            }
            n6.b();
            if (U().B(null, C3155j1.f29992A0) && !TextUtils.isEmpty(y4Var.f30415x)) {
                e1L1.k0(y4Var.f30415x);
            }
            long j17 = y4Var.f30401j;
            if (j17 != -2147483648L) {
                e1L1.C((int) j17);
            }
            e1L1.X(y4Var.f30396e);
            if (!TextUtils.isEmpty(y4Var.f30393b)) {
                e1L1.W(y4Var.f30393b);
            }
            e1L1.J(V((String) C2608m.l(y4Var.f30392a)).c(C1796b.b(y4Var.f30413v)).h());
            if (e1L1.t0().isEmpty() && !TextUtils.isEmpty(y4Var.f30408q)) {
                e1L1.x(y4Var.f30408q);
            }
            long j18 = y4Var.f30397f;
            if (j18 != 0) {
                e1L1.L(j18);
            }
            e1L1.O(y4Var.f30410s);
            o4 o4Var = this.f30153g;
            R(o4Var);
            Map mapC = C3155j1.c(o4Var.f29868b.f30158l.f());
            if (mapC != null && !mapC.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                int iIntValue = ((Integer) C3155j1.f30017Q.a(null)).intValue();
                for (Map.Entry entry : mapC.entrySet()) {
                    if (((String) entry.getKey()).startsWith("measurement.id.")) {
                        try {
                            int i13 = Integer.parseInt((String) entry.getValue());
                            if (i13 != 0) {
                                arrayList2.add(Integer.valueOf(i13));
                                if (arrayList2.size() >= iIntValue) {
                                    o4Var.f30193a.b().w().b("Too many experiment IDs. Number of IDs", Integer.valueOf(arrayList2.size()));
                                    break;
                                }
                                continue;
                            } else {
                                continue;
                            }
                        } catch (NumberFormatException e13) {
                            o4Var.f30193a.b().w().b("Experiment ID NumberFormatException", e13);
                        }
                    }
                }
                arrayList = arrayList2.isEmpty() ? null : arrayList2;
            }
            if (arrayList != null) {
                e1L1.D0(arrayList);
            }
            C1796b c1796bC = V((String) C2608m.l(y4Var.f30392a)).c(C1796b.b(y4Var.f30413v));
            EnumC1795a enumC1795a = EnumC1795a.AD_STORAGE;
            if (c1796bC.i(enumC1795a) && (!U().B(null, C3155j1.f30050l0) || y4Var.f30406o)) {
                Pair pairN = this.f30155i.n(y4Var.f30392a, c1796bC);
                if (!TextUtils.isEmpty((CharSequence) pairN.first) && y4Var.f30406o) {
                    e1L1.h0((String) pairN.first);
                    Object obj3 = pairN.second;
                    if (obj3 != null) {
                        e1L1.Z(((Boolean) obj3).booleanValue());
                    }
                }
            }
            this.f30158l.A().k();
            e1L1.M(Build.MODEL);
            this.f30158l.A().k();
            e1L1.a0(Build.VERSION.RELEASE);
            e1L1.m0((int) this.f30158l.A().p());
            e1L1.q0(this.f30158l.A().q());
            if (this.f30158l.o()) {
                e1L1.s0();
                if (!TextUtils.isEmpty(null)) {
                    e1L1.N(null);
                }
            }
            C3163l c3163l24 = this.f30149c;
            R(c3163l24);
            C3195r2 c3195r2R2 = c3163l24.R(y4Var.f30392a);
            if (c3195r2R2 == null) {
                c3195r2R2 = new C3195r2(this.f30158l, y4Var.f30392a);
                c3195r2R2.h(i0(c1796bC));
                c3195r2R2.v(y4Var.f30402k);
                c3195r2R2.w(y4Var.f30393b);
                if (c1796bC.i(enumC1795a)) {
                    c3195r2R2.F(this.f30155i.o(y4Var.f30392a, y4Var.f30406o));
                }
                c3195r2R2.B(0L);
                c3195r2R2.C(0L);
                c3195r2R2.z(0L);
                c3195r2R2.j(y4Var.f30394c);
                c3195r2R2.k(y4Var.f30401j);
                c3195r2R2.i(y4Var.f30395d);
                c3195r2R2.x(y4Var.f30396e);
                c3195r2R2.s(y4Var.f30397f);
                c3195r2R2.D(y4Var.f30399h);
                c3195r2R2.t(y4Var.f30410s);
                C3163l c3163l25 = this.f30149c;
                R(c3163l25);
                c3163l25.p(c3195r2R2);
            }
            if (c1796bC.i(EnumC1795a.ANALYTICS_STORAGE) && !TextUtils.isEmpty(c3195r2R2.e0())) {
                e1L1.z((String) C2608m.l(c3195r2R2.e0()));
            }
            if (!TextUtils.isEmpty(c3195r2R2.h0())) {
                e1L1.V((String) C2608m.l(c3195r2R2.h0()));
            }
            C3163l c3163l26 = this.f30149c;
            R(c3163l26);
            List listC0 = c3163l26.c0(y4Var.f30392a);
            for (int i14 = i12; i14 < listC0.size(); i14++) {
                com.google.android.gms.internal.measurement.N1 n1Z = com.google.android.gms.internal.measurement.O1.z();
                n1Z.A(((r4) listC0.get(i14)).f30281c);
                n1Z.B(((r4) listC0.get(i14)).f30282d);
                o4 o4Var2 = this.f30153g;
                R(o4Var2);
                o4Var2.K(n1Z, ((r4) listC0.get(i14)).f30283e);
                e1L1.H0(n1Z);
            }
            try {
                C3163l c3163l27 = this.f30149c;
                R(c3163l27);
                com.google.android.gms.internal.measurement.F1 f10 = (com.google.android.gms.internal.measurement.F1) e1L1.s();
                c3163l27.h();
                c3163l27.i();
                C2608m.l(f10);
                C2608m.f(f10.P1());
                byte[] bArrI = f10.i();
                o4 o4Var3 = c3163l27.f29868b.f30153g;
                R(o4Var3);
                long jX = o4Var3.x(bArrI);
                ContentValues contentValues = new ContentValues();
                contentValues.put("app_id", f10.P1());
                contentValues.put("metadata_fingerprint", Long.valueOf(jX));
                contentValues.put("metadata", bArrI);
                try {
                    c3163l27.P().insertWithOnConflict("raw_events_metadata", null, contentValues, 4);
                    C3163l c3163l28 = this.f30149c;
                    R(c3163l28);
                    C3197s c3197s2 = new C3197s(c3188q.f30224f);
                    while (true) {
                        if (!c3197s2.hasNext()) {
                            Q1 q13 = this.f30147a;
                            R(q13);
                            boolean zE = q13.E(c3188q.f30219a, c3188q.f30220b);
                            C3163l c3163l29 = this.f30149c;
                            R(c3163l29);
                            C3153j c3153jT = c3163l29.T(F(), c3188q.f30219a, false, false, false, false, false);
                            if (!zE || c3153jT.f29989e >= U().o(c3188q.f30219a, C3155j1.f30057p)) {
                                i11 = i12;
                                break;
                            }
                        } else if ("_r".equals(c3197s2.next())) {
                        }
                        i11 = 1;
                        break;
                    }
                    c3163l28.h();
                    c3163l28.i();
                    C2608m.l(c3188q);
                    C2608m.f(c3188q.f30219a);
                    o4 o4Var4 = c3163l28.f29868b.f30153g;
                    R(o4Var4);
                    byte[] bArrI2 = o4Var4.B(c3188q).i();
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("app_id", c3188q.f30219a);
                    contentValues2.put("name", c3188q.f30220b);
                    contentValues2.put("timestamp", Long.valueOf(c3188q.f30222d));
                    contentValues2.put("metadata_fingerprint", Long.valueOf(jX));
                    contentValues2.put(Guest.DATA, bArrI2);
                    contentValues2.put("realtime", Integer.valueOf(i11));
                    try {
                        if (c3163l28.P().insert("raw_events", null, contentValues2) == -1) {
                            c3163l28.f30193a.b().r().b("Failed to insert raw event (got -1). appId", C3199s1.z(c3188q.f30219a));
                        } else {
                            this.f30161o = 0L;
                        }
                    } catch (SQLiteException e14) {
                        c3163l28.f30193a.b().r().c("Error storing raw event. appId", C3199s1.z(c3188q.f30219a), e14);
                    }
                    C3163l c3163l30 = this.f30149c;
                    R(c3163l30);
                    c3163l30.o();
                    C3163l c3163l31 = this.f30149c;
                    R(c3163l31);
                    c3163l31.f0();
                    M();
                    b().v().b("Background event processing time, ms", Long.valueOf(((System.nanoTime() - jNanoTime) + 500000) / 1000000));
                } catch (SQLiteException e15) {
                    c3163l27.f30193a.b().r().c("Error storing raw event metadata. appId", C3199s1.z(f10.P1()), e15);
                    throw e15;
                }
            } catch (IOException e16) {
                b().r().c("Data loss. Failed to insert raw event metadata. appId", C3199s1.z(e1L1.s0()), e16);
            }
        } catch (Throwable th) {
            C3163l c3163l32 = this.f30149c;
            R(c3163l32);
            c3163l32.f0();
            throw th;
        }
    }

    @VisibleForTesting
    final boolean E() {
        a().h();
        FileLock fileLock = this.f30168v;
        if (fileLock != null && fileLock.isValid()) {
            b().v().a("Storage concurrent access okay");
            return true;
        }
        this.f30149c.f30193a.z();
        try {
            FileChannel channel = new RandomAccessFile(new File(this.f30158l.f().getFilesDir(), "google_app_measurement.db"), "rw").getChannel();
            this.f30169w = channel;
            FileLock fileLockTryLock = channel.tryLock();
            this.f30168v = fileLockTryLock;
            if (fileLockTryLock != null) {
                b().v().a("Storage concurrent access okay");
                return true;
            }
            b().r().a("Storage concurrent data access panic");
            return false;
        } catch (FileNotFoundException e10) {
            b().r().b("Failed to acquire storage lock", e10);
            return false;
        } catch (IOException e11) {
            b().r().b("Failed to access storage lock file", e11);
            return false;
        } catch (OverlappingFileLockException e12) {
            b().w().b("Storage lock already acquired", e12);
            return false;
        }
    }

    final long F() {
        long jA = c().a();
        J3 j10 = this.f30155i;
        j10.i();
        j10.h();
        long jA2 = j10.f29641i.a();
        if (jA2 == 0) {
            jA2 = ((long) j10.f30193a.N().u().nextInt(86400000)) + 1;
            j10.f29641i.b(jA2);
        }
        return ((((jA + jA2) / 1000) / 60) / 60) / 24;
    }

    final C3195r2 S(y4 y4Var) {
        a().h();
        g();
        C2608m.l(y4Var);
        C2608m.f(y4Var.f30392a);
        C2708h6.b();
        S4.z zVar = null;
        if (U().B(y4Var.f30392a, C3155j1.f29996C0) && !y4Var.f30414w.isEmpty()) {
            this.f30143B.put(y4Var.f30392a, new l4(this, y4Var.f30414w));
        }
        C3163l c3163l = this.f30149c;
        R(c3163l);
        C3195r2 c3195r2R = c3163l.R(y4Var.f30392a);
        C1796b c1796bC = V(y4Var.f30392a).c(C1796b.b(y4Var.f30413v));
        EnumC1795a enumC1795a = EnumC1795a.AD_STORAGE;
        String strO = c1796bC.i(enumC1795a) ? this.f30155i.o(y4Var.f30392a, y4Var.f30406o) : "";
        if (c3195r2R == null) {
            c3195r2R = new C3195r2(this.f30158l, y4Var.f30392a);
            if (c1796bC.i(EnumC1795a.ANALYTICS_STORAGE)) {
                c3195r2R.h(i0(c1796bC));
            }
            if (c1796bC.i(enumC1795a)) {
                c3195r2R.F(strO);
            }
        } else if (c1796bC.i(enumC1795a) && strO != null && !strO.equals(c3195r2R.a())) {
            c3195r2R.F(strO);
            if ((!U().B(null, C3155j1.f30050l0) || y4Var.f30406o) && !"00000000-0000-0000-0000-000000000000".equals(this.f30155i.n(y4Var.f30392a, c1796bC).first)) {
                c3195r2R.h(i0(c1796bC));
                C3163l c3163l2 = this.f30149c;
                R(c3163l2);
                if (c3163l2.X(y4Var.f30392a, "_id") != null) {
                    C3163l c3163l3 = this.f30149c;
                    R(c3163l3);
                    if (c3163l3.X(y4Var.f30392a, "_lair") == null) {
                        r4 r4Var = new r4(y4Var.f30392a, "auto", "_lair", c().a(), 1L);
                        C3163l c3163l4 = this.f30149c;
                        R(c3163l4);
                        c3163l4.x(r4Var);
                    }
                }
            }
        } else if (TextUtils.isEmpty(c3195r2R.e0()) && c1796bC.i(EnumC1795a.ANALYTICS_STORAGE)) {
            c3195r2R.h(i0(c1796bC));
        }
        c3195r2R.w(y4Var.f30393b);
        c3195r2R.f(y4Var.f30408q);
        if (!TextUtils.isEmpty(y4Var.f30402k)) {
            c3195r2R.v(y4Var.f30402k);
        }
        long j10 = y4Var.f30396e;
        if (j10 != 0) {
            c3195r2R.x(j10);
        }
        if (!TextUtils.isEmpty(y4Var.f30394c)) {
            c3195r2R.j(y4Var.f30394c);
        }
        c3195r2R.k(y4Var.f30401j);
        String str = y4Var.f30395d;
        if (str != null) {
            c3195r2R.i(str);
        }
        c3195r2R.s(y4Var.f30397f);
        c3195r2R.D(y4Var.f30399h);
        if (!TextUtils.isEmpty(y4Var.f30398g)) {
            c3195r2R.y(y4Var.f30398g);
        }
        c3195r2R.g(y4Var.f30406o);
        c3195r2R.E(y4Var.f30409r);
        c3195r2R.t(y4Var.f30410s);
        n6.b();
        if (U().B(null, C3155j1.f29992A0)) {
            c3195r2R.H(y4Var.f30415x);
        }
        B5.b();
        if (U().B(null, C3155j1.f30064s0)) {
            c3195r2R.G(y4Var.f30411t);
        } else {
            B5.b();
            if (U().B(null, C3155j1.f30062r0)) {
                c3195r2R.G(null);
            }
        }
        if (c3195r2R.K()) {
            C3163l c3163l5 = this.f30149c;
            R(c3163l5);
            c3163l5.p(c3195r2R);
        }
        return c3195r2R;
    }

    public final C3108b T() {
        C3108b c3108b = this.f30152f;
        R(c3108b);
        return c3108b;
    }

    public final C3143h U() {
        return ((W1) C2608m.l(this.f30158l)).z();
    }

    final C1796b V(String str) {
        String string;
        C1796b c1796b = C1796b.f11109b;
        a().h();
        g();
        C1796b c1796b2 = (C1796b) this.f30142A.get(str);
        if (c1796b2 != null) {
            return c1796b2;
        }
        C3163l c3163l = this.f30149c;
        R(c3163l);
        C2608m.l(str);
        c3163l.h();
        c3163l.i();
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = c3163l.P().rawQuery("select consent_state from consent_settings where app_id=? limit 1;", new String[]{str});
                if (cursorRawQuery.moveToFirst()) {
                    string = cursorRawQuery.getString(0);
                    cursorRawQuery.close();
                } else {
                    cursorRawQuery.close();
                    string = "G1";
                }
                C1796b c1796bB = C1796b.b(string);
                A(str, c1796bB);
                return c1796bB;
            } catch (SQLiteException e10) {
                c3163l.f30193a.b().r().c("Database error", "select consent_state from consent_settings where app_id=? limit 1;", e10);
                throw e10;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    public final C3163l W() {
        C3163l c3163l = this.f30149c;
        R(c3163l);
        return c3163l;
    }

    public final C3175n1 X() {
        return this.f30158l.D();
    }

    public final C3229y1 Y() {
        C3229y1 c3229y1 = this.f30148b;
        R(c3229y1);
        return c3229y1;
    }

    public final A1 Z() {
        A1 a10 = this.f30150d;
        if (a10 != null) {
            return a10;
        }
        throw new IllegalStateException("Network broadcast receiver not created");
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC3191q2
    public final U1 a() {
        return ((W1) C2608m.l(this.f30158l)).a();
    }

    public final Q1 a0() {
        Q1 q10 = this.f30147a;
        R(q10);
        return q10;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC3191q2
    public final C3199s1 b() {
        return ((W1) C2608m.l(this.f30158l)).b();
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC3191q2
    public final A4.d c() {
        return ((W1) C2608m.l(this.f30158l)).c();
    }

    final W1 c0() {
        return this.f30158l;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC3191q2
    public final C3114c d() {
        throw null;
    }

    public final Y2 d0() {
        Y2 y10 = this.f30154h;
        R(y10);
        return y10;
    }

    @VisibleForTesting
    final void e() {
        a().h();
        g();
        if (this.f30160n) {
            return;
        }
        this.f30160n = true;
        if (E()) {
            FileChannel fileChannel = this.f30169w;
            a().h();
            int i10 = 0;
            if (fileChannel == null || !fileChannel.isOpen()) {
                b().r().a("Bad channel to read from");
            } else {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
                try {
                    fileChannel.position(0L);
                    int i11 = fileChannel.read(byteBufferAllocate);
                    if (i11 == 4) {
                        byteBufferAllocate.flip();
                        i10 = byteBufferAllocate.getInt();
                    } else if (i11 != -1) {
                        b().w().b("Unexpected data length. Bytes read", Integer.valueOf(i11));
                    }
                } catch (IOException e10) {
                    b().r().b("Failed to read from channel", e10);
                }
            }
            int iP = this.f30158l.B().p();
            a().h();
            if (i10 > iP) {
                b().r().c("Panic: can't downgrade version. Previous, current version", Integer.valueOf(i10), Integer.valueOf(iP));
                return;
            }
            if (i10 < iP) {
                FileChannel fileChannel2 = this.f30169w;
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
                        b().v().c("Storage version upgraded. Previous, current version", Integer.valueOf(i10), Integer.valueOf(iP));
                        return;
                    } catch (IOException e11) {
                        b().r().b("Failed to write to channel", e11);
                    }
                }
                b().r().c("Storage version upgrade failed. Previous, current version", Integer.valueOf(i10), Integer.valueOf(iP));
            }
        }
    }

    public final J3 e0() {
        return this.f30155i;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC3191q2
    public final Context f() {
        return this.f30158l.f();
    }

    final void g() {
        if (!this.f30159m) {
            throw new IllegalStateException("UploadController is not initialized");
        }
    }

    public final o4 g0() {
        o4 o4Var = this.f30153g;
        R(o4Var);
        return o4Var;
    }

    final void h(String str, com.google.android.gms.internal.measurement.E1 e10) {
        int iW;
        int iIndexOf;
        C2708h6.b();
        if (U().B(str, C3155j1.f30070v0)) {
            Q1 q10 = this.f30147a;
            R(q10);
            Set setY = q10.y(str);
            if (setY != null) {
                e10.E0(setY);
            }
        }
        if (U().B(str, C3155j1.f30074x0)) {
            Q1 q11 = this.f30147a;
            R(q11);
            if (q11.J(str)) {
                e10.L0();
            }
            Q1 q12 = this.f30147a;
            R(q12);
            if (q12.M(str)) {
                if (U().B(str, C3155j1.f30006H0)) {
                    String strU0 = e10.u0();
                    if (!TextUtils.isEmpty(strU0) && (iIndexOf = strU0.indexOf(".")) != -1) {
                        e10.a0(strU0.substring(0, iIndexOf));
                    }
                } else {
                    e10.Q0();
                }
            }
        }
        if (U().B(str, C3155j1.f30076y0)) {
            Q1 q13 = this.f30147a;
            R(q13);
            if (q13.N(str) && (iW = o4.w(e10, "_id")) != -1) {
                e10.w(iW);
            }
        }
        if (U().B(str, C3155j1.f30078z0)) {
            Q1 q14 = this.f30147a;
            R(q14);
            if (q14.L(str)) {
                e10.M0();
            }
        }
        if (U().B(str, C3155j1.f29996C0)) {
            Q1 q15 = this.f30147a;
            R(q15);
            if (q15.I(str)) {
                e10.J0();
                if (U().B(str, C3155j1.f29998D0)) {
                    l4 l4Var = (l4) this.f30143B.get(str);
                    if (l4Var == null || l4Var.f30132b + U().r(str, C3155j1.f30020T) < c().c()) {
                        l4Var = new l4(this);
                        this.f30143B.put(str, l4Var);
                    }
                    e10.Q(l4Var.f30131a);
                }
            }
        }
        if (U().B(str, C3155j1.f30000E0)) {
            Q1 q16 = this.f30147a;
            R(q16);
            if (q16.K(str)) {
                e10.U0();
            }
        }
    }

    public final t4 h0() {
        return ((W1) C2608m.l(this.f30158l)).N();
    }

    final void i(C3195r2 c3195r2) {
        S.a aVar;
        S.a aVar2;
        a().h();
        if (TextUtils.isEmpty(c3195r2.i0()) && TextUtils.isEmpty(c3195r2.b0())) {
            n((String) C2608m.l(c3195r2.d0()), 204, null, null, null);
            return;
        }
        C3119c4 c3119c4 = this.f30156j;
        Uri.Builder builder = new Uri.Builder();
        String strI0 = c3195r2.i0();
        if (TextUtils.isEmpty(strI0)) {
            strI0 = c3195r2.b0();
        }
        S.a aVar3 = null;
        Uri.Builder builderAppendQueryParameter = builder.scheme((String) C3155j1.f30037f.a(null)).encodedAuthority((String) C3155j1.f30039g.a(null)).path("config/app/".concat(String.valueOf(strI0))).appendQueryParameter("platform", "android");
        c3119c4.f30193a.z().q();
        builderAppendQueryParameter.appendQueryParameter("gmp_version", String.valueOf(68000L)).appendQueryParameter("runtime_version", "0");
        C2708h6.b();
        if (!c3119c4.f30193a.z().B(c3195r2.d0(), C3155j1.f30066t0)) {
            builder.appendQueryParameter("app_instance_id", c3195r2.e0());
        }
        String string = builder.build().toString();
        try {
            String str = (String) C2608m.l(c3195r2.d0());
            URL url = new URL(string);
            b().v().b("Fetching remote configuration", str);
            Q1 q10 = this.f30147a;
            R(q10);
            C2695g1 c2695g1T = q10.t(str);
            Q1 q11 = this.f30147a;
            R(q11);
            String strV = q11.v(str);
            if (c2695g1T == null) {
                aVar = aVar3;
            } else {
                if (TextUtils.isEmpty(strV)) {
                    aVar2 = null;
                } else {
                    aVar2 = new S.a();
                    aVar2.put("If-Modified-Since", strV);
                }
                C2708h6.b();
                if (U().B(null, C3155j1.f30002F0)) {
                    Q1 q12 = this.f30147a;
                    R(q12);
                    String strU = q12.u(str);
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
            this.f30165s = true;
            C3229y1 c3229y1 = this.f30148b;
            R(c3229y1);
            C3137f4 c3137f4 = new C3137f4(this);
            c3229y1.h();
            c3229y1.i();
            C2608m.l(url);
            C2608m.l(c3137f4);
            c3229y1.f30193a.a().y(new RunnableC3219w1(c3229y1, str, url, null, aVar, c3137f4));
        } catch (MalformedURLException unused) {
            b().r().c("Failed to parse config URL. Not fetching. appId", C3199s1.z(c3195r2.d0()), string);
        }
    }

    final String i0(C1796b c1796b) {
        if (!c1796b.i(EnumC1795a.ANALYTICS_STORAGE)) {
            return null;
        }
        byte[] bArr = new byte[16];
        h0().u().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    final void j(C3212v c3212v, y4 y4Var) {
        List<C3120d> listB0;
        List<C3120d> listB1;
        List<C3120d> listB2;
        String str;
        C2608m.l(y4Var);
        C2608m.f(y4Var.f30392a);
        a().h();
        g();
        String str2 = y4Var.f30392a;
        long j10 = c3212v.f30338d;
        C2732k6.b();
        Z2 z10 = null;
        if (U().B(null, C3155j1.f30052m0)) {
            C3204t1 c3204t1B = C3204t1.b(c3212v);
            a().h();
            if (this.f30144C != null && (str = this.f30145D) != null && str.equals(str2)) {
                z10 = this.f30144C;
            }
            t4.y(z10, c3204t1B.f30306d, false);
            c3212v = c3204t1B.a();
        }
        R(this.f30153g);
        if (o4.m(c3212v, y4Var)) {
            if (!y4Var.f30399h) {
                S(y4Var);
                return;
            }
            List list = y4Var.f30411t;
            if (list != null) {
                if (!list.contains(c3212v.f30335a)) {
                    b().q().d("Dropping non-safelisted event. appId, event name, origin", str2, c3212v.f30335a, c3212v.f30337c);
                    return;
                } else {
                    Bundle bundleY = c3212v.f30336b.Y();
                    bundleY.putLong("ga_safelisted", 1L);
                    c3212v = new C3212v(c3212v.f30335a, new C3202t(bundleY), c3212v.f30337c, c3212v.f30338d);
                }
            }
            C3163l c3163l = this.f30149c;
            R(c3163l);
            c3163l.e0();
            try {
                C3163l c3163l2 = this.f30149c;
                R(c3163l2);
                C2608m.f(str2);
                c3163l2.h();
                c3163l2.i();
                if (j10 < 0) {
                    c3163l2.f30193a.b().w().c("Invalid time querying timed out conditional properties", C3199s1.z(str2), Long.valueOf(j10));
                    listB0 = Collections.EMPTY_LIST;
                } else {
                    listB0 = c3163l2.b0("active=0 and app_id=? and abs(? - creation_timestamp) > trigger_timeout", new String[]{str2, String.valueOf(j10)});
                }
                for (C3120d c3120d : listB0) {
                    if (c3120d != null) {
                        b().v().d("User property timed out", c3120d.f29892a, this.f30158l.D().f(c3120d.f29894c.f30213b), c3120d.f29894c.zza());
                        C3212v c3212v2 = c3120d.f29898g;
                        if (c3212v2 != null) {
                            D(new C3212v(c3212v2, j10), y4Var);
                        }
                        C3163l c3163l3 = this.f30149c;
                        R(c3163l3);
                        c3163l3.J(str2, c3120d.f29894c.f30213b);
                    }
                }
                C3163l c3163l4 = this.f30149c;
                R(c3163l4);
                C2608m.f(str2);
                c3163l4.h();
                c3163l4.i();
                if (j10 < 0) {
                    c3163l4.f30193a.b().w().c("Invalid time querying expired conditional properties", C3199s1.z(str2), Long.valueOf(j10));
                    listB1 = Collections.EMPTY_LIST;
                } else {
                    listB1 = c3163l4.b0("active<>0 and app_id=? and abs(? - triggered_timestamp) > time_to_live", new String[]{str2, String.valueOf(j10)});
                }
                ArrayList arrayList = new ArrayList(listB1.size());
                for (C3120d c3120d2 : listB1) {
                    if (c3120d2 != null) {
                        b().v().d("User property expired", c3120d2.f29892a, this.f30158l.D().f(c3120d2.f29894c.f30213b), c3120d2.f29894c.zza());
                        C3163l c3163l5 = this.f30149c;
                        R(c3163l5);
                        c3163l5.m(str2, c3120d2.f29894c.f30213b);
                        C3212v c3212v3 = c3120d2.f29902k;
                        if (c3212v3 != null) {
                            arrayList.add(c3212v3);
                        }
                        C3163l c3163l6 = this.f30149c;
                        R(c3163l6);
                        c3163l6.J(str2, c3120d2.f29894c.f30213b);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    D(new C3212v((C3212v) it.next(), j10), y4Var);
                }
                C3163l c3163l7 = this.f30149c;
                R(c3163l7);
                String str3 = c3212v.f30335a;
                C2608m.f(str2);
                C2608m.f(str3);
                c3163l7.h();
                c3163l7.i();
                if (j10 < 0) {
                    c3163l7.f30193a.b().w().d("Invalid time querying triggered conditional properties", C3199s1.z(str2), c3163l7.f30193a.D().d(str3), Long.valueOf(j10));
                    listB2 = Collections.EMPTY_LIST;
                } else {
                    listB2 = c3163l7.b0("active=0 and app_id=? and trigger_event_name=? and abs(? - creation_timestamp) <= trigger_timeout", new String[]{str2, str3, String.valueOf(j10)});
                }
                ArrayList arrayList2 = new ArrayList(listB2.size());
                for (C3120d c3120d3 : listB2) {
                    if (c3120d3 != null) {
                        p4 p4Var = c3120d3.f29894c;
                        r4 r4Var = new r4((String) C2608m.l(c3120d3.f29892a), c3120d3.f29893b, p4Var.f30213b, j10, C2608m.l(p4Var.zza()));
                        C3163l c3163l8 = this.f30149c;
                        R(c3163l8);
                        if (c3163l8.x(r4Var)) {
                            b().v().d("User property triggered", c3120d3.f29892a, this.f30158l.D().f(r4Var.f30281c), r4Var.f30283e);
                        } else {
                            b().r().d("Too many active user properties, ignoring", C3199s1.z(c3120d3.f29892a), this.f30158l.D().f(r4Var.f30281c), r4Var.f30283e);
                        }
                        C3212v c3212v4 = c3120d3.f29900i;
                        if (c3212v4 != null) {
                            arrayList2.add(c3212v4);
                        }
                        c3120d3.f29894c = new p4(r4Var);
                        c3120d3.f29896e = true;
                        C3163l c3163l9 = this.f30149c;
                        R(c3163l9);
                        c3163l9.w(c3120d3);
                    }
                }
                D(c3212v, y4Var);
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    D(new C3212v((C3212v) it2.next(), j10), y4Var);
                }
                C3163l c3163l10 = this.f30149c;
                R(c3163l10);
                c3163l10.o();
            } finally {
                C3163l c3163l11 = this.f30149c;
                R(c3163l11);
                c3163l11.f0();
            }
        }
    }

    final String j0(y4 y4Var) {
        try {
            return (String) a().s(new g4(this, y4Var)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e10) {
            b().r().c("Failed to get app instance id. appId", C3199s1.z(y4Var.f30392a), e10);
            return null;
        }
    }

    final void k(C3212v c3212v, String str) {
        C3163l c3163l = this.f30149c;
        R(c3163l);
        C3195r2 c3195r2R = c3163l.R(str);
        if (c3195r2R == null || TextUtils.isEmpty(c3195r2R.g0())) {
            b().q().b("No app data available; dropping event", str);
            return;
        }
        Boolean boolJ = J(c3195r2R);
        if (boolJ == null) {
            if (!"_ui".equals(c3212v.f30335a)) {
                b().w().b("Could not find package. appId", C3199s1.z(str));
            }
        } else if (!boolJ.booleanValue()) {
            b().r().b("App version does not match; dropping event. appId", C3199s1.z(str));
            return;
        }
        String strI0 = c3195r2R.i0();
        String strG0 = c3195r2R.g0();
        long jL = c3195r2R.L();
        String strF0 = c3195r2R.f0();
        long jW = c3195r2R.W();
        long jT = c3195r2R.T();
        boolean zJ = c3195r2R.J();
        String strH0 = c3195r2R.h0();
        c3195r2R.A();
        l(c3212v, new y4(str, strI0, strG0, jL, strF0, jW, jT, (String) null, zJ, false, strH0, 0L, 0L, 0, c3195r2R.I(), false, c3195r2R.b0(), c3195r2R.a0(), c3195r2R.U(), c3195r2R.c(), (String) null, V(str).h(), "", (String) null));
    }

    final void l(C3212v c3212v, y4 y4Var) {
        C2608m.f(y4Var.f30392a);
        C3204t1 c3204t1B = C3204t1.b(c3212v);
        t4 t4VarH0 = h0();
        Bundle bundle = c3204t1B.f30306d;
        C3163l c3163l = this.f30149c;
        R(c3163l);
        t4VarH0.z(bundle, c3163l.Q(y4Var.f30392a));
        h0().A(c3204t1B, U().n(y4Var.f30392a));
        C3212v c3212vA = c3204t1B.a();
        if ("_cmp".equals(c3212vA.f30335a) && "referrer API v2".equals(c3212vA.f30336b.c0("_cis"))) {
            String strC0 = c3212vA.f30336b.c0("gclid");
            if (!TextUtils.isEmpty(strC0)) {
                B(new p4("_lgclid", c3212vA.f30338d, strC0, "auto"), y4Var);
            }
        }
        j(c3212vA, y4Var);
    }

    final void l0(Runnable runnable) {
        a().h();
        if (this.f30162p == null) {
            this.f30162p = new ArrayList();
        }
        this.f30162p.add(runnable);
    }

    final void m() {
        this.f30164r++;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0047 A[PHI: r10
  0x0047: PHI (r10v11 int) = (r10v2 int), (r10v0 int) binds: [B:15:0x0049, B:12:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:16:0x004b  */
    /* JADX WARN: Code duplicated, block: B:49:0x0109  */
    /* JADX WARN: Code duplicated, block: B:67:0x0159 A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:8:0x0030, B:18:0x004e, B:75:0x0190, B:25:0x006b, B:30:0x00bd, B:29:0x00ae, B:33:0x00c5, B:36:0x00d1, B:38:0x00d7, B:40:0x00df, B:43:0x00f0, B:46:0x00fc, B:48:0x0102, B:53:0x010f, B:65:0x0144, B:67:0x0159, B:69:0x0178, B:71:0x0183, B:73:0x0189, B:74:0x018d, B:68:0x0167, B:59:0x0128, B:61:0x0133), top: B:81:0x0030, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0167 A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:8:0x0030, B:18:0x004e, B:75:0x0190, B:25:0x006b, B:30:0x00bd, B:29:0x00ae, B:33:0x00c5, B:36:0x00d1, B:38:0x00d7, B:40:0x00df, B:43:0x00f0, B:46:0x00fc, B:48:0x0102, B:53:0x010f, B:65:0x0144, B:67:0x0159, B:69:0x0178, B:71:0x0183, B:73:0x0189, B:74:0x018d, B:68:0x0167, B:59:0x0128, B:61:0x0133), top: B:81:0x0030, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x018d A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:8:0x0030, B:18:0x004e, B:75:0x0190, B:25:0x006b, B:30:0x00bd, B:29:0x00ae, B:33:0x00c5, B:36:0x00d1, B:38:0x00d7, B:40:0x00df, B:43:0x00f0, B:46:0x00fc, B:48:0x0102, B:53:0x010f, B:65:0x0144, B:67:0x0159, B:69:0x0178, B:71:0x0183, B:73:0x0189, B:74:0x018d, B:68:0x0167, B:59:0x0128, B:61:0x0133), top: B:81:0x0030, outer: #1 }] */
    @VisibleForTesting
    final void n(String str, int i10, Throwable th, byte[] bArr, Map map) {
        boolean z10;
        String str2;
        C3163l c3163l;
        C3229y1 c3229y1;
        a().h();
        g();
        C2608m.f(str);
        if (bArr == null) {
            try {
                bArr = new byte[0];
            } catch (Throwable th2) {
                this.f30165s = false;
                K();
                throw th2;
            }
        }
        C3190q1 c3190q1V = b().v();
        Integer numValueOf = Integer.valueOf(bArr.length);
        c3190q1V.b("onConfigFetched. Response size", numValueOf);
        C3163l c3163l2 = this.f30149c;
        R(c3163l2);
        c3163l2.e0();
        try {
            C3163l c3163l3 = this.f30149c;
            R(c3163l3);
            C3195r2 c3195r2R = c3163l3.R(str);
            if (i10 == 200 || i10 == 204) {
                if (th == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else if (i10 == 304) {
                i10 = 304;
                if (th == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (c3195r2R == null) {
                b().w().b("App does not exist in onConfigFetched. appId", C3199s1.z(str));
            } else {
                if (z10 || i10 == 404) {
                    List list = map != null ? (List) map.get("Last-Modified") : null;
                    String str3 = (list == null || list.isEmpty()) ? null : (String) list.get(0);
                    C2708h6.b();
                    if (U().B(null, C3155j1.f30002F0)) {
                        List list2 = map != null ? (List) map.get("ETag") : null;
                        if (list2 == null || list2.isEmpty()) {
                            str2 = null;
                        } else {
                            str2 = (String) list2.get(0);
                        }
                    } else {
                        str2 = null;
                    }
                    if (i10 == 404 || i10 == 304) {
                        Q1 q10 = this.f30147a;
                        R(q10);
                        if (q10.t(str) == null) {
                            Q1 q11 = this.f30147a;
                            R(q11);
                            if (!q11.H(str, null, null, null)) {
                                c3163l = this.f30149c;
                                R(c3163l);
                            }
                        }
                        c3195r2R.l(c().a());
                        C3163l c3163l4 = this.f30149c;
                        R(c3163l4);
                        c3163l4.p(c3195r2R);
                        if (i10 == 404) {
                            b().x().b("Config not found. Using empty config. appId", str);
                        } else {
                            b().v().c("Successfully fetched config. Got network response. code, size", Integer.valueOf(i10), numValueOf);
                        }
                        c3229y1 = this.f30148b;
                        R(c3229y1);
                        if (c3229y1.m() || !O()) {
                            M();
                        } else {
                            C();
                        }
                    } else {
                        Q1 q12 = this.f30147a;
                        R(q12);
                        if (q12.H(str, bArr, str3, str2)) {
                            c3195r2R.l(c().a());
                            C3163l c3163l5 = this.f30149c;
                            R(c3163l5);
                            c3163l5.p(c3195r2R);
                            if (i10 == 404) {
                                b().x().b("Config not found. Using empty config. appId", str);
                            } else {
                                b().v().c("Successfully fetched config. Got network response. code, size", Integer.valueOf(i10), numValueOf);
                            }
                            c3229y1 = this.f30148b;
                            R(c3229y1);
                            if (c3229y1.m()) {
                                M();
                            } else {
                                M();
                            }
                        } else {
                            c3163l = this.f30149c;
                            R(c3163l);
                        }
                    }
                    c3163l.f0();
                    this.f30165s = false;
                    K();
                }
                c3195r2R.u(c().a());
                C3163l c3163l6 = this.f30149c;
                R(c3163l6);
                c3163l6.p(c3195r2R);
                b().v().c("Fetching config failed. code, error", Integer.valueOf(i10), th);
                Q1 q13 = this.f30147a;
                R(q13);
                q13.z(str);
                this.f30155i.f29640h.b(c().a());
                if (i10 == 503 || i10 == 429) {
                    this.f30155i.f29638f.b(c().a());
                }
                M();
            }
            C3163l c3163l7 = this.f30149c;
            R(c3163l7);
            c3163l7.o();
            c3163l = this.f30149c;
            R(c3163l);
            c3163l.f0();
            this.f30165s = false;
            K();
        } catch (Throwable th3) {
            C3163l c3163l8 = this.f30149c;
            R(c3163l8);
            c3163l8.f0();
            throw th3;
        }
    }

    final void o(boolean z10) {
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
    final void p(int i10, Throwable th, byte[] bArr, String str) {
        C3229y1 c3229y1;
        C3163l c3163l;
        long jLongValue;
        a().h();
        g();
        if (bArr == null) {
            try {
                bArr = new byte[0];
            } catch (Throwable th2) {
                this.f30166t = false;
                K();
                throw th2;
            }
        }
        List<Long> list = (List) C2608m.l(this.f30170x);
        this.f30170x = null;
        if (i10 == 200) {
            if (th == null) {
                try {
                    this.f30155i.f29639g.b(c().a());
                    this.f30155i.f29640h.b(0L);
                    M();
                    b().v().c("Successful upload. Got network response. code, size", Integer.valueOf(i10), Integer.valueOf(bArr.length));
                    C3163l c3163l2 = this.f30149c;
                    R(c3163l2);
                    c3163l2.e0();
                    try {
                        for (Long l10 : list) {
                            try {
                                c3163l = this.f30149c;
                                R(c3163l);
                                jLongValue = l10.longValue();
                                c3163l.h();
                                c3163l.i();
                                try {
                                    if (c3163l.P().delete("queue", "rowid=?", new String[]{String.valueOf(jLongValue)}) == 1) {
                                        throw new SQLiteException("Deleted fewer rows from queue than expected");
                                    }
                                } catch (SQLiteException e10) {
                                    c3163l.f30193a.b().r().b("Failed to delete a bundle in a queue table", e10);
                                    throw e10;
                                }
                            } catch (SQLiteException e11) {
                                List list2 = this.f30171y;
                                if (list2 == null || !list2.contains(l10)) {
                                    throw e11;
                                }
                            }
                        }
                        C3163l c3163l3 = this.f30149c;
                        R(c3163l3);
                        c3163l3.o();
                        C3163l c3163l4 = this.f30149c;
                        R(c3163l4);
                        c3163l4.f0();
                        this.f30171y = null;
                        c3229y1 = this.f30148b;
                        R(c3229y1);
                        if (c3229y1.m() || !O()) {
                            this.f30172z = -1L;
                            M();
                        } else {
                            C();
                        }
                        this.f30161o = 0L;
                    } catch (Throwable th3) {
                        C3163l c3163l5 = this.f30149c;
                        R(c3163l5);
                        c3163l5.f0();
                        throw th3;
                    }
                } catch (SQLiteException e12) {
                    b().r().b("Database error while trying to delete uploaded bundles", e12);
                    this.f30161o = c().c();
                    b().v().b("Disable upload, time", Long.valueOf(this.f30161o));
                }
            } else {
                b().v().c("Network upload failed. Will retry later. code, error", Integer.valueOf(i10), th);
                this.f30155i.f29640h.b(c().a());
                if (i10 != 503 || i10 == 429) {
                    this.f30155i.f29638f.b(c().a());
                }
                C3163l c3163l6 = this.f30149c;
                R(c3163l6);
                c3163l6.g0(list);
                M();
            }
        } else if (i10 == 204) {
            i10 = 204;
            if (th == null) {
                this.f30155i.f29639g.b(c().a());
                this.f30155i.f29640h.b(0L);
                M();
                b().v().c("Successful upload. Got network response. code, size", Integer.valueOf(i10), Integer.valueOf(bArr.length));
                C3163l c3163l7 = this.f30149c;
                R(c3163l7);
                c3163l7.e0();
                while (r8.hasNext()) {
                    c3163l = this.f30149c;
                    R(c3163l);
                    jLongValue = l10.longValue();
                    c3163l.h();
                    c3163l.i();
                    if (c3163l.P().delete("queue", "rowid=?", new String[]{String.valueOf(jLongValue)}) == 1) {
                        throw new SQLiteException("Deleted fewer rows from queue than expected");
                    }
                }
                C3163l c3163l8 = this.f30149c;
                R(c3163l8);
                c3163l8.o();
                C3163l c3163l9 = this.f30149c;
                R(c3163l9);
                c3163l9.f0();
                this.f30171y = null;
                c3229y1 = this.f30148b;
                R(c3229y1);
                if (c3229y1.m()) {
                    this.f30172z = -1L;
                    M();
                } else {
                    this.f30172z = -1L;
                    M();
                }
                this.f30161o = 0L;
            } else {
                b().v().c("Network upload failed. Will retry later. code, error", Integer.valueOf(i10), th);
                this.f30155i.f29640h.b(c().a());
                if (i10 != 503) {
                    this.f30155i.f29638f.b(c().a());
                } else {
                    this.f30155i.f29638f.b(c().a());
                }
                C3163l c3163l10 = this.f30149c;
                R(c3163l10);
                c3163l10.g0(list);
                M();
            }
        } else {
            b().v().c("Network upload failed. Will retry later. code, error", Integer.valueOf(i10), th);
            this.f30155i.f29640h.b(c().a());
            if (i10 != 503) {
                this.f30155i.f29638f.b(c().a());
            } else {
                this.f30155i.f29638f.b(c().a());
            }
            C3163l c3163l11 = this.f30149c;
            R(c3163l11);
            c3163l11.g0(list);
            M();
        }
        this.f30166t = false;
        K();
    }

    /* JADX WARN: Code duplicated, block: B:151:0x0484  */
    /* JADX WARN: Code duplicated, block: B:71:0x0210  */
    /* JADX WARN: Code duplicated, block: B:74:0x0214 A[Catch: all -> 0x00c2, TryCatch #2 {all -> 0x00c2, blocks: (B:23:0x00a5, B:25:0x00b4, B:45:0x010b, B:47:0x011e, B:49:0x0136, B:50:0x015d, B:52:0x01ac, B:55:0x01c2, B:58:0x01da, B:60:0x01e5, B:65:0x01f8, B:68:0x0206, B:72:0x0211, B:74:0x0214, B:75:0x0233, B:77:0x0238, B:80:0x0257, B:84:0x026a, B:86:0x0294, B:89:0x029e, B:91:0x02ad, B:121:0x039c, B:123:0x03c8, B:124:0x03cb, B:126:0x03f4, B:166:0x04c8, B:167:0x04cb, B:175:0x0540, B:128:0x0409, B:133:0x042e, B:135:0x0436, B:137:0x043c, B:141:0x044f, B:145:0x0464, B:149:0x0470, B:152:0x0485, B:157:0x04a9, B:159:0x04b1, B:161:0x04b9, B:163:0x04bf, B:155:0x0496, B:143:0x045b, B:131:0x041a, B:92:0x02c0, B:94:0x02ed, B:95:0x02fe, B:97:0x0305, B:99:0x030b, B:101:0x0315, B:103:0x031b, B:105:0x0321, B:107:0x0327, B:108:0x032c, B:114:0x0354, B:117:0x0359, B:118:0x036d, B:119:0x037d, B:120:0x038d, B:168:0x04dd, B:170:0x050d, B:171:0x0510, B:172:0x0524, B:174:0x0528, B:78:0x0247, B:31:0x00c5, B:33:0x00c9, B:37:0x00da, B:39:0x00eb, B:41:0x00f5, B:44:0x00fd), top: B:185:0x00a5, inners: #0, #1, #3, #4 }] */
    final void q(y4 y4Var) {
        long j10;
        long j11;
        r rVarV;
        boolean z10;
        long j12;
        PackageInfo packageInfoE;
        ApplicationInfo applicationInfoC;
        long j13;
        long j14;
        boolean z11;
        long j15;
        boolean z12;
        String strG0;
        boolean z13;
        a().h();
        g();
        C2608m.l(y4Var);
        C2608m.f(y4Var.f30392a);
        if (Q(y4Var)) {
            C3163l c3163l = this.f30149c;
            R(c3163l);
            C3195r2 c3195r2R = c3163l.R(y4Var.f30392a);
            if (c3195r2R != null && TextUtils.isEmpty(c3195r2R.i0()) && !TextUtils.isEmpty(y4Var.f30393b)) {
                c3195r2R.l(0L);
                C3163l c3163l2 = this.f30149c;
                R(c3163l2);
                c3163l2.p(c3195r2R);
                Q1 q10 = this.f30147a;
                R(q10);
                q10.A(y4Var.f30392a);
            }
            if (!y4Var.f30399h) {
                S(y4Var);
                return;
            }
            long jA = y4Var.f30404m;
            if (jA == 0) {
                jA = c().a();
            }
            long j16 = jA;
            this.f30158l.A().r();
            int i10 = y4Var.f30405n;
            if (i10 != 0 && i10 != 1) {
                b().w().c("Incorrect app type, assuming installed app. appId, appType", C3199s1.z(y4Var.f30392a), Integer.valueOf(i10));
                i10 = 0;
            }
            C3163l c3163l3 = this.f30149c;
            R(c3163l3);
            c3163l3.e0();
            try {
                C3163l c3163l4 = this.f30149c;
                R(c3163l4);
                r4 r4VarX = c3163l4.X(y4Var.f30392a, "_npa");
                if (r4VarX != null && !"auto".equals(r4VarX.f30280b)) {
                    j10 = 1;
                } else if (y4Var.f30409r != null) {
                    j10 = 1;
                    p4 p4Var = new p4("_npa", j16, Long.valueOf(true != y4Var.f30409r.booleanValue() ? 0L : 1L), "auto");
                    if (r4VarX == null || !r4VarX.f30283e.equals(p4Var.f30215d)) {
                        B(p4Var, y4Var);
                    }
                } else {
                    j10 = 1;
                    if (r4VarX != null) {
                        u(new p4("_npa", j16, null, "auto"), y4Var);
                    }
                }
                C3163l c3163l5 = this.f30149c;
                R(c3163l5);
                C3195r2 c3195r2R2 = c3163l5.R((String) C2608m.l(y4Var.f30392a));
                if (c3195r2R2 != null) {
                    j11 = j10;
                    if (h0().b0(y4Var.f30393b, c3195r2R2.i0(), y4Var.f30408q, c3195r2R2.b0())) {
                        b().w().b("New GMP App Id passed in. Removing cached database data. appId", C3199s1.z(c3195r2R2.d0()));
                        C3163l c3163l6 = this.f30149c;
                        R(c3163l6);
                        String strD0 = c3195r2R2.d0();
                        c3163l6.i();
                        c3163l6.h();
                        C2608m.f(strD0);
                        try {
                            SQLiteDatabase sQLiteDatabaseP = c3163l6.P();
                            String[] strArr = {strD0};
                            int iDelete = sQLiteDatabaseP.delete("events", "app_id=?", strArr) + sQLiteDatabaseP.delete("user_attributes", "app_id=?", strArr) + sQLiteDatabaseP.delete("conditional_properties", "app_id=?", strArr) + sQLiteDatabaseP.delete("apps", "app_id=?", strArr) + sQLiteDatabaseP.delete("raw_events", "app_id=?", strArr) + sQLiteDatabaseP.delete("raw_events_metadata", "app_id=?", strArr) + sQLiteDatabaseP.delete("event_filters", "app_id=?", strArr) + sQLiteDatabaseP.delete("property_filters", "app_id=?", strArr) + sQLiteDatabaseP.delete("audience_filter_values", "app_id=?", strArr) + sQLiteDatabaseP.delete("consent_settings", "app_id=?", strArr);
                            if (iDelete > 0) {
                                c3163l6.f30193a.b().v().c("Deleted application data. app, records", strD0, Integer.valueOf(iDelete));
                            }
                        } catch (SQLiteException e10) {
                            c3163l6.f30193a.b().r().c("Error deleting application data. appId, error", C3199s1.z(strD0), e10);
                        }
                        c3195r2R2 = null;
                    }
                } else {
                    j11 = j10;
                }
                if (c3195r2R2 != null) {
                    if (c3195r2R2.L() != -2147483648L) {
                        j15 = -2147483648L;
                        z12 = c3195r2R2.L() != y4Var.f30401j;
                        strG0 = c3195r2R2.g0();
                        if (c3195r2R2.L() == j15 || strG0 == null || strG0.equals(y4Var.f30394c)) {
                            z13 = false;
                        } else {
                            z13 = true;
                        }
                        if (z12 | z13) {
                            Bundle bundle = new Bundle();
                            bundle.putString("_pv", strG0);
                            C3212v c3212v = new C3212v("_au", new C3202t(bundle), "auto", j16);
                            j16 = j16;
                            j(c3212v, y4Var);
                        }
                    } else {
                        j15 = -2147483648L;
                    }
                    strG0 = c3195r2R2.g0();
                    if (c3195r2R2.L() == j15) {
                        z13 = false;
                    } else {
                        z13 = false;
                    }
                    if (z12 | z13) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("_pv", strG0);
                        C3212v c3212v2 = new C3212v("_au", new C3202t(bundle2), "auto", j16);
                        j16 = j16;
                        j(c3212v2, y4Var);
                    }
                }
                S(y4Var);
                if (i10 == 0) {
                    C3163l c3163l7 = this.f30149c;
                    R(c3163l7);
                    rVarV = c3163l7.V(y4Var.f30392a, "_f");
                    z10 = false;
                } else {
                    C3163l c3163l8 = this.f30149c;
                    R(c3163l8);
                    rVarV = c3163l8.V(y4Var.f30392a, "_v");
                    z10 = true;
                }
                if (rVarV == null) {
                    long j17 = ((j16 / 3600000) + j11) * 3600000;
                    if (z10) {
                        B(new p4("_fvt", j16, Long.valueOf(j17), "auto"), y4Var);
                        a().h();
                        g();
                        Bundle bundle3 = new Bundle();
                        bundle3.putLong("_c", 1L);
                        bundle3.putLong("_r", 1L);
                        bundle3.putLong("_et", 1L);
                        if (y4Var.f30407p) {
                            bundle3.putLong("_dac", 1L);
                        }
                        l(new C3212v("_v", new C3202t(bundle3), "auto", j16), y4Var);
                    } else {
                        B(new p4("_fot", j16, Long.valueOf(j17), "auto"), y4Var);
                        a().h();
                        J1 j18 = (J1) C2608m.l(this.f30157k);
                        String str = y4Var.f30392a;
                        if (str == null || str.isEmpty()) {
                            j12 = j16;
                            j18.f29633a.b().y().a("Install Referrer Reporter was called with invalid app package name");
                        } else {
                            j18.f29633a.a().h();
                            if (j18.a()) {
                                I1 i11 = new I1(j18, str);
                                j18.f29633a.a().h();
                                Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
                                j12 = j16;
                                intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
                                PackageManager packageManager = j18.f29633a.f().getPackageManager();
                                if (packageManager == null) {
                                    j18.f29633a.b().y().a("Failed to obtain Package Manager to verify binding conditions for Install Referrer");
                                } else {
                                    List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
                                    if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                                        j18.f29633a.b().u().a("Play Service for fetching Install Referrer is unavailable on device");
                                    } else {
                                        ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                                        if (serviceInfo != null) {
                                            String str2 = serviceInfo.packageName;
                                            if (serviceInfo.name != null && "com.android.vending".equals(str2) && j18.a()) {
                                                try {
                                                    j18.f29633a.b().v().b("Install Referrer Service is", true != p331z4.a.b().a(j18.f29633a.f(), new Intent(intent), i11, 1) ? "not available" : "available");
                                                } catch (RuntimeException e11) {
                                                    j18.f29633a.b().r().b("Exception occurred while binding to Install Referrer Service", e11.getMessage());
                                                }
                                            } else {
                                                j18.f29633a.b().w().a("Play Store version 8.3.73 or higher required for Install Referrer");
                                            }
                                        }
                                    }
                                }
                            } else {
                                j18.f29633a.b().u().a("Install Referrer Reporter is not available");
                                j12 = j16;
                            }
                        }
                        a().h();
                        g();
                        Bundle bundle4 = new Bundle();
                        long j19 = j11;
                        bundle4.putLong("_c", j19);
                        bundle4.putLong("_r", j19);
                        bundle4.putLong("_uwa", 0L);
                        bundle4.putLong("_pfo", 0L);
                        bundle4.putLong("_sys", 0L);
                        bundle4.putLong("_sysu", 0L);
                        bundle4.putLong("_et", j19);
                        if (y4Var.f30407p) {
                            bundle4.putLong("_dac", j19);
                        }
                        String str3 = (String) C2608m.l(y4Var.f30392a);
                        C3163l c3163l9 = this.f30149c;
                        R(c3163l9);
                        C2608m.f(str3);
                        c3163l9.h();
                        c3163l9.i();
                        long jL = c3163l9.L(str3, "first_open_count");
                        if (this.f30158l.f().getPackageManager() == null) {
                            b().r().b("PackageManager is null, first open report might be inaccurate. appId", C3199s1.z(str3));
                        } else {
                            try {
                                packageInfoE = C4.c.a(this.f30158l.f()).e(str3, 0);
                            } catch (PackageManager.NameNotFoundException e12) {
                                b().r().c("Package info is null, first open report might be inaccurate. appId", C3199s1.z(str3), e12);
                                packageInfoE = null;
                            }
                            if (packageInfoE != null) {
                                long j20 = packageInfoE.firstInstallTime;
                                if (j20 != 0) {
                                    if (j20 != packageInfoE.lastUpdateTime) {
                                        applicationInfoC = null;
                                        if (!U().B(null, C3155j1.f30034d0)) {
                                            bundle4.putLong("_uwa", 1L);
                                        } else if (jL == 0) {
                                            bundle4.putLong("_uwa", 1L);
                                            z11 = false;
                                            j14 = 0;
                                        }
                                        j14 = jL;
                                        z11 = false;
                                    } else {
                                        applicationInfoC = null;
                                        j14 = jL;
                                        z11 = true;
                                    }
                                    long j21 = j12;
                                    j12 = j21;
                                    B(new p4("_fi", j21, Long.valueOf(true != z11 ? 0L : 1L), "auto"), y4Var);
                                    jL = j14;
                                } else {
                                    applicationInfoC = null;
                                }
                            } else {
                                applicationInfoC = null;
                            }
                            try {
                                applicationInfoC = C4.c.a(this.f30158l.f()).c(str3, 0);
                            } catch (PackageManager.NameNotFoundException e13) {
                                b().r().c("Application info is null, first open report might be inaccurate. appId", C3199s1.z(str3), e13);
                            }
                            if (applicationInfoC != null) {
                                if ((applicationInfoC.flags & 1) != 0) {
                                    j13 = 1;
                                    bundle4.putLong("_sys", 1L);
                                } else {
                                    j13 = 1;
                                }
                                if ((applicationInfoC.flags & 128) != 0) {
                                    bundle4.putLong("_sysu", j13);
                                }
                            }
                        }
                        if (jL >= 0) {
                            bundle4.putLong("_pfo", jL);
                        }
                        l(new C3212v("_f", new C3202t(bundle4), "auto", j12), y4Var);
                    }
                } else if (y4Var.f30400i) {
                    l(new C3212v("_cd", new C3202t(new Bundle()), "auto", j16), y4Var);
                }
                C3163l c3163l10 = this.f30149c;
                R(c3163l10);
                c3163l10.o();
                C3163l c3163l11 = this.f30149c;
                R(c3163l11);
                c3163l11.f0();
            } catch (Throwable th) {
                C3163l c3163l12 = this.f30149c;
                R(c3163l12);
                c3163l12.f0();
                throw th;
            }
        }
    }

    final void r() {
        this.f30163q++;
    }

    final void s(C3120d c3120d) {
        y4 y4VarI = I((String) C2608m.l(c3120d.f29892a));
        if (y4VarI != null) {
            t(c3120d, y4VarI);
        }
    }

    final void t(C3120d c3120d, y4 y4Var) {
        C2608m.l(c3120d);
        C2608m.f(c3120d.f29892a);
        C2608m.l(c3120d.f29894c);
        C2608m.f(c3120d.f29894c.f30213b);
        a().h();
        g();
        if (Q(y4Var)) {
            if (!y4Var.f30399h) {
                S(y4Var);
                return;
            }
            C3163l c3163l = this.f30149c;
            R(c3163l);
            c3163l.e0();
            try {
                S(y4Var);
                String str = (String) C2608m.l(c3120d.f29892a);
                C3163l c3163l2 = this.f30149c;
                R(c3163l2);
                C3120d c3120dS = c3163l2.S(str, c3120d.f29894c.f30213b);
                if (c3120dS != null) {
                    b().q().c("Removing conditional user property", c3120d.f29892a, this.f30158l.D().f(c3120d.f29894c.f30213b));
                    C3163l c3163l3 = this.f30149c;
                    R(c3163l3);
                    c3163l3.J(str, c3120d.f29894c.f30213b);
                    if (c3120dS.f29896e) {
                        C3163l c3163l4 = this.f30149c;
                        R(c3163l4);
                        c3163l4.m(str, c3120d.f29894c.f30213b);
                    }
                    C3212v c3212v = c3120d.f29902k;
                    if (c3212v != null) {
                        C3202t c3202t = c3212v.f30336b;
                        D((C3212v) C2608m.l(h0().w0(str, ((C3212v) C2608m.l(c3120d.f29902k)).f30335a, c3202t != null ? c3202t.Y() : null, c3120dS.f29893b, c3120d.f29902k.f30338d, true, true)), y4Var);
                    }
                } else {
                    b().w().c("Conditional user property doesn't exist", C3199s1.z(c3120d.f29892a), this.f30158l.D().f(c3120d.f29894c.f30213b));
                }
                C3163l c3163l5 = this.f30149c;
                R(c3163l5);
                c3163l5.o();
            } finally {
                C3163l c3163l6 = this.f30149c;
                R(c3163l6);
                c3163l6.f0();
            }
        }
    }

    final void u(p4 p4Var, y4 y4Var) {
        a().h();
        g();
        if (Q(y4Var)) {
            if (!y4Var.f30399h) {
                S(y4Var);
                return;
            }
            if ("_npa".equals(p4Var.f30213b) && y4Var.f30409r != null) {
                b().q().a("Falling back to manifest metadata value for ad personalization");
                B(new p4("_npa", c().a(), Long.valueOf(true != y4Var.f30409r.booleanValue() ? 0L : 1L), "auto"), y4Var);
                return;
            }
            b().q().b("Removing user property", this.f30158l.D().f(p4Var.f30213b));
            C3163l c3163l = this.f30149c;
            R(c3163l);
            c3163l.e0();
            try {
                S(y4Var);
                if ("_id".equals(p4Var.f30213b)) {
                    C3163l c3163l2 = this.f30149c;
                    R(c3163l2);
                    c3163l2.m((String) C2608m.l(y4Var.f30392a), "_lair");
                }
                C3163l c3163l3 = this.f30149c;
                R(c3163l3);
                c3163l3.m((String) C2608m.l(y4Var.f30392a), p4Var.f30213b);
                C3163l c3163l4 = this.f30149c;
                R(c3163l4);
                c3163l4.o();
                b().q().b("User property removed", this.f30158l.D().f(p4Var.f30213b));
            } finally {
                C3163l c3163l5 = this.f30149c;
                R(c3163l5);
                c3163l5.f0();
            }
        }
    }

    @VisibleForTesting
    final void v(y4 y4Var) {
        if (this.f30170x != null) {
            ArrayList arrayList = new ArrayList();
            this.f30171y = arrayList;
            arrayList.addAll(this.f30170x);
        }
        C3163l c3163l = this.f30149c;
        R(c3163l);
        String str = (String) C2608m.l(y4Var.f30392a);
        C2608m.f(str);
        c3163l.h();
        c3163l.i();
        try {
            SQLiteDatabase sQLiteDatabaseP = c3163l.P();
            String[] strArr = {str};
            int iDelete = sQLiteDatabaseP.delete("apps", "app_id=?", strArr) + sQLiteDatabaseP.delete("events", "app_id=?", strArr) + sQLiteDatabaseP.delete("user_attributes", "app_id=?", strArr) + sQLiteDatabaseP.delete("conditional_properties", "app_id=?", strArr) + sQLiteDatabaseP.delete("raw_events", "app_id=?", strArr) + sQLiteDatabaseP.delete("raw_events_metadata", "app_id=?", strArr) + sQLiteDatabaseP.delete("queue", "app_id=?", strArr) + sQLiteDatabaseP.delete("audience_filter_values", "app_id=?", strArr) + sQLiteDatabaseP.delete("main_event_params", "app_id=?", strArr) + sQLiteDatabaseP.delete("default_event_params", "app_id=?", strArr);
            if (iDelete > 0) {
                c3163l.f30193a.b().v().c("Reset analytics data. app, records", str, Integer.valueOf(iDelete));
            }
        } catch (SQLiteException e10) {
            c3163l.f30193a.b().r().c("Error resetting analytics data. appId, error", C3199s1.z(str), e10);
        }
        if (y4Var.f30399h) {
            q(y4Var);
        }
    }

    public final void w(String str, Z2 z10) {
        a().h();
        String str2 = this.f30145D;
        if (str2 == null || str2.equals(str) || z10 != null) {
            this.f30145D = str;
            this.f30144C = z10;
        }
    }

    protected final void x() {
        a().h();
        C3163l c3163l = this.f30149c;
        R(c3163l);
        c3163l.h0();
        if (this.f30155i.f29639g.a() == 0) {
            this.f30155i.f29639g.b(c().a());
        }
        M();
    }

    final void y(C3120d c3120d) {
        y4 y4VarI = I((String) C2608m.l(c3120d.f29892a));
        if (y4VarI != null) {
            z(c3120d, y4VarI);
        }
    }

    final void z(C3120d c3120d, y4 y4Var) {
        C2608m.l(c3120d);
        C2608m.f(c3120d.f29892a);
        C2608m.l(c3120d.f29893b);
        C2608m.l(c3120d.f29894c);
        C2608m.f(c3120d.f29894c.f30213b);
        a().h();
        g();
        if (Q(y4Var)) {
            if (!y4Var.f30399h) {
                S(y4Var);
                return;
            }
            C3120d c3120d2 = new C3120d(c3120d);
            boolean z10 = false;
            c3120d2.f29896e = false;
            C3163l c3163l = this.f30149c;
            R(c3163l);
            c3163l.e0();
            try {
                C3163l c3163l2 = this.f30149c;
                R(c3163l2);
                C3120d c3120dS = c3163l2.S((String) C2608m.l(c3120d2.f29892a), c3120d2.f29894c.f30213b);
                if (c3120dS != null && !c3120dS.f29893b.equals(c3120d2.f29893b)) {
                    b().w().d("Updating a conditional user property with different origin. name, origin, origin (from DB)", this.f30158l.D().f(c3120d2.f29894c.f30213b), c3120d2.f29893b, c3120dS.f29893b);
                }
                if (c3120dS != null && c3120dS.f29896e) {
                    c3120d2.f29893b = c3120dS.f29893b;
                    c3120d2.f29895d = c3120dS.f29895d;
                    c3120d2.f29899h = c3120dS.f29899h;
                    c3120d2.f29897f = c3120dS.f29897f;
                    c3120d2.f29900i = c3120dS.f29900i;
                    c3120d2.f29896e = true;
                    p4 p4Var = c3120d2.f29894c;
                    c3120d2.f29894c = new p4(p4Var.f30213b, c3120dS.f29894c.f30214c, p4Var.zza(), c3120dS.f29894c.f30217f);
                } else if (TextUtils.isEmpty(c3120d2.f29897f)) {
                    p4 p4Var2 = c3120d2.f29894c;
                    c3120d2.f29894c = new p4(p4Var2.f30213b, c3120d2.f29895d, p4Var2.zza(), c3120d2.f29894c.f30217f);
                    c3120d2.f29896e = true;
                    z10 = true;
                }
                if (c3120d2.f29896e) {
                    p4 p4Var3 = c3120d2.f29894c;
                    r4 r4Var = new r4((String) C2608m.l(c3120d2.f29892a), c3120d2.f29893b, p4Var3.f30213b, p4Var3.f30214c, C2608m.l(p4Var3.zza()));
                    C3163l c3163l3 = this.f30149c;
                    R(c3163l3);
                    if (c3163l3.x(r4Var)) {
                        b().q().d("User property updated immediately", c3120d2.f29892a, this.f30158l.D().f(r4Var.f30281c), r4Var.f30283e);
                    } else {
                        b().r().d("(2)Too many active user properties, ignoring", C3199s1.z(c3120d2.f29892a), this.f30158l.D().f(r4Var.f30281c), r4Var.f30283e);
                    }
                    if (z10 && c3120d2.f29900i != null) {
                        D(new C3212v(c3120d2.f29900i, c3120d2.f29895d), y4Var);
                    }
                }
                C3163l c3163l4 = this.f30149c;
                R(c3163l4);
                if (c3163l4.w(c3120d2)) {
                    b().q().d("Conditional property added", c3120d2.f29892a, this.f30158l.D().f(c3120d2.f29894c.f30213b), c3120d2.f29894c.zza());
                } else {
                    b().r().d("Too many conditional properties, ignoring", C3199s1.z(c3120d2.f29892a), this.f30158l.D().f(c3120d2.f29894c.f30213b), c3120d2.f29894c.zza());
                }
                C3163l c3163l5 = this.f30149c;
                R(c3163l5);
                c3163l5.o();
            } finally {
                C3163l c3163l6 = this.f30149c;
                R(c3163l6);
                c3163l6.f0();
            }
        }
    }
}
